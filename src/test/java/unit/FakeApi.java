package unit;

import com.starkbank.ellipticcurve.Ecdsa;
import com.starkbank.ellipticcurve.Signature;
import com.starkcore.Key;
import com.starkinfra.Project;
import com.starkinfra.User;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.junit.Assert;

import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.URI;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.security.KeyStore;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.TimeUnit;
import java.util.zip.GZIPOutputStream;


// A simulated Stark Infra API for the unit tests. The Core builds its OkHttp client inside every request, so there is
// nothing to inject: the fake uses the JVM defaults instead. It points the default ProxySelector at a local server
// for sandbox.api.starkinfra.com only, and the default trust store at a store holding only the server's own
// certificate. Nothing leaves the machine, and close() puts every default back.
public final class FakeApi {

    public static final String host = "sandbox.api.starkinfra.com";

    private static final int maxRequestCount = 12;
    private static final int socketTimeoutMillis = 15000;

    private static Material sharedMaterial;
    private static User sharedUser;

    private final Material material;
    private final boolean ownsMaterial;
    private final ServerSocket server;
    private final SSLContext context;
    private final Object lock = new Object();
    private final List<Recorded> requests = new ArrayList<>();
    private final List<Reply> replies = new ArrayList<>();
    private final List<Socket> sockets = new ArrayList<>();
    private final List<Thread> threads = new ArrayList<>();
    private final ProxySelector previousSelector;
    private final String previousTrustStore;
    private final String previousTrustStorePassword;
    private final String previousTrustStoreType;
    private Integer previousTimeout;
    private boolean timeoutChanged;
    private int tunnelCount;
    private boolean overLimit;
    private volatile boolean closed;

    // Starts the fake with the key material generated once for the whole JVM.
    public static FakeApi start(Reply... replies) throws Exception {
        return new FakeApi(sharedMaterial(), false, replies);
    }

    // Starts the fake with a key material of its own, which close() deletes.
    public static FakeApi startWithNewKeystore(Reply... replies) throws Exception {
        return new FakeApi(Material.generate(), true, replies);
    }

    // The one user every unit test signs with: a sandbox Project with a key generated here.
    public static synchronized User exampleUser() throws Exception {
        if (sharedUser == null) {
            sharedUser = new Project("sandbox", "5656565656565656", Key.create().privatePem);
        }
        return sharedUser;
    }

    // One entry of src/test/resources/fixtures/<slug>.json, such as "GET /v2/str-ted-request/:id".
    public static String fixture(String slug, String operation) throws Exception {
        InputStream stream = FakeApi.class.getResourceAsStream("/fixtures/" + slug + ".json");
        Assert.assertNotNull("missing fixture " + slug, stream);
        try (InputStreamReader reader = new InputStreamReader(stream, StandardCharsets.UTF_8)) {
            JsonObject all = new JsonParser().parse(reader).getAsJsonObject();
            Assert.assertTrue("missing operation " + operation, all.has(operation));
            return all.get(operation).toString();
        }
    }

    // Verifies Access-Signature with the user's public key over the message the Core signs.
    public static void assertSigned(User user, Recorded request) {
        Assert.assertEquals(user.accessId(), request.header("access-id"));
        String message = user.accessId() + ":" + request.header("access-time") + ":" + request.body;
        Signature signature = Signature.fromBase64(request.header("access-signature"));
        Assert.assertTrue("bad signature", Ecdsa.verify(message, signature, user.privateKey().publicKey()));
    }

    private FakeApi(Material material, boolean ownsMaterial, Reply[] firstReplies) throws Exception {
        this.material = material;
        this.ownsMaterial = ownsMaterial;
        this.context = material.serverContext();
        this.server = new ServerSocket(0, 50, InetAddress.getByName("127.0.0.1"));
        reset(firstReplies);
        previousSelector = ProxySelector.getDefault();
        previousTrustStore = System.getProperty("javax.net.ssl.trustStore");
        previousTrustStorePassword = System.getProperty("javax.net.ssl.trustStorePassword");
        previousTrustStoreType = System.getProperty("javax.net.ssl.trustStoreType");
        Thread acceptor = new Thread(new Runnable() {
            public void run() {
                acceptLoop();
            }
        });
        acceptor.setDaemon(true);
        acceptor.start();
        threads.add(acceptor);
        install();
    }

    // Forgets the requests seen so far and answers the next ones with these replies, repeating the last.
    public void reset(Reply... newReplies) {
        Assert.assertTrue("at least one reply", newReplies.length > 0);
        synchronized (lock) {
            requests.clear();
            replies.clear();
            Collections.addAll(replies, newReplies);
        }
    }

    public List<Recorded> requests() {
        synchronized (lock) {
            return new ArrayList<>(requests);
        }
    }

    public Recorded request(int index) {
        return requests().get(index);
    }

    public int requestCount() {
        return requests().size();
    }

    // Number of CONNECT tunnels the client opened: proof that the proxy hook was used.
    public int tunnelCount() {
        synchronized (lock) {
            return tunnelCount;
        }
    }

    // Sets Rest.timeout (package-private in the SDK) by reflection; close() puts the previous value back.
    public void setTimeoutSeconds(int seconds) throws Exception {
        Field field = Class.forName("com.starkinfra.utils.Rest").getDeclaredField("timeout");
        field.setAccessible(true);
        if (!timeoutChanged) {
            previousTimeout = (Integer) field.get(null);
            timeoutChanged = true;
        }
        field.set(null, seconds);
    }

    // Puts every JVM default back, stops the server, and fails the test if the client went over the request limit.
    public void close() throws Exception {
        if (closed) {
            return;
        }
        closed = true;
        uninstall();
        try {
            server.close();
        } catch (IOException e) {
            // already closed
        }
        List<Socket> toClose;
        List<Thread> toStop;
        synchronized (lock) {
            toClose = new ArrayList<>(sockets);
            toStop = new ArrayList<>(threads);
        }
        for (Socket socket : toClose) {
            closeQuietly(socket);
        }
        for (Thread thread : toStop) {
            thread.interrupt();
        }
        for (Thread thread : toStop) {
            thread.join(2000);
        }
        if (ownsMaterial) {
            material.delete();
        }
        boolean exceeded;
        synchronized (lock) {
            exceeded = overLimit;
        }
        Assert.assertFalse("the client sent more than " + maxRequestCount + " requests", exceeded);
    }

    private void install() throws Exception {
        final InetSocketAddress proxyAddress = new InetSocketAddress("127.0.0.1", server.getLocalPort());
        final InetSocketAddress deadAddress = closedLocalAddress();
        ProxySelector.setDefault(new ProxySelector() {
            public List<Proxy> select(URI uri) {
                if (host.equals(uri.getHost())) {
                    return Collections.singletonList(new Proxy(Proxy.Type.HTTP, proxyAddress));
                }
                // every other host fails fast on a closed local port instead of reaching the real network
                return Collections.singletonList(new Proxy(Proxy.Type.HTTP, deadAddress));
            }

            public void connectFailed(URI uri, SocketAddress address, IOException failure) {
            }
        });
        System.setProperty("javax.net.ssl.trustStore", material.trust.getPath());
        System.setProperty("javax.net.ssl.trustStorePassword", material.password);
        System.setProperty("javax.net.ssl.trustStoreType", "PKCS12");
    }

    private static InetSocketAddress closedLocalAddress() throws IOException {
        try (ServerSocket probe = new ServerSocket(0, 1, InetAddress.getByName("127.0.0.1"))) {
            return new InetSocketAddress("127.0.0.1", probe.getLocalPort());
        }
    }

    private void uninstall() {
        ProxySelector.setDefault(previousSelector);
        restore("javax.net.ssl.trustStore", previousTrustStore);
        restore("javax.net.ssl.trustStorePassword", previousTrustStorePassword);
        restore("javax.net.ssl.trustStoreType", previousTrustStoreType);
        if (!timeoutChanged) {
            return;
        }
        try {
            Field field = Class.forName("com.starkinfra.utils.Rest").getDeclaredField("timeout");
            field.setAccessible(true);
            field.set(null, previousTimeout);
        } catch (Exception e) {
            throw new IllegalStateException("could not restore Rest.timeout", e);
        }
    }

    private static void restore(String key, String previous) {
        if (previous == null) {
            System.clearProperty(key);
            return;
        }
        System.setProperty(key, previous);
    }

    private void acceptLoop() {
        while (!closed) {
            final Socket socket;
            try {
                socket = server.accept();
            } catch (IOException e) {
                return;
            }
            Thread worker = new Thread(new Runnable() {
                public void run() {
                    serve(socket);
                }
            });
            worker.setDaemon(true);
            synchronized (lock) {
                sockets.add(socket);
                threads.add(worker);
            }
            worker.start();
        }
    }

    private void serve(Socket socket) {
        Socket current = socket;
        try {
            socket.setSoTimeout(socketTimeoutMillis);
            String connect = readHead(socket.getInputStream());
            if (!connect.startsWith("CONNECT " + host + ":443 ")) {
                return;
            }
            synchronized (lock) {
                tunnelCount++;
            }
            OutputStream plain = socket.getOutputStream();
            plain.write("HTTP/1.1 200 Connection established\r\n\r\n".getBytes(StandardCharsets.US_ASCII));
            plain.flush();
            SSLSocket tls = (SSLSocket) context.getSocketFactory().createSocket(socket, null, socket.getPort(), true);
            tls.setUseClientMode(false);
            synchronized (lock) {
                sockets.add(tls);
            }
            current = tls;
            tls.startHandshake();
            answer(tls);
        } catch (IOException e) {
            // the client gave up or the fake is closing
        } catch (InterruptedException e) {
            // the fake is closing
        } finally {
            closeQuietly(current);
        }
    }

    private void answer(SSLSocket tls) throws IOException, InterruptedException {
        InputStream in = tls.getInputStream();
        String head = readHead(in);
        String[] lines = head.split("\r\n");
        String[] first = lines[0].split(" ");
        Map<String, String> headers = new LinkedHashMap<>();
        for (int i = 1; i < lines.length; i++) {
            int colon = lines[i].indexOf(':');
            headers.put(lines[i].substring(0, colon).trim().toLowerCase(), lines[i].substring(colon + 1).trim());
        }
        int length = headers.containsKey("content-length") ? Integer.parseInt(headers.get("content-length")) : 0;
        byte[] body = new byte[length];
        int read = 0;
        while (read < length) {
            int count = in.read(body, read, length - read);
            if (count < 0) {
                throw new IOException("request body cut short");
            }
            read += count;
        }
        Recorded recorded = new Recorded(first[0], first[1], headers, new String(body, StandardCharsets.UTF_8));
        Reply reply;
        synchronized (lock) {
            requests.add(recorded);
            if (requests.size() > maxRequestCount) {
                overLimit = true;
                reply = Reply.drop();
            } else {
                reply = replies.get(Math.min(requests.size(), replies.size()) - 1);
            }
        }
        if (reply.dropConnection) {
            return;
        }
        if (reply.delayMillis > 0) {
            Thread.sleep(reply.delayMillis);
        }
        write(tls.getOutputStream(), reply);
    }

    private static void write(OutputStream out, Reply reply) throws IOException {
        StringBuilder head = new StringBuilder();
        head.append("HTTP/1.1 ").append(reply.status).append(" Status\r\n");
        head.append("Content-Length: ").append(reply.body.length).append("\r\n");
        head.append("Connection: close\r\n");
        for (Map.Entry<String, String> header : reply.headers.entrySet()) {
            head.append(header.getKey()).append(": ").append(header.getValue()).append("\r\n");
        }
        head.append("\r\n");
        out.write(head.toString().getBytes(StandardCharsets.ISO_8859_1));
        out.write(reply.body);
        out.flush();
    }

    // Reads up to the blank line one byte at a time, so nothing past the head is consumed.
    private static String readHead(InputStream in) throws IOException {
        ByteArrayOutputStream head = new ByteArrayOutputStream();
        int matched = 0;
        while (matched < 4) {
            int next = in.read();
            if (next < 0) {
                throw new IOException("connection closed inside the head");
            }
            head.write(next);
            boolean expected = next == (matched % 2 == 0 ? '\r' : '\n');
            matched = expected ? matched + 1 : (next == '\r' ? 1 : 0);
        }
        return new String(head.toByteArray(), StandardCharsets.ISO_8859_1).trim();
    }

    private static void closeQuietly(Socket socket) {
        try {
            socket.close();
        } catch (IOException e) {
            // nothing to do
        }
    }

    private static synchronized Material sharedMaterial() throws Exception {
        if (sharedMaterial == null) {
            sharedMaterial = Material.generate();
            final Material toDelete = sharedMaterial;
            Runtime.getRuntime().addShutdownHook(new Thread(new Runnable() {
                public void run() {
                    toDelete.delete();
                }
            }));
        }
        return sharedMaterial;
    }

    public static final class Recorded {
        public final String method;
        public final String path;
        public final String rawQuery;
        public final Map<String, String> query;
        public final Map<String, String> headers;
        public final String body;

        Recorded(String method, String target, Map<String, String> headers, String body) throws IOException {
            int mark = target.indexOf('?');
            this.method = method;
            this.path = mark < 0 ? target : target.substring(0, mark);
            this.rawQuery = mark < 0 ? "" : target.substring(mark + 1);
            this.query = parseQuery(rawQuery);
            this.headers = headers;
            this.body = body;
        }

        public String header(String name) {
            return headers.get(name.toLowerCase());
        }

        // The query as a map, whatever the order and whether it starts with "?&" or only "?".
        private static Map<String, String> parseQuery(String raw) throws IOException {
            Map<String, String> query = new TreeMap<>();
            for (String pair : raw.split("&")) {
                if (pair.isEmpty()) {
                    continue;
                }
                int equals = pair.indexOf('=');
                String key = equals < 0 ? pair : pair.substring(0, equals);
                String value = equals < 0 ? "" : pair.substring(equals + 1);
                query.put(URLDecoder.decode(key, "UTF-8"), URLDecoder.decode(value, "UTF-8"));
            }
            return query;
        }
    }

    public static final class Reply {
        final int status;
        final byte[] body;
        final boolean dropConnection;
        final long delayMillis;
        final Map<String, String> headers = new LinkedHashMap<>();

        private Reply(int status, byte[] body, boolean dropConnection, long delayMillis) {
            this.status = status;
            this.body = body;
            this.dropConnection = dropConnection;
            this.delayMillis = delayMillis;
        }

        public static Reply ok(String body) {
            return status(200, body);
        }

        public static Reply status(int status, String body) {
            return new Reply(status, body.getBytes(StandardCharsets.UTF_8), false, 0);
        }

        // Closes the connection after the whole request was read, without answering: a network failure.
        public static Reply drop() {
            return new Reply(0, new byte[0], true, 0);
        }

        // Answers 200 only after this long, which is past the client's timeout.
        public static Reply delayed(long millis, String body) {
            return new Reply(200, body.getBytes(StandardCharsets.UTF_8), false, millis);
        }

        public Reply header(String name, String value) {
            headers.put(name, value);
            return this;
        }

        public Reply gzip() throws IOException {
            ByteArrayOutputStream compressed = new ByteArrayOutputStream();
            try (GZIPOutputStream out = new GZIPOutputStream(compressed)) {
                out.write(body);
            }
            Reply reply = new Reply(status, compressed.toByteArray(), dropConnection, delayMillis);
            reply.headers.putAll(headers);
            reply.headers.put("Content-Encoding", "gzip");
            return reply;
        }
    }

    // A PKCS12 key store with a self-signed EC P-256 certificate for the host (the server side) and a PKCS12 trust
    // store with only that certificate (the client side). It lives in a temp directory and is never printed.
    private static final class Material {
        final File directory;
        final File keys;
        final File trust;
        final String password;

        private Material(File directory, File keys, File trust, String password) {
            this.directory = directory;
            this.keys = keys;
            this.trust = trust;
            this.password = password;
        }

        static Material generate() throws Exception {
            File directory = Files.createTempDirectory("fakeapi").toFile();
            File keys = new File(directory, "keys.p12");
            File trust = new File(directory, "trust.p12");
            File certificate = new File(directory, "certificate.cer");
            String password = new BigInteger(130, new SecureRandom()).toString(32);
            keytool(
                "-genkeypair", "-alias", "fake", "-keyalg", "EC", "-keysize", "256", "-sigalg", "SHA256withECDSA",
                "-dname", "CN=" + host, "-ext", "SAN=dns:" + host, "-validity", "1", "-storetype", "PKCS12",
                "-keystore", keys.getPath(), "-storepass", password, "-keypass", password
            );
            keytool(
                "-exportcert", "-alias", "fake", "-keystore", keys.getPath(), "-storepass", password,
                "-file", certificate.getPath()
            );
            keytool(
                "-importcert", "-noprompt", "-alias", "fake", "-file", certificate.getPath(), "-storetype", "PKCS12",
                "-keystore", trust.getPath(), "-storepass", password
            );
            return new Material(directory, keys, trust, password);
        }

        SSLContext serverContext() throws Exception {
            KeyStore store = KeyStore.getInstance("PKCS12");
            try (InputStream in = Files.newInputStream(keys.toPath())) {
                store.load(in, password.toCharArray());
            }
            KeyManagerFactory factory = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
            factory.init(store, password.toCharArray());
            SSLContext context = SSLContext.getInstance("TLS");
            context.init(factory.getKeyManagers(), null, null);
            return context;
        }

        void delete() {
            File[] files = directory.listFiles();
            if (files != null) {
                for (File file : files) {
                    file.delete();
                }
            }
            directory.delete();
        }

        // On JDK 8 java.home is the jre directory, which has its own bin/keytool; newer JDKs have it in java.home.
        private static void keytool(String... arguments) throws Exception {
            File home = new File(System.getProperty("java.home"));
            File executable = new File(home, "bin/keytool");
            if (!executable.exists()) {
                executable = new File(home.getParentFile(), "bin/keytool");
            }
            List<String> command = new ArrayList<>();
            command.add(executable.getPath());
            Collections.addAll(command, arguments);
            Process process = new ProcessBuilder(command).redirectErrorStream(true).start();
            // the output is drained and dropped, and the failure names only the command, since the arguments hold the password
            ByteArrayOutputStream output = new ByteArrayOutputStream();
            byte[] buffer = new byte[1024];
            int count;
            while ((count = process.getInputStream().read(buffer)) >= 0) {
                output.write(buffer, 0, count);
            }
            if (!process.waitFor(30, TimeUnit.SECONDS) || process.exitValue() != 0) {
                throw new IllegalStateException("keytool " + arguments[0] + " failed");
            }
        }
    }
}
