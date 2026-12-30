# Stark Infra Java SDK - Beta

Welcome to the Stark Infra Java SDK! This tool is made for Java
developers who want to easily integrate with our API.
This SDK version is compatible with the Stark Infra API v2.

# Introduction

## Index

- [Introduction](#introduction)
  - [Supported Java versions](#supported-java-versions)
  - [API documentation](#stark-infra-api-documentation)
  - [Versioning](#versioning)
- [Setup](#setup)
  - [Install our SDK](#1-install-our-sdk)
  - [Create your Private and Public Keys](#2-create-your-private-and-public-keys)
  - [Register your user credentials](#3-register-your-user-credentials)
  - [Setting up the user](#4-setting-up-the-user)
  - [Setting up the error language](#5-setting-up-the-error-language)
- [Resource listing and manual pagination](#resource-listing-and-manual-pagination)
- [Testing in Sandbox](#testing-in-sandbox)
- [Usage](#usage)
  - [Issuing](#issuing)
    - [Products](#query-issuingproducts): View available sub-issuer Products (a.k.a. card number ranges)
    - [Holders](#create-issuingholders): Manage card holders
    - [Cards](#create-issuingcards): Create virtual and/or physical cards
    - [Design](#query-issuingdesigns): View your current card or package designs
    - [EmbossingKit](#query-issuingembossingkits): Create embossing kits
    - [Stock](#query-issuingstocks): View your current stock of a certain IssuingDesign linked to an Embosser on the workspace
    - [Restock](#create-issuingrestocks): Create restock orders of a specific IssuingStock object
    - [StockRule](#create-issuingstockrules): Create notification rules for a specific IssuingStock object
    - [EmbossingRequest](#create-issuingembossingrequests): Create embossing requests
    - [TokenRequest](#create-an-issuingtokenrequest): Generate the payload to create the token
    - [Token](#process-token-authorizations): Authorize and manage your tokens
    - [TokenActivation](#process-token-activations): Get notified on how to inform the activation code to the holder
    - [TokenDesign](#get-an-issuingtokendesign): View your current token card arts
    - [Purchases](#process-purchase-authorizations): Authorize and view your past purchases
    - [Invoices](#create-issuinginvoices): Add money to your issuing balance
    - [Withdrawals](#create-issuingwithdrawals): Send money back to your Workspace from your issuing balance
    - [Balance](#get-your-issuingbalance): View your issuing balance
    - [BillingInvoices](#query-issuingbillinginvoices): View the invoices charged to your issuing balance
    - [BillingTransactions](#query-issuingbillingtransactions): View the transactions charged to your issuing balance
    - [Transactions](#query-issuingtransactions): View the transactions that have affected your issuing balance
    - [Enums](#issuing-enums): Query enums related to the issuing purchases, such as merchant categories, countries and card purchase methods
  - [Pix](#Pix)
    - [PixRequests](#create-pixrequests): Create Pix transactions
    - [PixReversals](#create-pixreversals): Reverse Pix transactions
    - [PixPullSubscription](#create-a-pixpullsubscription): Create a Pix Pull Subscription for recurring debits
    - [PixPullRequest](#create-a-pixpullrequest): Create a Pix Pull Request to trigger a recurring debit
    - [PixBalance](#get-your-pixbalance): View your account balance
    - [PixStatement](#create-a-pixstatement): Request your account statement
    - [PixKey](#create-a-pixkey): Create a Pix Key
    - [PixClaim](#create-a-pixclaim): Claim a Pix Key
    - [PixDirector](#create-a-pixdirector): Create a Pix Director
    - [PixInfraction](#create-pixinfractions): Create Pix Infraction reports
    - [PixFraud](#create-a-pixfraud): Create a Pix Fraud
    - [PixKeyHolmes](#create-pixkeyholmes): Investigate the DICT registration status of a Pix Key
    - [PixInternalTransactionReport](#create-pixinternaltransactionreports): Report transactions that happen outside of the SPI
    - [PixUser](#get-a-pixuser): Get fraud statistics of a user
    - [PixChargeback](#create-pixchargebacks): Create Pix Chargeback requests
    - [PixDomain](#query-pixdomains): View registered SPI participants certificates
    - [StaticBrcode](#create-staticbrcodes): Create static Pix BR Codes
    - [DynamicBrcode](#create-dynamicbrcodes): Create dynamic Pix BR Codes
    - [BrcodePreview](#create-brcodepreviews): Read data from BR Codes before paying them
    - [PixDispute](#create-pixdisputes): Create Pix Disputes
  - [STR](#str)
    - [StrTedRequest](#create-strtedrequests): Send TED transfers through STR
    - [StrTedReversal](#create-strtedreversals): Reverse TED transfers received through STR
    - [StrInternalRequest](#create-strinternalrequests): Move funds between your own treasury accounts
    - [StrExternalRequest](#create-strexternalrequests): Send funds to a client account at another institution
    - [StrInstitutionRequest](#create-strinstitutionrequests): Transfer funds to another STR participant
    - [StrInstitutionReversal](#create-strinstitutionreversals): Reverse institution requests received through STR
    - [StrJudicialRequest](#create-strjudicialrequests): Register judicial deposits
    - [StrBacenPayment](#create-strbacenpayments): Pay a charge issued by the BCB
    - [StrBacenPaymentRequest](#query-strbacenpaymentrequests): Read the charges the BCB issued to your institution
    - [StrBalance](#query-strbalances): Read the balances of your treasury accounts
    - [StrNotification](#query-strnotifications): Read the operational events STR published to your institution
    - [StrStatement](#create-a-strstatement): Request and download the statement of a treasury account
    - [StrInternalRequestScheduler](#create-a-strinternalrequestscheduler): Schedule automatic movements between your treasury accounts
    - [BacenUserPermissionHolmes](#create-bacenuserpermissionholmes): Query the permissions a tax id holds at the BCB
    - [StrInstitution](#query-strinstitutions): List the institutions that take part in the STR
    - [STR events](#process-str-events): Process the webhook events of the STR resources
  - [Lending](#lending)
    - [CreditNote](#create-creditnotes): Create credit notes
    - [CreditPreview](#create-creditpreviews): Create credit previews
    - [CreditHolmes](#create-creditholmes): Create credit holmes debt verification
  - [Identity](#identity)
    - [IndividualIdentity](#create-individualidentities): Create individual identities
    - [IndividualAccountRequest](#create-individualaccountrequests): Request to open an individual account
    - [IndividualAccountAttachment](#create-individualaccountattachments): Attach supporting documents to an individual account request
    - [BusinessIdentity](#create-businessidentities): Create business identities
    - [BusinessAttachment](#create-businessattachments): Create business attachments
    - [BusinessAccountRequest](#create-businessaccountrequests): Open a Stark Infra account for a company
  - [Ledger](#ledger)
    - [Ledger](#create-ledgers): Track the balance of a given amount
    - [LedgerTransaction](#create-ledgertransactions): Insert transactions to track a Ledger's balance
  - [Webhook](#webhook):
    - [Webhook](#create-a-webhook-subscription): Configure your webhook endpoints and subscriptions
    - [WebhookEvents](#process-webhook-events): Manage Webhook events
    - [WebhookEventAttempts](#query-failed-webhook-event-delivery-attempts-information): Query failed webhook event deliveries
    - [PublicKeys](#query-stark-infra-public-keys): Public keys used by Stark Infra to sign its responses
  - [Request](#request):  Send a custom request to Stark Infra. This can be used to access features that haven't been mapped yet.
- [Handling errors](#handling-errors)
- [Help and Feedback](#help-and-feedback)

## Supported Java Versions

This library supports the following Java versions:

* Java 8+

If you have specific version demands for your projects, feel free to contact us.

## Stark Infra API documentation

Feel free to take a look at our [API docs](https://www.starkinfra.com/docs/api).

## Versioning

This project adheres to the following versioning pattern:

Given a version number MAJOR.MINOR.PATCH, increment:

- MAJOR version when the **API** version is incremented. This may include backwards incompatible changes;
- MINOR version when **breaking changes** are introduced OR **new functionalities** are added in a backwards compatible manner;
- PATCH version when backwards compatible bug **fixes** are implemented.

# Setup

## 1. Install our SDK

Manually download the desired SDK version with the JAR found in our
[GitHub page](https://github.com/starkinfra/sdk-java/releases/latest)
and add it to your project.

1.1 If you are using Gradle, add this line to your dependencies in build.gradle:

```sh
dependencies {
  implementation 'com.starkinfra:sdk:0.27.0'
}
```

1.2 If you are using Maven, add this dependency to your pom.xml:

```xml
<dependency>
  <groupId>com.starkinfra</groupId>
  <artifactId>sdk</artifactId>
  <version>0.27.0</version>
</dependency>
```

**Note**: If you are using Android, don't forget to [add the compileOptions to your build.gradle](https://developer.android.com/studio/write/java8-support):

```gradle
compileOptions {
    sourceCompatibility JavaVersion.VERSION_1_8
    targetCompatibility JavaVersion.VERSION_1_8
}
```

## 2. Create your Private and Public Keys

We use ECDSA. That means you need to generate a secp256k1 private
key to sign your requests to our API, and register your public key
with us, so we can validate those requests.

You can use one of the following methods:

2.1. Check out the options in our [tutorial](https://starkbank.com/faq/how-to-create-ecdsa-keys).

2.2. Use our SDK:

```java
import com.starkinfra.*;

Key key = Key.create();

String privatePem = key.privatePem;
String publicPem = key.publicPem;

System.out.print(privatePem);
System.out.print(publicPem);

// or, to also save .pem files in a specific path
Key key = Key.create("file/keys/");

String privatePem = key.privatePem;
String publicPem = key.publicPem;

System.out.print(privatePem);
System.out.print(publicPem);
```

**NOTE**: When you are creating new credentials, it is recommended that you create the
keys inside the infrastructure that will use it, in order to avoid risky internet
transmissions of your **private-key**. Then you can export the **public-key** alone to the
computer where it will be used in the new Project creation.

## 3. Register your user credentials

You can interact directly with our API using two types of users: Projects and Organizations.

- **Projects** are workspace-specific users, that is, they are bound to the workspaces they are created in.
  One workspace can have multiple Projects.
- **Organizations** are general users that control your entire organization.
  They can control all your Workspaces and even create new ones. The Organization is bound to your company's tax ID only.
  Since this user is unique in your entire organization, only one credential can be linked to it.

3.1. To create a Project in Sandbox:

3.1.1. Log into [StarkInfra Sandbox](https://web.sandbox.starkinfra.com)

3.1.2. Go to Menu > Integrations

3.1.3. Click on the "New Project" button

3.1.4. Create a Project: Give it a name and upload the public key you created in section 2

3.1.5. After creating the Project, get its Project ID

3.1.6. Use the Project ID and private key to create the object below:

```java
import com.starkinfra.*;

// Get your private key from an environment variable or an encrypted database.
// This is only an example of a private key content. You should use your own key.
String privateKeyContent = """
-----BEGIN EC PARAMETERS-----
BgUrgQQACg==
-----END EC PARAMETERS-----
-----BEGIN EC PRIVATE KEY-----
MHQCAQEEIMCwW74H6egQkTiz87WDvLNm7fK/cA+ctA2vg/bbHx3woAcGBSuBBAAK
oUQDQgAE0iaeEHEgr3oTbCfh8U2L+r7zoaeOX964xaAnND5jATGpD/tHec6Oe9U1
IF16ZoTVt1FzZ8WkYQ3XomRD4HS13A==
-----END EC PRIVATE KEY-----
""";

Project project = new Project(
    "sandbox",
    "5656565656565656",
    privateKeyContent
);
```

3.2. To create Organization credentials in Sandbox:

3.2.1. Log into [Starkinfra Sandbox](https://web.sandbox.starkinfra.com)

3.2.2. Go to Menu > Integrations

3.2.3. Click on the "Organization public key" button

3.2.4. Upload the public key you created in section 2 (only a legal representative of the organization can upload the public key)

3.2.5. Click on your profile picture and then on the "Organization" menu to get the Organization ID

3.2.6. Use the Organization ID and private key to create the object below:

```java
import com.starinfra.*;

// Get your private key from an environment variable or an encrypted database.
// This is only an example of a private key content. You should use your own key.
String privateKeyContent = """
-----BEGIN EC PARAMETERS-----
BgUrgQQACg==
-----END EC PARAMETERS-----
-----BEGIN EC PRIVATE KEY-----
MHQCAQEEIMCwW74H6egQkTiz87WDvLNm7fK/cA+ctA2vg/bbHx3woAcGBSuBBAAK
oUQDQgAE0iaeEHEgr3oTbCfh8U2L+r7zoaeOX964xaAnND5jATGpD/tHec6Oe9U1
IF16ZoTVt1FzZ8WkYQ3XomRD4HS13A==
-----END EC PRIVATE KEY-----
""";

Organization organization = new Organization(
    "5656565656565656",
    "sandbox",
    privateKeyContent,
    null, // You only need to set the workspaceId when you are operating a specific workspaceId
);

// To dynamically use your organization credentials in a specific workspaceId,
// you can use the Organization.replace() method:
Balance balance = Balance.get(Organization.replace(organization, "4848484848484848"));
System.out.println(balance);
```

NOTE 1: Never hard-code your private key. Get it from an environment variable or an encrypted database.

NOTE 2: We support `'sandbox'` and `'production'` as environments.

NOTE 3: The credentials you registered in `sandbox` do not exist in `production` and vice versa.


## 4. Setting up the user

There are three kinds of users that can access our API: **Organization**, **Project**, and **Member**.

- `Project` and `Organization` are designed for integrations and are the ones meant for our SDKs.
- `Member` is the one you use when you log into our webpage with your e-mail.

There are two ways to inform the user to the SDK:

4.1 Passing the user as an argument in all functions:

```java
import com.starkinfra.*;

Balance balance = Balance.get(project); # or organization
```

4.2 Set it as a default user in the SDK:

```java
import com.starkinfra.*;

Settings.user = project; # or organization

Balance balance = Balance.get();
```

Just select the way of passing the user that is more convenient to you.
On all following examples, we will assume a default user has been set.

## 5. Setting up the error language

The error language can also be set in the same way as the default user:

```java
import com.starkinfra.*;

Settings.language = "en-US";
```

Language options are "en-US" for English and "pt-BR" for Brazilian Portuguese. English is the default.

# Resource listing and manual pagination

Almost all SDK resources provide a `query` and a `page` function.

- The `query` function provides a straightforward way to efficiently iterate through all results that match the filters you inform,
  seamlessly retrieving the next batch of elements from the API only when you reach the end of the current batch.
  If you are not worried about data volume or processing time, this is the way to go.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 200);
Generator<PixRequest> requests = PixRequest.query(params);

for (PixRequest request : requests){
    System.out.println(request);
}
```

- The `page` function gives you full control over the API pagination. With each function call, you receive up to
  100 results and the cursor to retrieve the next batch of elements. This allows you to stop your queries and
  pick up from where you left off whenever it is convenient. When there are no more elements to be retrieved, the returned cursor will be `null`.

```java
import com.starkinfra.*;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 50);
params.put("cursor", null);

while (true) {
    PixRequest.Page page = PixRequest.page(params);
    for (PixRequest request: page.request) {
        System.out.println(request);
    }
    if (page.cursor == null) {
        break;
    }
    params.put("cursor", page.cursor);
}
```

To simplify the following SDK examples, we will only use the `query` function, but feel free to use `page` instead.

# Testing in Sandbox

Your initial balance is zero. For many operations in Stark Infra, you'll need funds
in your account, which can be added to your balance by creating a starkbank.Invoice.

In the Sandbox environment, most of the created starkbank.Invoices will be automatically paid,
so there's nothing else you need to do to add funds to your account. Just create
a few starkbank.Invoices and wait around a bit.

In Production, you (or one of your clients) will need to actually pay this starkbank.Invoice
for the value to be credited to your account.

# Usage

Here are a few examples on how to use the SDK. If you have any doubts, use the built-in
`help()` function to get more info on the desired functionality
(for example: `help(starkinfra.IssuingInvoice.create)`)

## Issuing

### Query IssuingProducts

To take a look at the sub-issuer Products available to you, just run the following:

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;

Generator<IssuingProduct> products = IssuingProduct.query();

for (IssuingProduct product : products) {
    System.out.println(product);
}
```

This will tell which card products and card number prefixes you have at your disposal.

### Create IssuingHolders

You can create card holders to which your cards will be bound.
They support spending rules that will apply to all underlying cards.

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

List<IssuingHolder> holders = new ArrayList<>();
HashMap<String, Object> data = new HashMap<>();
data.put("name", "Iron Bank S.A.");
data.put("externalId", "1325");
data.put("taxId", "012.345.678-90");
data.put("tags", new String[]{"lannister", "debts"});

HashMap<String, Object> rule = new HashMap<>();
rule.put("name", "General USD");
rule.put("interval", "day");
rule.put("amount", 100000);
rule.put("currencyCode", "USD");
data.put("rules", new IssuingRule[]{new IssuingRule(rule)});
holders.add(new IssuingHolder(data));

holders = IssuingHolder.create(holders);

for (IssuingHolder holder : holders) {
    System.out.println(holder);
}
```

### Query IssuingHolders

You can query multiple holders according to filters.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;

Generator<IssuingHolder> holders = IssuingHolder.query();

for (IssuingHolder holder : holders) {
    System.out.println(holder);
}
```

### Cancel an IssuingHolder

To cancel a single Issuing Holder by its id, run:

```java
import com.starkinfra.*;

IssuingHolder holder = IssuingHolder.cancel("6668150653321216");

System.out.println(holder);
```

### Get an IssuingHolder

To get a single Issuing Holder by its id, run:

```java
import com.starkinfra.*;

IssuingHolder holder = IssuingHolder.get("6668150653321216");

System.out.println(holder);
```

### Query IssuingHolder logs

You can query holder logs to better understand their life cycles.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 3);

Generator<IssuingHolder.Log> logs = IssuingHolder.Log.query(params);

for (IssuingHolder.Log log : logs) {
    System.out.println(log);
}
```

### Get an IssuingHolder log

You can also get a specific log by its id.

```java
import com.starkinfra.*;
        
IssuingHolder.Log log = IssuingHolder.Log.get("6381355445256192");

System.out.println(log);
```

### Create IssuingCards

You can issue cards with specific spending rules.

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

List<IssuingCard> cards = new ArrayList<>();
HashMap<String, Object> data = new HashMap<>();
data.put("holderName", "Developers");
data.put("holderTaxId", "012.345.678-90");
data.put("holderExternalId", "12345");

HashMap<String, Object> rule = new HashMap<>();
rule.put("name", "general");
rule.put("interval", "week");
rule.put("amount", 50000);
rule.put("currencyCode", "USD");
data.put("rules", new IssuingRule[]{new IssuingRule(rule)});
cards.add(new IssuingHolder(data));

cards = IssuingCard.create(cards);

for (IssuingCard card : cards){
    System.out.println(card);
}
```

### Create IssuingCards without a holder

A physical card can be created without a holder and have one assigned later, while it is still "pending".
Omit holderName, holderTaxId and holderExternalId (send all three or none of them). The API rejects
virtual cards without a holder. The holder fields come back as empty strings.

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

List<Object> cards = new ArrayList<>();
HashMap<String, Object> data = new HashMap<>();
data.put("productId", "52091969");
data.put("type", "physical");
data.put("tags", new String[]{"department: tech"});
cards.add(data);

List<IssuingCard> created = IssuingCard.create(cards);

for (IssuingCard card : created){
    System.out.println(card);
}
```

To assign a holder to a card created without one, send holderName, holderTaxId and holderExternalId
(all three or none) while the card is still "pending". The holder can be assigned and the card
activated in the same call by also sending status "active" and the pin.

```java
import com.starkinfra.*;
import java.util.HashMap;

HashMap<String, Object> patchData = new HashMap<>();
patchData.put("holderName", "Developers");
patchData.put("holderTaxId", "012.345.678-90");
patchData.put("holderExternalId", "1234");
patchData.put("status", "active");
patchData.put("pin", "1234");

IssuingCard card = IssuingCard.update("5155165527080960", patchData);

System.out.println(card);
```

### Update several IssuingCards at once

Holders can be assigned to several pending cards in a single request. The API applies the whole list or none
of it. Each item is a map with the card "id" and the fields the API accepts in this route: status, rules, tags and the
three holder fields (pin and displayName are accepted only when updating a single card).

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

List<Map<String, Object>> items = new ArrayList<>();
for (String id : new String[]{"5155165527080960", "5656565656565656"}) {
    HashMap<String, Object> item = new HashMap<>();
    item.put("id", id);
    item.put("holderName", "Developers");
    item.put("holderTaxId", "012.345.678-90");
    item.put("holderExternalId", "1234");
    items.add(item);
}

List<IssuingCard> cards = IssuingCard.updateMulti(items);

for (IssuingCard card : cards){
    System.out.println(card);
}
```

### Query IssuingCards

You can get a list of created cards given some filters.

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import com.starkinfra.utils.Generator;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 3);

Generator<IssuingCard> cards = IssuingCard.query(params);

for (IssuingCard card : cards) {
    System.out.println(card);
}
```

### Get an IssuingCard

After its creation, information on a card may be retrieved by its id.

```java
import com.starkinfra.*;

IssuingCard card = IssuingCard.get("5186529903247360");

System.out.println(card);
```

### Update an IssuingCard

You can update a specific card by its id.

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

Map<String, Object> data = new HashMap<>();;
data.put("status", "blocked");

IssuingCard card = IssuingCard.update("5760854205136896", data);

System.out.println(card);
``` 

### Cancel an IssuingCard

You can also cancel a card by its id.

```java
import com.starkinfra.*;

IssuingCard card = IssuingCard.cancel("5760854205136896");

System.out.println(card);
```

### Query IssuingCard logs

Logs are pretty important to understand the life cycles of a card.

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import com.starkinfra.utils.Generator;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 3);

Generator<IssuingCard.Log> logs = IssuingCard.Log.query(params);

for (IssuingCard.Log log : logs) {
    System.out.println(log);
}
```

### Get an IssuingCard log

You can get a single log by its id.

```java
import com.starkinfra.*;

IssuingCard.Log log = IssuingCard.Log.get("5642114708799488");

System.out.println(log);
```

### Query IssuingDesigns

You can get a list of available designs given some filters.

```java
import com.starkinfra.*;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 3);
Generator<IssuingDesign> designs = IssuingDesign.query(params);

for (IssuingDesign design : designs) {
    System.out.println(design);
}
```

### Get an IssuingDesign

Information on a design may be retrieved by its id.

```java
import com.starkinfra.*;

IssuingDesign design = IssuingDesign.get("5747368922185728");

System.out.println(design);
```

### Query IssuingBillingInvoices

You can get a list of issuing billing invoices given some filters.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 3);
params.put("after", "2019-04-01");
params.put("before", "2030-04-30");
Generator<IssuingBillingInvoice> invoices = IssuingBillingInvoice.query(params);

for (IssuingBillingInvoice invoice : invoices) {
    System.out.println(invoice);
}
```

### Get an IssuingBillingInvoice

Information on a single issuing billing invoice may be retrieved by its id.

```java
import com.starkinfra.*;

IssuingBillingInvoice invoice = IssuingBillingInvoice.get("5656565656565656");

System.out.println(invoice);
```

### Query IssuingBillingTransactions

You can get a list of issuing billing transactions given some filters.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 3);
params.put("after", "2019-04-01");
params.put("before", "2030-04-30");
Generator<IssuingBillingTransaction> transactions = IssuingBillingTransaction.query(params);

for (IssuingBillingTransaction transaction : transactions) {
    System.out.println(transaction);
}
```

### Query IssuingEmbossingKits

You can get a list of created embossing kits given some filters.

```java
import com.starkinfra.*;

HashMap<String, Object> params = new HashMap<>();
params.put("after", "2022-11-01");
params.put("before", "2022-11-30");

Generator<IssuingEmbossingKit> kits = IssuingEmbossingKit.query(params);

for (IssuingEmbossingKit kit : kits) {
    System.out.println(kit);
}
```

### Get an IssuingEmbossingKit

After its creation, information on an embossing kit may be retrieved by its id.

```java
import com.starkinfra.*;

IssuingEmbossingKit kit = IssuingEmbossingKit.get("5792731695677440");

System.out.println(kit);
```

### Query IssuingStocks

You can get a list of available stocks given some filters.

```java
import com.starkinfra.*;

HashMap<String, Object> params = new HashMap<>();
params.put("after", "2022-11-01");
params.put("before", "2022-11-30");

Generator<IssuingStock> stocks = IssuingStock.query(params);

for (IssuingStock stock : stocks) {
    System.out.println(stock);
}
```

### Get an IssuingStock

Information on a stock may be retrieved by its id.

```java
import com.starkinfra.*;

IssuingStock stock = IssuingStock.get("5792731695677440");

System.out.println(stock);
```

### Query IssuingStock logs

Logs are pretty important to understand the life cycle of a stock.

```java
import com.starkinfra.*;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 150);

Generator<IssuingStock.Log> logs = IssuingStock.Log.query(params);

for (IssuingStock.Log log : logs) {
    System.out.println(log);
}
```

### Get an IssuingStock log

You can get a single log by its id.

```java
import com.starkinfra.*;

IssuingStock.Log log = IssuingStock.Log.get("5809977331548160");

System.out.println(log);
```

### Create IssuingRestocks

You can order restocks for a specific IssuingStock.

```java
import com.starkinfra.*;

List<IssuingRestock> restocks = new ArrayList<>();
HashMap<String, Object> data = new HashMap<>();
data.put("count", 200);
data.put("stockId", "5136459887542272");
restocks.add(new IssuingRestock(data));

restocks = IssuingRestock.create(restocks);

for (IssuingRestock restock : restocks) {
    System.out.println(restock);
}
```

### Query IssuingRestocks

You can get a list of created restocks given some filters.

```java
import com.starkinfra.*;

HashMap<String, Object> params = new HashMap<>();
params.put("after", "2022-11-01");
params.put("before", "2022-11-30");

Generator<IssuingRestock> restocks = IssuingRestock.query(params);

for (IssuingRestock restock : restocks) {
    System.out.println(restock);
}
```

### Get an IssuingRestock

After its creation, information on a restock may be retrieved by its id.

```java
import com.starkinfra.*;

IssuingRestock restock = IssuingRestock.get("5664445921492992");

System.out.println(restock);
```

### Query IssuingRestock logs

Logs are pretty important to understand the life cycle of a restock.

```java
import com.starkinfra.*;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 150);

Generator<IssuingRestock.Log> logs = IssuingRestock.Log.query(params);

for (IssuingRestock.Log log : logs) {
    System.out.println(log);
}
```

### Get an IssuingRestock log

You can get a single log by its id.

```java
import com.starkinfra.*;

IssuingStock.Log log = IssuingStock.Log.get("6310318875607040");

System.out.println(log);
```

### Create IssuingStockRules

You can create notification rules for a specific IssuingStock. When the linked stock balance reaches the minimum balance, the listed recipients are notified.

```java
import com.starkinfra.*;

List<IssuingStockRule> rules = new ArrayList<>();
HashMap<String, Object> data = new HashMap<>();
data.put("minimumBalance", 10000);
data.put("stockId", "5136459887542272");
rules.add(new IssuingStockRule(data));

rules = IssuingStockRule.create(rules);

for (IssuingStockRule rule : rules) {
    System.out.println(rule);
}
```

### Query IssuingStockRules

You can get a list of created stock rules given some filters.

```java
import com.starkinfra.*;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 150);

Generator<IssuingStockRule> rules = IssuingStockRule.query(params);

for (IssuingStockRule rule : rules) {
    System.out.println(rule);
}
```

### Get an IssuingStockRule

After its creation, information on a stock rule may be retrieved by its id.

```java
import com.starkinfra.*;

IssuingStockRule rule = IssuingStockRule.get("5664445921492992");

System.out.println(rule);
```

### Update an IssuingStockRule

You can update a specific IssuingStockRule by its id.

```java
import com.starkinfra.*;

HashMap<String, Object> patchData = new HashMap<>();
patchData.put("minimumBalance", 20000);

IssuingStockRule rule = IssuingStockRule.update("5664445921492992", patchData);

System.out.println(rule);
```

### Cancel an IssuingStockRule

You can cancel a specific IssuingStockRule by its id.

```java
import com.starkinfra.*;

IssuingStockRule rule = IssuingStockRule.cancel("5664445921492992");

System.out.println(rule);
```

### Create IssuingEmbossingRequests

You can create a request to emboss a physical card.

```java
import com.starkinfra.*;

List<IssuingEmbossingRequest> requests = new ArrayList<>();
HashMap<String, Object> data = new HashMap<>();
data.put("kitId", "5648359658356736");
data.put("cardId", "5714424132272128");
data.put("displayName1", "Antonio Stark");
data.put("shippingCity", "Sao Paulo");
data.put("shippingCountryCode", "BRA");
data.put("shippingDistrict", "Bela Vista");
data.put("shippingService", "loggi");
data.put("shippingStateCode", "SP");
data.put("shippingStreetLine1", "Av. Paulista, 200");
data.put("shippingStreetLine2", "10 andar");
data.put("shippingTrackingNumber", "My_custom_tracking_number");
data.put("shippingZipCode", "12345-678");
data.put("embosserId", "5746980898734080");
requests.add(new IssuingEmbossingRequest(data));

requests = IssuingEmbossingRequest.create(requests);

for (IssuingEmbossingRequest request : requests) {
    System.out.println(request);
}
```

### Query IssuingEmbossingRequests

You can get a list of created embossing requests given some filters.

```java
import com.starkinfra.*;

HashMap<String, Object> params = new HashMap<>();
params.put("after", "2022-11-01");
params.put("before", "2022-11-30");

Generator<IssuingEmbossingRequest> requests = IssuingEmbossingRequest.query(params);

for (IssuingEmbossingRequest request : requests) {
    System.out.println(request);
}
```

### Get an IssuingEmbossingRequest

After its creation, information on an embossing request may be retrieved by its id.

```java
import com.starkinfra.*;

IssuingEmbossingRequest request = IssuingEmbossingRequest.get("5191752558313472");

System.out.println(request);
```

### Query IssuingEmbossingRequest logs

Logs are pretty important to understand the life cycle of an embossing request.

```java
import com.starkinfra.*;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 150);

Generator<IssuingEmbossingRequest.Log> logs = IssuingEmbossingRequest.Log.query(params);

for (IssuingEmbossingRequest.Log log : logs) {
    System.out.println(log);
}
```

### Get an IssuingEmbossingRequest log

You can get a single log by its id.

```java
import com.starkinfra.*;

IssuingEmbossingRequest.Log log = IssuingEmbossingRequest.Log.get("6724771005857792");

System.out.println(log);
```

### Create an IssuingTokenRequest

You can create a request that provides the required data you must send to the wallet app.

```java
List<IssuingTokenRequest> requests = new ArrayList<>();
HashMap<String, Object> data = new HashMap<>();
data.put("cardId", "5189831499972623");
data.put("walletId", "google");
data.put("methodCode", "app");
requests.add(new IssuingTokenRequest(data));

requests = IssuingTokenRequest.create(requests);

for (IssuingTokenRequest request : requests) {
    System.out.println(request);
};
```

### Process Token authorizations

It's easy to process token authorizations delivered to your endpoint.
Remember to pass the signature header so the SDK can make sure it's StarkInfra that sent you the event.
If you do not approve or decline the authorization within 2 seconds, the authorization will be denied.

```java
import com.starkinfra.*;
import java.util.Map;
import java.util.TreeMap;

Request request = Listener.listen(); // this is the method you made to get the events posted to your tokenActivationUrl endpoint

String content = request.content.toString();
Map<String, String> headers = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
headers.putAll(request.headers);
String signature = headers.get("digital-signature");

IssuingToken event = IssuingToken.parse(content, signature);

sendResponse(  // you should also implement this method
    IssuingToken.responseAuthorization(  // this optional method just helps you build the response JSON
        "accepted",
        new HashMap<>{"type": "app", "value": "com.subissuer.android"},
        "4584031664472031",
        new String[]{"token", "user/1234"}
    );
);

// or 

sendResponse(
    IssuingToken.responseAuthorization(
        "denied",
        "other",
        new String[]{"other-id/456"}
    );
);
```

### Process Token activations

It's easy to process token activation notifications delivered to your endpoint.
Remember to pass the signature header so the SDK can make sure it's Stark Infra that sent you the event.

```java
import com.starkinfra.*;
import java.util.Map;
import java.util.TreeMap;

Request request = Listener.listen(); // this is the method you made to get the events posted to your tokenActivationUrl endpoint

String content = request.content.toString();
Map<String, String> headers = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
headers.putAll(request.headers);
String signature = headers.get("digital-signature");

IssuingTokenActivation event = IssuingTokenActivation.parse(content, signature);
```

After that, you may generate the activation code and send it to the cardholder.
The cardholder enters the received code in the wallet app. We'll receive and send it to
tokenAuthorizationUrl for your validation. Completing the provisioning process.

```java
sendResponse(  // you should also implement this method
    IssuingToken.responseActivation(  // this optional method just helps you build the response JSON
        "approved",
        new String[]{"token", "user/1234"}
    );
);

// or 

sendResponse(
    IssuingToken.responseActivation(
        "denied",
        "other",
        new String[]{"other-id/456"}
    );
);
```

### Get an IssuingToken

You can get a single token by its id.

```java
import com.starkinfra.*;

IssuingToken token = IssuingToken.get("5155165527080960");

System.out.println(token);
```

### Query IssuingTokens

You can get a list of created tokens given some filters.

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import com.starkinfra.utils.Generator;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 5);
params.put("after", "2022-01-01");
params.put("before", "2023-03-01");
params.put("status", "active");
params.put("cardIds", ["5656565656565656", "4545454545454545"]);
params.put("externalIds", ["DSHRMC00002626944b0e3b539d4d459281bdba90c2588791", "DSHRMC00002626941c531164a0b14c66ad9602ee716f1e85"]);

Generator<IssuingToken> tokens = IssuingToken.query(params);

for (IssuingToken token : tokens) {
    System.out.println(token);
}
```

### Update an IssuingToken

You can update a specific token by its id.

```java
import com.starkinfra.*;
import java.util.HashMap;

HashMap<String, Object> patchData = new HashMap<>();
patchData.put("status", "blocked");

IssuingToken token = IssuingToken.update("5155165527080960", patchData);

System.out.println(token);
```

### Cancel an IssuingToken

You can also cancel a token by its id.

```javascript
import com.starkinfra.*;
import java.util.HashMap;

IssuingToken token = IssuingToken.cancel("5155165527080960");

System.out.println(token);
```

### Get an IssuingTokenDesign

You can get a single design by its id.

```java
import com.starkinfra.*;

IssuingTokenDesign design = IssuingTokenDesign.get("5749080709922816");

System.out.println(designs);
```

### Query IssuingTokenDesigns

You can get a list of available designs given some filters.

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import com.starkinfra.utils.Generator;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 5);
params.put("after", "2022-01-01");
params.put("before", "2023-03-01");

Generator<IssuingTokenDesign> designs = IssuingTokenDesign.query(params);

for (IssuingTokenDesign design : designs) {
    System.out.println(design);
}
```

## Get an IssuingTokenDesign PDF

A design PDF can be retrieved by its id.

```java
import java.io.File;
import com.starkinfra.*;
import java.io.InputStream;
import java.nio.file.StandardCopyOption;

InputStream pdf = IssuingTokenDesign.pdf("5155165527080960");

java.nio.file.Files.copy(
    pdf,
    new File("token.pdf").toPath(),
    StandardCopyOption.REPLACE_EXISTING
);
```

### Process Purchase authorizations

It's easy to process purchase authorizations delivered to your endpoint.
Remember to pass the signature header so the SDK can make sure it's StarkInfra that sent you the event.
If you do not approve or decline the authorization within 2 seconds, the authorization will be denied.

```java
import com.starkinfra.*;
import java.util.Map;
import java.util.TreeMap;

Request request = Listener.listen(); // this is the method you made to get the events posted to your tokenActivationUrl endpoint

String content = request.content.toString();
Map<String, String> headers = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
headers.putAll(request.headers);
String signature = headers.get("digital-signature");

IssuingAuthorization event = IssuingAuthorization.parse(content, signature);

sendResponse(  // you should also implement this method
    IssuingAuthorization.response(  // this optional method just helps you build the response JSON
        "accepted",
        authorization.amount,
        new String[]{"my-purchase-id/123"}
    );
);

// or 

sendResponse(
    IssuingAuthorization.response(
        "denied",
        "other",
        new String[]{"other-id/456"}
    );
);
```

### Query IssuingPurchases

You can get a list of created purchases given some filters.

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 3);

Generator<IssuingPurchase> purchases = IssuingPurchase.query(params);

for (IssuingPurchase purchase : purchases) {
    System.out.println(purchase);
}
```

### Get an IssuingPurchase

After its creation, information on a purchase may be retrieved by its id.

```java
import com.starkinfra.*;

IssuingPurchase purchase = IssuingPurchase.get("5302186862968832");

System.out.println(purchase);
```

### Update an IssuingPurchase

You can update a specific purchase by its id.

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

Map<String, Object> patchData = new HashMap<>();
patchData.put("description", "war supply");
patchData.put("tags", new String[]{"Arya", "Stark"});

IssuingPurchase purchase = IssuingPurchase.update("5760854205136896", patchData);

System.out.println(purchase);
``` 

### Query IssuingPurchase logs

Logs are pretty important to understand the life cycles of a purchase.

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import com.starkinfra.utils.Generator;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 3);

Generator<IssuingPurchase.Log> logs = IssuingPurchase.Log.query(params);

for (IssuingPurchase.Log log : logs) {
    System.out.println(log);
}
```

### Get an IssuingPurchase log

You can get a single log by its id.

```java
import com.starkinfra.*;

IssuingPurchase.Log log = IssuingPurchase.Log.get("5642114708799488");

System.out.println(log);
```

### Create IssuingInvoices

You can create Pix invoices to transfer money from accounts you have in any bank to your Issuing balance,
allowing you to run your issuing operation.

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

HashMap<String, Object> data = new HashMap<>();
data.put("amount", 1000);
IssuingInvoice invoice = new IssuingInvoice(data);

invoice = IssuingInvoice.create(invoice);

System.out.println(invoice);
```

### Get an IssuingInvoice

After its creation, information on an invoice may be retrieved by its id.
Its status indicates whether it's been paid.

```java
import com.starkinfra.*;

IssuingInvoice invoice = IssuingInvoice.get("5396424728510464");

System.out.println(invoice);
```

### Query IssuingInvoices

You can get a list of created invoices given some filters.

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import com.starkinfra.utils.Generator;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 3);

Generator<IssuingInvoice> invoices = IssuingInvoice.query(params);

for (IssuingInvoice invoice : invoices) {
    System.out.println(invoice);
}
```

### Query IssuingInvoice logs

Logs are pretty important to understand the life cycles of an invoice.

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import com.starkinfra.utils.Generator;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 3);

Generator<IssuingInvoice.Log> logs = Issuinginvoice.Log.query(params);

for (Issuinginvoice.Log log : logs) {
    System.out.println(log);
}
```

### Get an IssuingInvoice log

You can also get a specific log by its id.

```java
import com.starkinfra.*;

IssuingInvoice.Log log = IssuingInvoice.Log.get("4899337284878336");

System.out.println(log);
```

### Create IssuingWithdrawals

You can create withdrawals to send cash back from your Issuing balance to your Banking balance
by using the Withdrawal resource.

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

HashMap<String, Object> data = new HashMap<>();
data.put("amount", 1000);
data.put("externalId", "1234");
data.put("description", "Sending back");
IssuingWithdrawal withdrawal = new IssuingWithdrawal(data);

withdrawal = IssuingWithdrawal.create(withdrawal);

System.out.println(withdrawal);
```

### Get an IssuingWithdrawal

After its creation, information on a withdrawal may be retrieved by its id.

```java
import com.starkinfra.*;

IssuingWithdrawal withdrawal = IssuingWithdrawal.get("5646309415452672");

System.out.println(withdrawal);
```

### Query IssuingWithdrawals

You can get a list of created invoices given some filters.

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import com.starkinfra.utils.Generator;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 3);

Generator<IssuingWithdrawal> withdrawals = IssuingWithdrawal.query(params);

for (IssuingWithdrawal withdrawal : withdrawals){
    System.out.println(withdrawal);
}
```

### Get your IssuingBalance

To know how much money you have available to run authorizations, run:

```java
import com.starkinfra.*;

IssuingBalance balance = IssuingBalance.get();

System.out.println(balance);
```

### Query IssuingTransactions

To understand your balance changes (issuing statement), you can query
transactions. Note that our system creates transactions for you when
you make purchases, withdrawals, receive issuing invoice payments, for example.

```java
import com.starkinfra.utils.Generator;
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 3);
params.put("after", "2020-01-01");
params.put("before", "2020-03-01")
        
Generator<IssuingWithdrawal> transactions = IssuingWithdrawal.query(params);

for (IssuingWithdrawal transaction : transactions) {
    System.out.println(transaction);
}
```

### Get an IssuingTransaction

You can get a specific transaction by its id:

```java
import com.starkbank.*;

IssuingTransaction transaction = IssuingTransaction.get("5396424728510464");

System.out.println(transaction);
```
### Issuing Enums

#### Query MerchantCategories

You can query any merchant categories using this resource.
You may also use MerchantCategories to define specific category filters in IssuingRules.
Either codes (which represents specific MCCs) or types (code groups) will be accepted as filters.

```java
import com.starkinfra.utils.Generator;
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("search", "food");

Generator<MerchantCategory> categories = MerchantCategory.query(params);

for (MerchantCategory category : categories) {
    System.out.println(category);
}
```

#### Query MerchantCountries

You can query any merchant countries using this resource.
You may also use MerchantCountries to define specific country filters in IssuingRules.

```java
import com.starkinfra.utils.Generator;
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("search", "brazil");

Generator<MerchantCountry> countries = MerchantCountry.query(params);

for (MerchantCountry country : countries) {
    System.out.println(country);
}
```

#### Query CardMethods

You can query available card methods using this resource.
You may also use CardMethods to define specific purchase method filters in IssuingRules.

```java
import com.starkinfra.utils.Generator;
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("search", "token");

Generator<CardMethod> methods = CardMethod.query(params);

for (CardMethod method : methods) {
    System.out.println(method);
}
```

## Pix

### Create PixRequests

You can create a Pix request to transfer money from one of your users to anyone else:

```java
import com.starkinfra.*;
import com.starkinfra.utils.EndToEndId;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

List<PixRequest> requests = new ArrayList<>();
HashMap<String, Object> data = new HashMap<>();
data.put("amount", 1000);
data.put("externalId", "my-external-id:021243543252345");
data.put("senderAccountNumber", "76543-8");
data.put("senderBranchCode", "2201");
data.put("senderAccountType", "checking");
data.put("senderName", "checking");
data.put("senderTaxId", "594.739.480-42");
data.put("receiverBankCode", "20018183");
data.put("receiverAccountNumber", "00000-0");
data.put("receiverBranchCode", "0001");
data.put("receiverAccountType", "checking");
data.put("receiverName", "Daenerys Targaryen Stormborn");
data.put("receiverTaxId", "012.345.678-90");
data.put("endToEndId",EndToEndId.create("20018183"));
data.put("reason", "customerRequest");
requests.add(new PixRequest(data));

requests = PixRequest.create(requests);

for (PixRequest request : requests){
    System.out.println(request);
}
```

### Query PixRequests

You can query multiple Pix requests according to filters.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10);
params.put("after", "2020-04-01");
params.put("before", "2020-04-30");
params.put("status", new String[] {"success", "failed"});
params.put("tags", new String[] {"iron", "suit"});
params.put("endToEndIds", new String[] {"E79457883202101262140HHX553UPqeq", "E79457883202101262140HHX55ghz77r"});

Generator<PixRequest> requests = PixRequest.query(params);

for (PixRequest request : requests){
    System.out.println(request);
}
```

### Get a PixRequest

After its creation, information on a Pix request may be retrieved by its id. Its status indicates whether it has been paid.

```java
import com.starkinfra.*;

PixRequest request = PixRequest.get("5155966664310784");

System.out.println(request);
```

### Process inbound PixRequest authorizations

It's easy to process authorization requests that arrived at your endpoint.
Remember to pass the signature header so the SDK can make sure it's StarkInfra that sent you the event.
If you do not approve or decline the authorization within 1 second, the authorization will be denied.

```java
import com.starkinfra.*;
import java.util.Map;
import java.util.TreeMap;

Request request = Listener.listen(); // this is your handler to listen for authorization requests

String content = request.content.toString();
Map<String, String> headers = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
headers.putAll(request.headers);
String signature = headers.get("digital-signature");

PixRequest request = PixRequest.parse(content, signature);

System.out.println(request);
```

### Query PixRequest logs

You can query Pix request logs to better understand Pix request life cycles.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10);
params.put("after", "2020-04-01");
params.put("before", "2020-04-30");

Generator<PixRequest.Log> logs = PixRequest.Log.query(params);

for (PixRequest.Log log : logs){
    System.out.println(log);
}
```

### Get a PixRequest log

You can also get a specific log by its id.

```java
import com.starkinfra.*;

PixRequest.Log log = PixRequest.Log.get("6532638269505536");

System.out.println(log);
```

### Create PixReversals

You can reverse a Pix request by whole or by a fraction of its amount using a Pix reversal.

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

List<PixReversal> reversals = new ArrayList<>();
HashMap<String, Object> data = new HashMap<>();
data.put("amount", 1000);
data.put("externalId", "my-external-id:17238435823958934");
data.put("endToEndId", "E00000000202201060100rzsJzG9PzMg");
data.put("reason", "fraud");
reversals.add(new PixReversal(data));

reversals = PixReversal.create(reversals);

for (PixReversal reversal : reversals){
    System.out.println(reversal);
}
```

### Query PixReversals

You can query multiple Pix reversals according to filters.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10);
params.put("after", "2020-04-01");
params.put("before", "2020-04-30");
params.put("status", new String[] {"success", "failed"});
params.put("tags", new String[] {"iron", "suit"});
params.put("returnIds", new String[] {"D20018183202202030109X3OoBHG74wo", "D20018183202202030109X3OoBHGxc22"});

Generator<PixReversal> reversals = PixReversal.query(params);

for (PixReversal reversal : reversals){
    System.out.println(reversal);
}
```

### Get a PixReversal

After its creation, information on a Pix reversal may be retrieved by its id.
Its status indicates whether it has been paid.

```java
import com.starkinfra.*;

PixReversal reversal = PixReversal.get("5155966664310784");

System.out.println(reversal);
```

### Process inbound PixReversal authorizations

It's easy to process authorization requests that arrived at your endpoint.
Remember to pass the signature header so the SDK can make sure it's StarkInfra that sent you the event.
If you do not approve or decline the authorization within 1 second, the authorization will be denied.

```java
import com.starkinfra.*;
import java.util.Map;
import java.util.TreeMap;

Request request = Listener.listen(); // this is your handler to listen for authorization requests

String content = request.content.toString();
Map<String, String> headers = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
headers.putAll(request.headers);
String signature = headers.get("digital-signature");

PixReversal request = PixReversal.parse(content, signature);

System.out.println(request);
```

### Query PixReversal logs

You can query Pix reversal logs to better understand Pix reversal life cycles.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10);
params.put("after", "2020-04-01");
params.put("before", "2020-04-30");

Generator<PixReversal.Log> logs = PixReversal.Log.query(params);

for (PixReversal.Log log : logs){
    System.out.println(log);
}
```

### Get a PixReversal log

You can also get a specific log by its id.

```java
import com.starkinfra.*;

PixReversal.Log log = PixReversal.Log.get("6532638269505536");

System.out.println(log);
```

### Create a PixPullSubscription

You can create a Pix Pull Subscription, which is a recurrent debit authorization that allows the receiver to trigger automatic Pix debits from the sender's account.

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

List<PixPullSubscription> subscriptions = new ArrayList<>();
HashMap<String, Object> data = new HashMap<>();
data.put("bacenId", "RR0000000120250101speaPpiOWVA");
data.put("externalId", "my-external-id:1746028260");
data.put("installmentStart", "2026-06-01");
data.put("interval", "month");
data.put("receiverName", "Edward Stark");
data.put("receiverTaxId", "012.345.678-90");
data.put("receiverBankCode", "20018183");
data.put("referenceCode", "contract-12345");
data.put("senderAccountNumber", "76543-8");
data.put("senderBankCode", "20018183");
data.put("senderBranchCode", "2201");
data.put("senderCityCode", "3550308");
data.put("senderTaxId", "594.739.480-42");
data.put("amount", 10000L);
subscriptions.add(new PixPullSubscription(data));

subscriptions = PixPullSubscription.create(subscriptions);

for (PixPullSubscription subscription : subscriptions){
    System.out.println(subscription);
}
```

### Query PixPullSubscriptions

You can query multiple Pix Pull Subscriptions according to filters.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10);
params.put("after", "2020-04-01");
params.put("before", "2020-04-30");
params.put("status", new String[] {"created", "active"});

Generator<PixPullSubscription> subscriptions = PixPullSubscription.query(params);

for (PixPullSubscription subscription : subscriptions){
    System.out.println(subscription);
}
```

### Get a PixPullSubscription

After its creation, information on a Pix Pull Subscription may be retrieved by its id.

```java
import com.starkinfra.*;

PixPullSubscription subscription = PixPullSubscription.get("5656565656565656");

System.out.println(subscription);
```

### Update a PixPullSubscription

A Pix Pull Subscription can be approved or denied by patching its status. When denying, a reason must be provided.

```java
import com.starkinfra.*;
import java.util.HashMap;

HashMap<String, Object> patchData = new HashMap<>();
patchData.put("status", "approved");

PixPullSubscription subscription = PixPullSubscription.update("5656565656565656", patchData);

System.out.println(subscription);
```

### Cancel a PixPullSubscription

Cancel a Pix Pull Subscription. Allowed reasons: `accountClosed`, `receiverOrganizationClosed`, `subscriptionRequestFailed`, `fraud`, `receiverUserRequested`, `paymentNotFound`.

```java
import com.starkinfra.*;

PixPullSubscription subscription = PixPullSubscription.cancel("5656565656565656", "receiverUserRequested");

System.out.println(subscription);
```

### Query PixPullSubscription logs

You can query Pix Pull Subscription logs to better understand subscription life cycles.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10);
params.put("after", "2020-04-01");
params.put("before", "2020-04-30");

Generator<PixPullSubscription.Log> logs = PixPullSubscription.Log.query(params);

for (PixPullSubscription.Log log : logs){
    System.out.println(log);
}
```

### Get a PixPullSubscription log

You can also get a specific log by its id.

```java
import com.starkinfra.*;

PixPullSubscription.Log log = PixPullSubscription.Log.get("6532638269505536");

System.out.println(log);
```

### Parse a PixPullSubscription

Create a single PixPullSubscription object from a content string received from a handler listening at the subscription url.
If the provided digital signature does not check out with the Stark Infra public key, a com.starkcore.error.InvalidSignatureError will be raised.

```java
import com.starkinfra.*;
import java.util.Map;
import java.util.TreeMap;

Request request = Listener.listen(); // this is your handler to listen for events sent to your subscription url

String content = request.content.toString();
Map<String, String> headers = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
headers.putAll(request.headers);
String signature = headers.get("digital-signature");

PixPullSubscription subscription = PixPullSubscription.parse(content, signature);

System.out.println(subscription);
```

### Create a PixPullRequest

You can create a Pix Pull Request to trigger the automatic debit linked to an active Pix Pull Subscription, collecting the agreed amount within the current billing cycle.

```java
import com.starkinfra.*;
import com.starkinfra.utils.EndToEndId;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

List<PixPullRequest> requests = new ArrayList<>();
HashMap<String, Object> data = new HashMap<>();
data.put("amount", 10000L);
data.put("due", "2026-06-10T10:30:00.000000+00:00");
data.put("endToEndId", EndToEndId.create("20018183"));
data.put("receiverAccountNumber", "00000-0");
data.put("receiverAccountType", "payment");
data.put("receiverBankCode", "20018183");
data.put("reconciliationId", "conciliation-12345");
data.put("subscriptionId", "5656565656565656");
requests.add(new PixPullRequest(data));

requests = PixPullRequest.create(requests);

for (PixPullRequest request : requests){
    System.out.println(request);
}
```

### Query PixPullRequests

You can query multiple Pix Pull Requests according to filters.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10);
params.put("after", "2020-04-01");
params.put("before", "2020-04-30");
params.put("status", new String[] {"created", "scheduled", "success"});
params.put("subscriptionIds", new String[] {"5656565656565656", "4545454545454545"});

Generator<PixPullRequest> requests = PixPullRequest.query(params);

for (PixPullRequest request : requests){
    System.out.println(request);
}
```

### Get a PixPullRequest

After its creation, information on a Pix Pull Request may be retrieved by its id. Its status indicates whether it has been settled.

```java
import com.starkinfra.*;

PixPullRequest request = PixPullRequest.get("5155966664310784");

System.out.println(request);
```

### Process inbound PixPullRequest authorizations

It's easy to process authorization requests that arrived at your endpoint.
Remember to pass the signature header so the SDK can make sure it's StarkInfra that sent you the event.
If you do not approve or decline the authorization within 1 second, the authorization will be denied.

```java
import com.starkinfra.*;
import java.util.Map;
import java.util.TreeMap;

Request request = Listener.listen(); // this is your handler to listen for authorization requests

String content = request.content.toString();
Map<String, String> headers = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
headers.putAll(request.headers);
String signature = headers.get("digital-signature");

PixPullRequest pullRequest = PixPullRequest.parse(content, signature);

System.out.println(pullRequest);
```

### Update a PixPullRequest

A Pix Pull Request can be scheduled or denied by patching its status. When denying, a reason must be provided.

```java
import com.starkinfra.*;
import java.util.HashMap;

HashMap<String, Object> patchData = new HashMap<>();
patchData.put("status", "scheduled");

PixPullRequest request = PixPullRequest.update("5155966664310784", patchData);

System.out.println(request);
```

### Cancel a PixPullRequest

Cancel a Pix Pull Request. Allowed reasons: `accountClosed`, `accountBlocked`, `pixRequestFailed`, `other`, `senderUserRequested`, `receiverUserRequested`.

```java
import com.starkinfra.*;

PixPullRequest request = PixPullRequest.cancel("5155966664310784", "senderUserRequested");

System.out.println(request);
```

### Query PixPullRequest logs

You can query Pix Pull Request logs to better understand Pix Pull Request life cycles.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10);
params.put("after", "2020-04-01");
params.put("before", "2020-04-30");

Generator<PixPullRequest.Log> logs = PixPullRequest.Log.query(params);

for (PixPullRequest.Log log : logs){
    System.out.println(log);
}
```

### Get a PixPullRequest log

You can also get a specific log by its id.

```java
import com.starkinfra.*;

PixPullRequest.Log log = PixPullRequest.Log.get("6532638269505536");

System.out.println(log);
```

### Get your PixBalance

To know how much money you have in your workspace, run:

```java
import com.starkinfra.*;

PixBalance balance = PixBalance.get();

System.out.println(balance);
```

### Create a PixStatement

Statements are only available for direct participants. To create a statement of all the transactions that happened on your workspace during a specific day, run:

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

HashMap<String, Object> data = new HashMap<>();
data.put("after", "2022-01-01");
data.put("before", "2022-01-01");
data.put("type", "transaction");
PixStatement statement = new PixStatement(data);

statement = PixStatement.create(statement);

System.out.println(statement);
```
### Query PixStatements

You can query multiple Pix statements according to filters.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10);
params.put("ids", new String[] {"5155966664310784", "4225966664310755"});

Generator<PixStatement> statements = PixStatement.query(params);

for (PixStatement statement : statements){
    System.out.println(statement);
}
```

### Get a PixStatement

Statements are only available for direct participants. To get a Pix statement by its id:

```java
import com.starkinfra.*;

PixStatement statement = PixStatement.get("5155966664310784");

System.out.println(statement);
```

### Get a PixStatement .csv file

To get a .csv file of a Pix statement using its id, run:

```java
import java.io.File;
import java.io.InputStream;
import java.nio.file.StandardCopyOption;
import com.starkinfra.*;

InputStream csv = PixStatement.csv("6266195376340992");

java.nio.file.Files.copy(
    csv,
    new File("statement.zip").toPath(),
    StandardCopyOption.REPLACE_EXISTING
);
```

### Create a PixKey

You can create a Pix Key to link bank account information to a key id:

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

HashMap<String, Object> data = new HashMap<>();
data.put("accountCreated", "2022-01-01");
data.put("accountNumber", "000000");
data.put("accountType", "savings");
data.put("branchCode", "000");
data.put("name", "Arya Stark");
data.put("taxId", "012.345.678-90");
data.put("id", "+5541998989898");
PixKey key = new PixKey(data);

key = PixKey.create(key);

System.out.println(key);
```

### Query PixKeys

You can query multiple Pix keys according to filters.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10);
params.put("after", "2022-01-20");
params.put("before", "2022-01-24");
params.put("status", "registered");
params.put("ids", new String[] {"+5541998989898", "+5541999999999"});
        
Generator<PixKey> keys = PixKey.query(params);

for (PixKey key : keys){
    System.out.println(key);
}
```

### Get a PixKey

Information on any Pix key may be retrieved by its id and the tax ID of the consulting agent.
If the request results in the creation of a Pix Request, the same end to end id should be used.
If this parameter is not passed, one endToEndId will be automatically created.

```java
import com.starkinfra.*;

PixKey key = PixKey.get("+5541998989898", "012.345.678-90", EndToEndId.create("20018183"));

System.out.println(key);
```

### Update a PixKey

Update the account information linked to a Pix Key.

```java
import com.starkinfra.*;
import java.util.HashMap;

HashMap<String, Object> patchData = new HashMap<>();
patchData.put("name", "Jamie Lannister");

PixKey key = PixKey.update("+5541998989898", "branchTransfer", patchData);

System.out.println(key);
```

### Cancel a PixKey

To cancel a Pix key, run:

```java
import com.starkinfra.*;

PixKey key = PixKey.cancel("+5541998989898");

System.out.println(key);
```

### Query PixKey logs

You can query Pix key logs to better understand Pix key life cycles.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10);
params.put("after", "2020-04-01");
params.put("before", "2020-04-30");

Generator<PixKey.Log> logs = PixKey.Log.query(params);

for (PixKey.Log log : logs){
    System.out.println(log);
}
```

### Get a PixKey log

You can also get a specific log by its id.

```java
import com.starkinfra.*;

PixKey.Log log = PixKey.Log.get("6532638269505536");

System.out.println(log);
```

### Create a PixClaim

You can create a Pix claim to request the transfer of a Pix key from an account on another bank to one of your accounts:

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

HashMap<String, Object> data = new HashMap<>();
data.put("accountCreated", "2022-01-01");
data.put("accountNumber", "000000");
data.put("accountType", "savings");
data.put("branchCode", "000");
data.put("name", "Arya Stark");
data.put("taxId", "012.345.678-90");
data.put("keyId", "+5511989898989");
PixClaim claim = new PixClaim(data);

PixClaim claim = PixClaim.create(claim);

System.out.println(claim);
```

### Query PixClaims

You can query multiple Pix claims according to filters.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10);
params.put("after", "2022-01-20");
params.put("before", "2022-01-24");
params.put("status", "registered");
params.put("keyId", "+5541998989898");

Generator<PixClaim> claims = PixClaim.query(params);

for (PixClaim claim : claims){
    System.out.println(claim);
}
```

### Get a PixClaim

After its creation, information on a Pix claim may be retrieved by its id:

```java
import com.starkinfra.*;

PixClaim claim = PixClaim.get("5155165527080960");

System.out.println(claim);
```

### Update a PixClaim

A Pix Claim can be confirmed or canceled by patching its status.
A received Pix Claim must be confirmed by the donor to be completed.
Ownership Pix Claims can only be canceled by the donor if the reason is "fraud".
A sent Pix Claim can also be canceled.

```java
import com.starkinfra.*;
import java.util.HashMap;

PixClaim claim = PixClaim.update("5155165527080960", "confirmed");

System.out.println(claim);
```

### Query PixClaim logs

You can query Pix claim logs to better understand Pix claim life cycles.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10);
params.put("after", "2020-04-01");
params.put("before", "2020-04-30");

Generator<PixClaim.Log> logs = PixClaim.Log.query(params);

for (PixClaim.Log log : logs){
    System.out.println(log);
}
```

### Get a PixClaim log

You can also get a specific log by its id.

```java
import com.starkinfra.*;

PixClaim.Log log = PixClaim.Log.get("6532638269505536");

System.out.println(log);
```

### Create a PixDirector

To register the Pix director contact information at the Central Bank, run the following:

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

HashMap<String, Object> data = new HashMap<>();
data.put("name", "Edward Stark");
data.put("taxId", "012.345.678-90");
data.put("phone", "+5511999999999");
data.put("email", "ned.stark@company.com");
data.put("password", "12345678");
data.put("teamEmail", "Pix.team@company.com");
data.put("teamPhones", new String[] {"+5511997979797", "+5511996969696"});
PixDirector director = new PixDirector(data);

PixDirector director = PixDirector.create(director);

System.out.println(director);
```

### Create PixInfractions

Pix infractions are used to report transactions that are suspected of fraud, to request a refund or to
reverse a refund. Pix infractions can be created by either participant of a transaction.

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

List infractions = new ArrayList<>();
HashMap<String, Object> data = new HashMap<>();
data.put("referenceId", "E20018183202201201450u34sDGd19lz");
data.put("type", "reversal");
data.put("method", "scam");
data.put("operatorEmail", "fraud@company.com");
data.put("operatorPhone", "+5511989898989");
infractions.add(new PixInfraction(data));

infractions = PixInfraction.create(infractions);

for (PixRequest infraction : infractions){
    System.out.println(infraction);
}
```

### Query PixInfractions

You can query multiple Pix infractions according to filters.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10);
params.put("after", "2022-01-20");
params.put("before", "2022-01-24");
params.put("status", "delivered");
params.put("ids", new String[] {"5155165527080960", "4023146587080960"});

Generator<PixInfraction> infractions = PixInfraction.query(params);

for (PixInfraction infraction : infractions){
    System.out.println(infraction);
}
```

### Get a PixInfraction

After its creation, information on a Pix infraction may be retrieved by its id.

```java
import com.starkinfra.*;

PixInfraction infraction = PixInfraction.get("5155165527080960");

System.out.println(infraction);
```

### Update a PixInfraction

A received Pix Infraction can be confirmed or declined by patching its status.
After a Pix Infraction is patched, its status changes to closed.

```java
import com.starkinfra.*;
import java.util.HashMap;

HashMap<String, Object> patchData = new HashMap<>();
patchData.put("fraudType","scam");
        
PixInfraction infraction = PixInfraction.update("5155165527080960", "agreed", patchData);

System.out.println(infraction);
```

### Cancel a PixInfraction

Cancel a specific Pix Infraction using its id.

```java
import com.starkinfra.*;

PixInfraction infraction = PixInfraction.cancel("5155165527080960");

System.out.println(infraction);
```

### Query PixInfraction logs

You can query Pix infraction logs to better understand Pix infraction's life cycles.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10);
params.put("after", "2020-04-01");
params.put("before", "2020-04-30");

Generator<PixInfraction.Log> logs = PixInfraction.Log.query(params);

for (PixInfraction.Log log : logs){
    System.out.println(log);
}
```

### Get a PixInfraction log

You can also get a specific log by its id.

```java
import com.starkinfra.*;

PixInfraction.Log log = PixInfraction.Log.get("6532638269505536");

System.out.println(log);
```

### Create a PixFraud

Pix Frauds can be created by either participant or automatically when a Pix Infraction is accepted.

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;


List frauds = new ArrayList<>();
HashMap<String, Object> data = new HashMap<>();
data.put("externalId", "my_external_id_1234");
data.put("type", "mule");
data.put("taxId", "01234567890");

frauds = PixFraud.create(frauds);

for (PixFraud fraud : frauds){
    System.out.println(fraud);
}
```

### Query Pix Frauds

You can query multiple Pix frauds according to filters.

```java
import com.starkinfra.*;
import java.util.HashMap;
import com.starkinfra.utils.Generator;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10);
params.put("after", "2022-01-20");
params.put("before", "2022-01-24");
params.put("status", "delivered");
params.put("ids", new String[] {"6638842090094592", "4023146587080960"});

Generator<PixFraud> frauds = PixFrauds.query(params);

for (PixFraud fraud : frauds){
    System.out.println(fraud);
}
```

### Get a PixFraud

After its creation, information on a PixFraud may be retrieved by its ID.

```java
import com.starkinfra.*;

PixFraud fraud = PixFraud.get("6532638269505536");

System.out.println(fraud);
```

### Cancel a PixFraud

To cancel a single Pix Fraud by its id, run:

```java
import com.starkinfra.*;

PixFraud fraud = PixFraud.cancel("6532638269505536");

System.out.println(fraud);
```

### Query PixFraud logs

You can query PixFraud logs to better understand PixFraud life cycles.

```java
import com.starkinfra.*;
import java.util.HashMap;
import com.starkinfra.utils.Generator;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 50);
params.put("after", "2022-01-01");
params.put("before", "2022-01-20");

Generator<PixFraud.Log> logs = PixFraud.Log.query(params);

for (PixFraud.Log log : logs){
    System.out.println(log);
}
```

### Get a PixFraud log

You can also get a specific log by its id.

```java
import com.starkinfra.*;

PixFraud.Log log = PixFraud.Log.get("6532638269505536");

System.out.println(log);
```

### Create PixKeyHolmes

To investigate the registration status of a Pix Key in the Central Bank's DICT,
open up a PixKeyHolmes. The API resolves it asynchronously and reports back whether
the key is registered.

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;


List<PixKeyHolmes> holmes = new ArrayList<>();
HashMap<String, Object> data = new HashMap<>();
data.put("keyId", "+5511989898989");
data.put("tags", new String[]{"travel", "food"});
holmes.add(new PixKeyHolmes(data));

holmes = PixKeyHolmes.create(holmes);

for (PixKeyHolmes sherlock : holmes) {
    System.out.println(sherlock);
}
```

### Query PixKeyHolmes

You can query multiple PixKeyHolmes according to filters.

```java
import com.starkinfra.*;
import java.util.HashMap;
import com.starkinfra.utils.Generator;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10);
params.put("after", "2022-01-20");
params.put("before", "2022-01-24");
params.put("status", "solved");

Generator<PixKeyHolmes> holmes = PixKeyHolmes.query(params);

for (PixKeyHolmes sherlock : holmes) {
    System.out.println(sherlock);
}
```

### Get a PixKeyHolmes

After its creation, information on a PixKeyHolmes may be retrieved by its id.

```java
import com.starkinfra.*;

PixKeyHolmes sherlock = PixKeyHolmes.get("5656565656565656");

System.out.println(sherlock);
```

### Query PixKeyHolmes logs

You can query PixKeyHolmes logs to better understand PixKeyHolmes life cycles.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

List<String> types = new ArrayList<>();
types.add("solved");

List<String> holmesIds = new ArrayList<>();
holmesIds.add("5719405850615809");

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 50);
params.put("after", "2022-01-01");
params.put("before", "2022-01-20");
params.put("types", types);
params.put("holmesIds", holmesIds);

Generator<PixKeyHolmes.Log> logs = PixKeyHolmes.Log.query(params);

for (PixKeyHolmes.Log log : logs) {
    System.out.println(log);
}
```

### Get a PixKeyHolmes log

You can also get a specific log by its id.

```java
import com.starkinfra.*;

PixKeyHolmes.Log log = PixKeyHolmes.Log.get("5155165527080960");

System.out.println(log);
```

### Create PixInternalTransactionReports

Transactions that happen internally — outside of the SPI — must be reported to
the Central Bank. Create a PixInternalTransactionReport for each such transaction.

```java
import com.starkinfra.*;
import com.starkinfra.utils.EndToEndId;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;


List<PixInternalTransactionReport> reports = new ArrayList<>();
HashMap<String, Object> data = new HashMap<>();
data.put("amount", 1234L);
data.put("created", "2026-06-15T17:23:53.980238+00:00");
data.put("endToEndId", EndToEndId.create("00000665"));
data.put("method", "manual");
data.put("referenceType", "request");
data.put("senderAccountNumber", "76543-8");
data.put("senderBranchCode", "2201");
data.put("senderAccountType", "checking");
data.put("senderBankCode", "00000665");
data.put("senderTaxId", "012.345.678-90");
data.put("receiverAccountNumber", "00000-0");
data.put("receiverBranchCode", "0001");
data.put("receiverAccountType", "checking");
data.put("receiverBankCode", "18236120");
data.put("receiverTaxId", "012.345.678-90");
data.put("receiverKeyId", "+5511989898989");
reports.add(new PixInternalTransactionReport(data));

reports = PixInternalTransactionReport.create(reports);

for (PixInternalTransactionReport report : reports) {
    System.out.println(report);
}
```

### Query PixInternalTransactionReports

You can query multiple PixInternalTransactionReports according to filters.

```java
import com.starkinfra.*;
import java.util.HashMap;
import com.starkinfra.utils.Generator;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10);
params.put("after", "2026-01-01");
params.put("before", "2026-12-31");
params.put("status", "success");

Generator<PixInternalTransactionReport> reports = PixInternalTransactionReport.query(params);

for (PixInternalTransactionReport report : reports) {
    System.out.println(report);
}
```

### Get a PixInternalTransactionReport

After its creation, information on a PixInternalTransactionReport may be retrieved by its id.

```java
import com.starkinfra.*;

PixInternalTransactionReport report = PixInternalTransactionReport.get("5656565656565656");

System.out.println(report);
```

### Query PixInternalTransactionReport logs

You can query PixInternalTransactionReport logs to better understand a report's life cycle.

```java
import com.starkinfra.*;
import java.util.HashMap;
import com.starkinfra.utils.Generator;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 50);
params.put("after", "2026-01-01");
params.put("before", "2026-12-31");

Generator<PixInternalTransactionReport.Log> logs = PixInternalTransactionReport.Log.query(params);

for (PixInternalTransactionReport.Log log : logs) {
    System.out.println(log);
}
```

### Get a PixInternalTransactionReport log

You can also get a specific log by its id.

```java
import com.starkinfra.*;

PixInternalTransactionReport.Log log = PixInternalTransactionReport.Log.get("5656565656565656");

System.out.println(log);
```

### Get a PixUser

You can get a specific fraud statistics of a user with his taxId.

```java
import com.starkinfra.*;

PixUser user = PixUser.get("01234567890");

System.out.println(user);
```

### Create PixChargebacks

Pix chargebacks can be created when fraud is detected on a transaction or a system malfunction
results in an erroneous transaction.

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;


List chargebacks = new ArrayList<>();
HashMap<String, Object> data = new HashMap<>();
data.put("amount", 100);
data.put("referenceId", "E20018183202201201450u34sDGd19lz");
data.put("reason", "fraud");
chargebacks.add(new PixChargeback(data));

chargebacks = PixChargeback.create(infractions);

for (PixChargeback chargeback : chargebacks){
    System.out.println(chargeback);
}
```

### Query PixChargebacks

You can query multiple Pix chargebacks according to filters.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10);
params.put("after", "2022-01-20");
params.put("before", "2022-01-24");
params.put("status", "delivered");
params.put("ids", new String[] {"5155165527080960", "4023146587080960"});

Generator<PixChargeback> chargebacks = PixChargeback.query(params);

for (PixChargeback chargeback : chargebacks){
    System.out.println(chargeback);
}
```

### Get a PixChargeback

After its creation, information on a Pix chargeback may be retrieved by its id.

```java
import com.starkinfra.*;

PixChargeback chargeback = PixChargeback.get("5155165527080960");

System.out.println(chargeback);
```

### Update a PixChargeback

A received Pix Chargeback can be confirmed or declined by patching its status. After a Pix Chargeback
is Patched, its status changes to closed.

```java
import com.starkinfra.PixChargeback;
import com.starkinfra.utils.ReturnId;
import java.util.HashMap;

HashMap<String, Object> patchData = new HashMap<>();
patchData.put("reversalReferenceId", ReturnId.create("20018183"));

PixChargeback chargeback = PixChargeback.update("5155165527080960", "accepted", patchData);

System.out.println(chargeback);
```

### Cancel a PixChargeback

To cancel a Pix chargeback, run:

```java
import com.starkinfra.*;

PixChargeback chargeback = PixChargeback.cancel("5155165527080960");

System.out.println(chargeback);
```

### Query PixChargeback logs

You can query Pix chargeback logs to better understand Pix chargeback life cycles.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10);
params.put("after", "2020-04-01");
params.put("before", "2020-04-30");

Generator<PixChargeback.Log> logs = PixChargeback.Log.query(params);

for (PixChargeback.Log log : logs){
    System.out.println(log);
}
```

### Get a PixChargeback log

You can also get a specific log by its id.

```java
import com.starkinfra.*;

PixChargeback.Log log = PixChargeback.Log.get("6532638269505536");

System.out.println(log);
```

### Query PixDomains

Here you can list all Pix Domains registered at the Brazilian Central Bank. The Pix Domain object displays the domain
name and the QR Code domain certificates of registered Pix participants able to issue dynamic QR Codes.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

Generator<PixDomain> domains = PixDomain.query();

for (PixDomain domain : domains) {
    System.out.println(domain);
}
```

### Create StaticBrcodes

StaticBrcodes store account information via a BR Code or an image (QR code)
that represents a PixKey and a few extra fixed parameters, such as an amount
and a reconciliation ID. They can easily be used to receive Pix transactions.

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

List<StaticBrcode> brcodes = new ArrayList<>();
HashMap<String, Object> data = new HashMap<>();
data.put("name", "Tony Stark");
data.put("keyId", "+5541999999999");
data.put("city", "Rio de Janeiro");
data.put("amount", 1000);
brcodes.add(new StaticBrcode(data));

brcodes = StaticBrcode.create(brcodes);

for (StaticBrcode brcode : brcodes){
    System.out.println(brcode);
}
```

### Query StaticBrcodes

You can query multiple StaticBrcodes according to filters.

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 3);
params.put("after", "2019-04-01");
params.put("before", "2030-04-30");
params.put("uuid", "147642085d6a4142a3c6c248ce69f3e3");

Generator<StaticBrcode> brcodes = StaticBrcode.query(params);

for (StaticBrcode brcode : brcodes) {
    System.out.println(brcode);
}
```

### Get a StaticBrcode

After its creation, information on a StaticBrcode may be retrieved by its UUID.

```java
import com.starkinfra.*;

StaticBrcode brcode = StaticBrcode.get("91a6b9f33291446e9750ef20a2457633");

System.out.println(brcode);
```

### Create DynamicBrcodes

BR Codes store information represented by Pix QR Codes, which are used to send
or receive Pix transactions in a convenient way.
DynamicBrcodes represent charges with information that can change at any time,
since all data needed for the payment is requested dynamically to an URL stored
in the BR Code. Stark Infra will receive the GET request and forward it to your
registered endpoint with a GET request containing the UUID of the BR Code for
identification.

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

List<DynamicBrcode> brcodes = new ArrayList<>();
HashMap<String, Object> data = new HashMap<>();
data.put("name", "Tony Stark");
data.put("city", "Rio de Janeiro");
data.put("externalId", "my-internal-id-12333456");
data.put("type", "instant");
brcodes.add(new DynamicBrcode(data));

brcodes = DynamicBrcode.create(brcodes);

for (DynamicBrcode brcode : brcodes) {
    System.out.println(brcode);
}
```

### Query DynamicBrcodes

You can query multiple DynamicBrcodes according to filters.

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 3);
params.put("uuid", "58397397ed0c4a158ecc37cde6e0fd2a");

Generator<DynamicBrcode> brcodes = DynamicBrcode.query(params);

for (DynamicBrcode brcode : brcodes) {
    System.out.println(brcode);
}
```

### Get a DynamicBrcode

After its creation, information on a DynamicBrcode may be retrieved by its UUID.

```java
import com.starkinfra.*;

DynamicBrcode brcode = DynamicBrcode.get("7cc0974604224a63a67764b921836e67");

System.out.println(brcode);
```

### Verify a DynamicBrcode read

When a DynamicBrcode is read by your user, a GET request will be made to the your regitered URL to
retrieve additional information needed to complete the transaction.
Use this method to verify the authenticity of a GET request received at your registered endpoint.
If the provided digital signature does not check out with the StarkInfra public key, a com.starkcore.error.InvalidSignatureError will be raised.

```java
import com.starkinfra.*;
import java.util.Map;
import java.util.TreeMap;

Request request = Listener.listen(); // this is the method you made to listen to BR Code reads made to your registered endpoint

Map<String, String> headers = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
headers.putAll(request.headers);
String uuid = DynamicBrcode.verify(
    getUuid(request.url); // you should implement this method to extract the uuid from the request's URL
    headers.get("digital-signature")
);
```

### Answer to a Due DynamicBrcode read

When a Due DynamicBrcode is read by your user, a GET request containing
the BR Code UUID will be made to your registered URL to retrieve additional
information needed to complete the transaction.

The GET request must be answered in the following format within 5 seconds
and with an HTTP status code 200.

```java
import com.starkinfra.*;
import java.util.Map;
import java.util.TreeMap;

Request request = Listener.listen(); // this is the method you made to get the events posted to your webhook

Map<String, String> headers = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
headers.putAll(request.headers);
String uuid = DynamicBrcode.verify(
    getUuid(request.url); // you should implement this method to extract the uuid from the request's URL 
    headers.get("digital-signature")
);

Invoice invoice = getMyInvoice(uuid) # you should implement this method to get the information of the BR Code from its uuid

HashMap<String, Object> data = new HashMap<>();
data.put("version", invoice.version);
data.put("created", invoice.created);
data.put("due", invoice.due);
data.put("keyId", invoice.keyId);
data.put("status", invoice.status);
data.put("reconciliationId", invoice.reconciliationId);
data.put("amount", invoice.amount);
data.put("senderName", invoice.senderName);
data.put("senderTaxId", invoice.senderTaxId);
data.put("receiverName", invoice.receiverName);
data.put("receiverTaxId", invoice.receiverTaxId);
data.put("receiverStreetLine", invoice.receiverStreetLine);
data.put("receiverCity", invoice.receiverCity);
data.put("receiverStateCode", invoice.receiverStateCode);
data.put("receiverZipCode", invoice.receiverZipCode);
        
Response Sender.sendResponse(  # you should also implement this method to respond the read request
    String responseDues = DynamicBrcode.responseDue(data);
);
```

### Answer to an Instant DynamicBrcode read

When an Instant DynamicBrcode is read by your user, a GET request
containing the BR Code UUID will be made to your registered URL to retrieve
additional information needed to complete the transaction.

The get request must be answered in the following format
within 5 seconds and with an HTTP status code 200.

```java
import com.starkinfra.*;
import java.util.Map;
import java.util.TreeMap;

Request request = Listener.listen(); // this is the method you made to listen to BR Code reads made to your registered endpoint

Map<String, String> headers = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
headers.putAll(request.headers);
String uuid = DynamicBrcode.verify(
    getUuid(request.url); // you should implement this method to extract the uuid from the request's URL 
    headers.get("digital-signature")
);

Invoice invoice = getMyInvoice(uuid) // you should implement this method to get the information of the BR Code from its uuid

HashMap<String, Object> data = new HashMap<>();
data.put("version", invoice.version);
data.put("created", invoice.created);
data.put("keyId", invoice.keyId);
data.put("status", invoice.status);
data.put("reconciliationId", invoice.reconciliationId);
data.put("amount", invoice.amount);
data.put("cashierType", invoice.cashierType);
data.put("cashierBankCode", invoice.cashierBankCode);
data.put("cashAmount", invoice.cashAmount);        
        
Response Sender.sendResponse(  // you should also implement this method to respond the read request
    String responseInstant = DynamicBrcode.responseInstant(data);
);

```

### Create BrcodePreviews

You can create BrcodePreviews to preview BR Codes before paying them.

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

List<BrcodePreview> previews = new ArrayList<>();
HashMap<String, Object> data = new HashMap<>();
data.put("id", "00020126360014br.gov.bcb.pix0114+5541999999999520400005303986540510.005802BR5910Tony Stark6014Rio de Janeiro62070503***630466B7");
data.put("payerId", "123.456.789-01");
previews.add(new BrcodePreview(data));

List<BrcodePreview> previews = (List<BrcodePreview>) BrcodePreview.create(previews);

System.out.println(previews);
```

### Create PixDisputes

Pix disputes can be created when a fraud is detected creating a chain of transactions in order to reverse the funds to the origin.

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

List<PixDispute> disputes = new ArrayList<>();
HashMap<String, Object> data = new HashMap<>();
data.put("referenceId", "E39908427202512222248Lo3j8SXPF6z");
data.put("method", "scam");
data.put("description", "Client payed for an item and never received it.");
data.put("operatorEmail", "fraud@company.com");
data.put("operatorPhone", "+5511989898989");
disputes.add(new PixDispute(data));

List<PixDispute> disputes = (List<PixDispute>) PixDispute.create(disputes);

System.out.println(disputes);
```

### Query PixDisputes

You can query multiple PixDisputes according to filters.

```java
import com.starkinfra.*;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 3);

Generator<PixDispute> disputes = PixDispute.query(params);

for (PixDispute dispute : disputes) {
    System.out.println(dispute);
}
```

### Get a PixDispute

After its creation, information on a PixDispute may be retrieved by its id.

```java
import com.starkinfra.*;

PixDispute dispute = PixDispute.get("5155165527080960");

System.out.println(dispute);
```

### Cancel a PixDispute

Cancel a specific PixDispute using its id.

```java
import com.starkinfra.*;

PixDispute dispute = PixDispute.cancel("5155165527080960");

System.out.println(dispute);
```

### Query PixDispute logs

You can query Pix dispute logs to better understand Pix dispute's life cycles.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10);
params.put("after", "2020-04-01");
params.put("before", "2020-04-30");

Generator<PixDispute.Log> logs = PixDispute.Log.query(params);

for (PixDispute.Log log : logs){
    System.out.println(log);
}
```

### Get a PixDispute log

You can also get a specific log by its id.

```java
import com.starkinfra.*;

PixDispute.Log log = PixDispute.Log.get("6532638269505536");

System.out.println(log);
```

## STR

The STR resources move money through the Brazilian Central Bank's reserve transfer system. The SDK sends what you give it and the API validates it.
Dates in the filters are strings in the format `"2022-01-01"`, lists in the filters are `List<String>` or `String[]`, the `tags` of a `Map` are a `String[]`, and amounts are in cents.
Amounts in a `Map` may be an `Integer` or a `Long`; any other type, such as a `Double`, fails with a `ClassCastException` instead of being truncated.

### Create StrTedRequests

You can send TEDs to any institution registered at the Central Bank. Outbound requests are created with status "created" and queued for delivery to STR.

**Note**: after an error that is not a refusal, look the batch up with `page` by `externalIds`, following the cursor, and resend only the missing ones with their same `externalId`s; see [Handling errors](#handling-errors).

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

List<StrTedRequest> requests = new ArrayList<>();
HashMap<String, Object> data = new HashMap<>();
data.put("amount", 150000);
data.put("externalId", "my-ted-1");
data.put("senderAccountNumber", "76543-8");
data.put("senderBranchCode", "1234");
data.put("senderAccountType", "checking");
data.put("senderName", "Jamie Lannister");
data.put("senderTaxId", "012.345.678-90");
data.put("receiverBankCode", "341");
data.put("receiverAccountNumber", "12345-6");
data.put("receiverBranchCode", "0001");
data.put("receiverAccountType", "checking");
data.put("receiverName", "Arya Stark");
data.put("receiverTaxId", "123.456.789-09");
data.put("description", "Invoice 1234");
data.put("tags", new String[] {"invoice-1234"});
requests.add(new StrTedRequest(data));

requests = StrTedRequest.create(requests);

for (StrTedRequest request : requests){
    System.out.println(request);
}
```

### Query StrTedRequests

You can query multiple TED requests according to filters. An empty or short iteration does not prove that a TED request does not exist; to look one up after an unknown outcome, use `page`.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10);
params.put("after", "2022-01-01");
params.put("before", "2022-01-31");
params.put("status", new String[] {"success"});
params.put("tags", new String[] {"invoice-1234"});
params.put("endToEndIds", new String[] {"STR20220101000000001"});
params.put("externalIds", new String[] {"my-ted-1"});

Generator<StrTedRequest> requests = StrTedRequest.query(params);

for (StrTedRequest request : requests){
    System.out.println(request);
}
```

The `limit` must be an `Integer`: a `Long` fails with a `ClassCastException` when the iteration starts.

### Get a StrTedRequest

After its creation, information on a TED request may be retrieved by its id.

```java
import com.starkinfra.*;

StrTedRequest request = StrTedRequest.get("5155165527080960");

System.out.println(request);
```

### Query StrTedRequest logs

Every change of a StrTedRequest creates a log with the type of the event, the snapshot of the entity at that moment and the errors reported for it.
Each error has a `code` and a `message`: compare the code, never the message.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10);
params.put("after", "2022-01-01");
params.put("before", "2022-01-31");
params.put("types", new String[] {"success", "failed"});

Generator<StrTedRequest.Log> logs = StrTedRequest.Log.query(params);

for (StrTedRequest.Log log : logs){
    System.out.println(log);
}
```

### Get a StrTedRequest log

You can also get a specific log by its id.

```java
import com.starkinfra.*;

StrTedRequest.Log log = StrTedRequest.Log.get("5718398139318272");

System.out.println(log);
```

### Create StrTedReversals

You can reverse, fully or partially, a TED your institution received. The original operation is identified by its `endToEndId`.

**Note**: after an error that is not a refusal, look the batch up with `page` by `externalIds`, following the cursor, and resend only the missing ones with their same `externalId`s; see [Handling errors](#handling-errors).

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

List<StrTedReversal> reversals = new ArrayList<>();
HashMap<String, Object> data = new HashMap<>();
data.put("amount", 150000);
data.put("externalId", "my-reversal-1");
data.put("endToEndId", "STR20220101000000001");
data.put("reason", "invalidAccount");
data.put("description", "Wrong account");
data.put("tags", new String[] {"reversals"});
reversals.add(new StrTedReversal(data));

reversals = StrTedReversal.create(reversals);

for (StrTedReversal reversal : reversals){
    System.out.println(reversal);
}
```

### Query StrTedReversals

You can query multiple TED reversals according to filters. An empty or short iteration does not prove that a TED reversal does not exist; to look one up after an unknown outcome, use `page`.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10);
params.put("after", "2022-01-01");
params.put("before", "2022-01-31");
params.put("status", new String[] {"success"});
params.put("tags", new String[] {"reversals"});
params.put("endToEndIds", new String[] {"STR20220101000000001"});
params.put("externalIds", new String[] {"my-reversal-1"});

Generator<StrTedReversal> reversals = StrTedReversal.query(params);

for (StrTedReversal reversal : reversals){
    System.out.println(reversal);
}
```

### Get a StrTedReversal

After its creation, information on a TED reversal may be retrieved by its id.

```java
import com.starkinfra.*;

StrTedReversal reversal = StrTedReversal.get("6280549418565632");

System.out.println(reversal);
```

### Query StrTedReversal logs

Every change of a StrTedReversal creates a log with the type of the event, the snapshot of the entity at that moment and the errors reported for it.
Each error has a `code` and a `message`: compare the code, never the message.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10);
params.put("after", "2022-01-01");
params.put("before", "2022-01-31");
params.put("types", new String[] {"success", "failed"});

Generator<StrTedReversal.Log> logs = StrTedReversal.Log.query(params);

for (StrTedReversal.Log log : logs){
    System.out.println(log);
}
```

### Get a StrTedReversal log

You can also get a specific log by its id.

```java
import com.starkinfra.*;

StrTedReversal.Log log = StrTedReversal.Log.get("5718398139318272");

System.out.println(log);
```

### Create StrInternalRequests

You can move funds between your own treasury accounts at the BCB: settlement, electronic and instant. The sender and receiver account types must be different.

**Note**: after an error that is not a refusal, look the batch up with `page` by `externalIds`, following the cursor, and resend only the missing ones with their same `externalId`s; see [Handling errors](#handling-errors).

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

List<StrInternalRequest> requests = new ArrayList<>();
HashMap<String, Object> data = new HashMap<>();
data.put("amount", 150000);
data.put("externalId", "my-internal-1");
data.put("senderAccountType", "settlement");
data.put("receiverAccountType", "instant");
data.put("description", "Fund instant account");
data.put("tags", new String[] {"treasury"});
requests.add(new StrInternalRequest(data));

requests = StrInternalRequest.create(requests);

for (StrInternalRequest request : requests){
    System.out.println(request);
}
```

### Query StrInternalRequests

You can query multiple internal requests according to filters. An empty or short iteration does not prove that an internal request does not exist; to look one up after an unknown outcome, use `page`.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10);
params.put("after", "2022-01-01");
params.put("before", "2022-01-31");
params.put("status", new String[] {"success"});
params.put("tags", new String[] {"treasury"});
params.put("endToEndIds", new String[] {"STR20220101000000001"});
params.put("externalIds", new String[] {"my-internal-1"});

Generator<StrInternalRequest> requests = StrInternalRequest.query(params);

for (StrInternalRequest request : requests){
    System.out.println(request);
}
```

The `limit` must be an `Integer`: a `Long` fails with a `ClassCastException` when the iteration starts.

### Get a StrInternalRequest

After its creation, information on an internal request may be retrieved by its id.

```java
import com.starkinfra.*;

StrInternalRequest request = StrInternalRequest.get("4786893418053632");

System.out.println(request);
```

### Query StrInternalRequest logs

Every change of a StrInternalRequest creates a log with the type of the event, the snapshot of the entity at that moment and the errors reported for it.
Each error has a `code` and a `message`: compare the code, never the message.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10);
params.put("after", "2022-01-01");
params.put("before", "2022-01-31");
params.put("types", new String[] {"success", "failed"});

Generator<StrInternalRequest.Log> logs = StrInternalRequest.Log.query(params);

for (StrInternalRequest.Log log : logs){
    System.out.println(log);
}
```

### Get a StrInternalRequest log

You can also get a specific log by its id.

```java
import com.starkinfra.*;

StrInternalRequest.Log log = StrInternalRequest.Log.get("5718398139318272");

System.out.println(log);
```

### Create StrExternalRequests

You can send funds from your settlement account to a client account held at another institution. The `bankCode` is the institution of the client account.

On an entity read from the API, `bankCode` is the ISPB of your institution and the destination is in `receiverBankCode`: never rebuild a request from a returned entity's `bankCode`.

**Note**: after an error that is not a refusal, look the batch up with `page` by `externalIds`, following the cursor, and resend only the missing ones with their same `externalId`s; see [Handling errors](#handling-errors).

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

List<StrExternalRequest> requests = new ArrayList<>();
HashMap<String, Object> data = new HashMap<>();
data.put("amount", 150000);
data.put("externalId", "my-external-1");
data.put("bankCode", "341");
data.put("accountNumber", "12345-6");
data.put("branchCode", "0001");
data.put("accountType", "checking");
data.put("name", "Stark Bank S.A.");
data.put("taxId", "20.018.183/0001-80");
data.put("description", "Treasury withdrawal");
data.put("tags", new String[] {"treasury"});
requests.add(new StrExternalRequest(data));

requests = StrExternalRequest.create(requests);

for (StrExternalRequest request : requests){
    System.out.println(request);
}
```

### Query StrExternalRequests

You can query multiple external requests according to filters. An empty or short iteration does not prove that an external request does not exist; to look one up after an unknown outcome, use `page`.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10);
params.put("after", "2022-01-01");
params.put("before", "2022-01-31");
params.put("status", new String[] {"success"});
params.put("tags", new String[] {"treasury"});
params.put("endToEndIds", new String[] {"STR20220101000000001"});
params.put("externalIds", new String[] {"my-external-1"});

Generator<StrExternalRequest> requests = StrExternalRequest.query(params);

for (StrExternalRequest request : requests){
    System.out.println(request);
}
```

The `limit` must be an `Integer`: a `Long` fails with a `ClassCastException` when the iteration starts.

### Get a StrExternalRequest

After its creation, information on an external request may be retrieved by its id.

```java
import com.starkinfra.*;

StrExternalRequest request = StrExternalRequest.get("6613931466260480");

System.out.println(request);
```

### Query StrExternalRequest logs

Every change of a StrExternalRequest creates a log with the type of the event, the snapshot of the entity at that moment and the errors reported for it.
Each error has a `code` and a `message`: compare the code, never the message.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10);
params.put("after", "2022-01-01");
params.put("before", "2022-01-31");
params.put("types", new String[] {"success", "failed"});

Generator<StrExternalRequest.Log> logs = StrExternalRequest.Log.query(params);

for (StrExternalRequest.Log log : logs){
    System.out.println(log);
}
```

### Get a StrExternalRequest log

You can also get a specific log by its id.

```java
import com.starkinfra.*;

StrExternalRequest.Log log = StrExternalRequest.Log.get("5718398139318272");

System.out.println(log);
```

### Create StrInstitutionRequests

You can transfer funds from your settlement account directly to another STR participant, for an operational reason. The `bankCode` is the receiving institution.

On an entity read from the API, `bankCode` is the ISPB of your institution and the destination is in `receiverBankCode`: never rebuild a request from a returned entity's `bankCode`.

**Note**: after an error that is not a refusal, look the batch up with `page` by `externalIds`, following the cursor, and resend only the missing ones with their same `externalId`s; see [Handling errors](#handling-errors).

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

List<StrInstitutionRequest> requests = new ArrayList<>();
HashMap<String, Object> data = new HashMap<>();
data.put("amount", 150000);
data.put("externalId", "my-institution-1");
data.put("bankCode", "341");
data.put("reason", "settlementCorrection");
data.put("reconciliationId", "adj-0001");
data.put("description", "Settlement adjustment");
data.put("tags", new String[] {"settlement"});
requests.add(new StrInstitutionRequest(data));

requests = StrInstitutionRequest.create(requests);

for (StrInstitutionRequest request : requests){
    System.out.println(request);
}
```

### Query StrInstitutionRequests

You can query multiple institution requests according to filters. An empty or short iteration does not prove that an institution request does not exist; to look one up after an unknown outcome, use `page`.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10);
params.put("after", "2022-01-01");
params.put("before", "2022-01-31");
params.put("status", new String[] {"success"});
params.put("tags", new String[] {"settlement"});
params.put("endToEndIds", new String[] {"STR20220101000000001"});
params.put("externalIds", new String[] {"my-institution-1"});

Generator<StrInstitutionRequest> requests = StrInstitutionRequest.query(params);

for (StrInstitutionRequest request : requests){
    System.out.println(request);
}
```

The `limit` must be an `Integer`: a `Long` fails with a `ClassCastException` when the iteration starts.

### Get a StrInstitutionRequest

After its creation, information on an institution request may be retrieved by its id.

```java
import com.starkinfra.*;

StrInstitutionRequest request = StrInstitutionRequest.get("5436617009618944");

System.out.println(request);
```

### Query StrInstitutionRequest logs

Every change of a StrInstitutionRequest creates a log with the type of the event, the snapshot of the entity at that moment and the errors reported for it.
Each error has a `code` and a `message`: compare the code, never the message.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10);
params.put("after", "2022-01-01");
params.put("before", "2022-01-31");
params.put("types", new String[] {"success", "failed"});

Generator<StrInstitutionRequest.Log> logs = StrInstitutionRequest.Log.query(params);

for (StrInstitutionRequest.Log log : logs){
    System.out.println(log);
}
```

### Get a StrInstitutionRequest log

You can also get a specific log by its id.

```java
import com.starkinfra.*;

StrInstitutionRequest.Log log = StrInstitutionRequest.Log.get("5718398139318272");

System.out.println(log);
```

### Create StrInstitutionReversals

You can reverse, fully or partially, an institution request your institution received. The original operation is identified by its `endToEndId`.

**Note**: after an error that is not a refusal, look the batch up with `page` by `externalIds`, following the cursor, and resend only the missing ones with their same `externalId`s; see [Handling errors](#handling-errors).

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

List<StrInstitutionReversal> reversals = new ArrayList<>();
HashMap<String, Object> data = new HashMap<>();
data.put("amount", 150000);
data.put("externalId", "my-reversal-1");
data.put("endToEndId", "STR20220101000000001");
data.put("reason", "invalidAccount");
data.put("description", "Wrong account");
data.put("tags", new String[] {"reversals"});
reversals.add(new StrInstitutionReversal(data));

reversals = StrInstitutionReversal.create(reversals);

for (StrInstitutionReversal reversal : reversals){
    System.out.println(reversal);
}
```

### Query StrInstitutionReversals

You can query multiple institution reversals according to filters. An empty or short iteration does not prove that an institution reversal does not exist; to look one up after an unknown outcome, use `page`.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10);
params.put("after", "2022-01-01");
params.put("before", "2022-01-31");
params.put("status", new String[] {"success"});
params.put("tags", new String[] {"reversals"});
params.put("endToEndIds", new String[] {"STR20220101000000001"});
params.put("externalIds", new String[] {"my-reversal-1"});

Generator<StrInstitutionReversal> reversals = StrInstitutionReversal.query(params);

for (StrInstitutionReversal reversal : reversals){
    System.out.println(reversal);
}
```

The `limit` must be an `Integer`: a `Long` fails with a `ClassCastException` when the iteration starts.

### Get a StrInstitutionReversal

After its creation, information on an institution reversal may be retrieved by its id.

```java
import com.starkinfra.*;

StrInstitutionReversal reversal = StrInstitutionReversal.get("6280549418565632");

System.out.println(reversal);
```

### Query StrInstitutionReversal logs

Every change of a StrInstitutionReversal creates a log with the type of the event, the snapshot of the entity at that moment and the errors reported for it.
Each error has a `code` and a `message`: compare the code, never the message.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10);
params.put("after", "2022-01-01");
params.put("before", "2022-01-31");
params.put("types", new String[] {"success", "failed"});

Generator<StrInstitutionReversal.Log> logs = StrInstitutionReversal.Log.query(params);

for (StrInstitutionReversal.Log log : logs){
    System.out.println(log);
}
```

### Get a StrInstitutionReversal log

You can also get a specific log by its id.

```java
import com.starkinfra.*;

StrInstitutionReversal.Log log = StrInstitutionReversal.Log.get("5718398139318272");

System.out.println(log);
```

### Create StrJudicialRequests

You can register a judicial deposit ordered by a court decision. The `reconciliationId` is the judicial identifier of the court order, and the `receiverBankCode` is the institution that receives the deposit.

**Note**: after an error that is not a refusal, look the batch up with `page` by `externalIds`, following the cursor, and resend only the missing ones with their same `externalId`s; see [Handling errors](#handling-errors).

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

List<StrJudicialRequest> requests = new ArrayList<>();
HashMap<String, Object> data = new HashMap<>();
data.put("amount", 150000);
data.put("externalId", "my-judicial-1");
data.put("reconciliationId", "0001234567890");
data.put("senderName", "Jamie Lannister");
data.put("senderTaxId", "012.345.678-90");
data.put("receiverBankCode", "001");
data.put("senderAccountNumber", "76543-8");
data.put("senderBranchCode", "1234");
data.put("senderAccountType", "checking");
data.put("description", "Court order 0001234");
data.put("tags", new String[] {"court-order"});
requests.add(new StrJudicialRequest(data));

requests = StrJudicialRequest.create(requests);

for (StrJudicialRequest request : requests){
    System.out.println(request);
}
```

### Query StrJudicialRequests

You can query multiple judicial requests according to filters. An empty or short iteration does not prove that a judicial request does not exist; to look one up after an unknown outcome, use `page`.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10);
params.put("after", "2022-01-01");
params.put("before", "2022-01-31");
params.put("status", new String[] {"success"});
params.put("tags", new String[] {"court-order"});
params.put("endToEndIds", new String[] {"STR20220101000000001"});
params.put("externalIds", new String[] {"my-judicial-1"});

Generator<StrJudicialRequest> requests = StrJudicialRequest.query(params);

for (StrJudicialRequest request : requests){
    System.out.println(request);
}
```

The `limit` must be an `Integer`: a `Long` fails with a `ClassCastException` when the iteration starts.

### Get a StrJudicialRequest

After its creation, information on a judicial request may be retrieved by its id.

```java
import com.starkinfra.*;

StrJudicialRequest request = StrJudicialRequest.get("4520103478542336");

System.out.println(request);
```

### Query StrJudicialRequest logs

Every change of a StrJudicialRequest creates a log with the type of the event, the snapshot of the entity at that moment and the errors reported for it.
Each error has a `code` and a `message`: compare the code, never the message.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10);
params.put("after", "2022-01-01");
params.put("before", "2022-01-31");
params.put("types", new String[] {"success", "failed"});

Generator<StrJudicialRequest.Log> logs = StrJudicialRequest.Log.query(params);

for (StrJudicialRequest.Log log : logs){
    System.out.println(log);
}
```

### Get a StrJudicialRequest log

You can also get a specific log by its id.

```java
import com.starkinfra.*;

StrJudicialRequest.Log log = StrJudicialRequest.Log.get("5718398139318272");

System.out.println(log);
```

### Create StrBacenPayments

You can pay a charge the BCB issued to your institution. The charge is identified by the `endToEndId` of the corresponding StrBacenPaymentRequest, which you send as the `originalEndToEndId`. The externalId must be unique per participant.

**Note**: after an error that is not a refusal, look the batch up with `page` by `externalIds`, following the cursor, and resend only the missing ones with their same `externalId`s; see [Handling errors](#handling-errors).

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

List<StrBacenPayment> payments = new ArrayList<>();
HashMap<String, Object> data = new HashMap<>();
data.put("amount", 12050);
data.put("originalEndToEndId", "SLB20220101000000007");
data.put("externalId", "my-bacen-payment-1");
data.put("description", "STR fee");
data.put("tags", new String[] {"fees"});
payments.add(new StrBacenPayment(data));

payments = StrBacenPayment.create(payments);

for (StrBacenPayment payment : payments){
    System.out.println(payment);
}
```

### Query StrBacenPayments

You can query multiple Bacen payments according to filters. An empty or short iteration does not prove that a Bacen payment does not exist; to look one up after an unknown outcome, use `page`.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10);
params.put("after", "2022-01-01");
params.put("before", "2022-01-31");
params.put("status", new String[] {"success"});
params.put("tags", new String[] {"fees"});
params.put("endToEndIds", new String[] {"STR20220101000000008"});
params.put("externalIds", new String[] {"my-bacen-payment-1"});

Generator<StrBacenPayment> payments = StrBacenPayment.query(params);

for (StrBacenPayment payment : payments){
    System.out.println(payment);
}
```

The `limit` must be an `Integer`: a `Long` fails with a `ClassCastException` when the iteration starts.

### Get a StrBacenPayment

After its creation, information on a Bacen payment may be retrieved by its id.

```java
import com.starkinfra.*;

StrBacenPayment payment = StrBacenPayment.get("6755684520968192");

System.out.println(payment);
```

### Query StrBacenPayment logs

Every change of a StrBacenPayment creates a log with the type of the event, the snapshot of the entity at that moment and the errors reported for it.
Each error has a `code` and a `message`: compare the code, never the message.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10);
params.put("after", "2022-01-01");
params.put("before", "2022-01-31");
params.put("types", new String[] {"success", "failed"});

Generator<StrBacenPayment.Log> logs = StrBacenPayment.Log.query(params);

for (StrBacenPayment.Log log : logs){
    System.out.println(log);
}
```

### Get a StrBacenPayment log

You can also get a specific log by its id.

```java
import com.starkinfra.*;

StrBacenPayment.Log log = StrBacenPayment.Log.get("5718398139318272");

System.out.println(log);
```

### Query StrBacenPaymentRequests

A StrBacenPaymentRequest is a charge the BCB issues to your institution. It is created by inbound STR messages, so it is read only: pay it with a [StrBacenPayment](#create-strbacenpayments).
You can query multiple charges according to filters. An empty or short iteration does not prove that a charge does not exist; to look one up after an unknown outcome, use `page`.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10);
params.put("after", "2022-01-01");
params.put("before", "2022-01-31");
params.put("status", new String[] {"created"});
params.put("endToEndIds", new String[] {"SLB20220101000000007"});

Generator<StrBacenPaymentRequest> requests = StrBacenPaymentRequest.query(params);

for (StrBacenPaymentRequest request : requests){
    System.out.println(request);
}
```

The `limit` must be an `Integer`: a `Long` fails with a `ClassCastException` when the iteration starts.

### Get a StrBacenPaymentRequest

After its arrival, information on a charge may be retrieved by its id.

```java
import com.starkinfra.*;

StrBacenPaymentRequest request = StrBacenPaymentRequest.get("5981626624917504");

System.out.println(request);
```

### Query StrBacenPaymentRequest logs

Every change of a StrBacenPaymentRequest creates a log with the type of the event, the snapshot of the entity at that moment and the errors reported for it.
Each error has a `code` and a `message`: compare the code, never the message.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10);
params.put("after", "2022-01-01");
params.put("before", "2022-01-31");
params.put("types", new String[] {"created", "canceled"});

Generator<StrBacenPaymentRequest.Log> logs = StrBacenPaymentRequest.Log.query(params);

for (StrBacenPaymentRequest.Log log : logs){
    System.out.println(log);
}
```

### Get a StrBacenPaymentRequest log

You can also get a specific log by its id.

```java
import com.starkinfra.*;

StrBacenPaymentRequest.Log log = StrBacenPaymentRequest.Log.get("5718398139318272");

System.out.println(log);
```

### Query StrBalances

A StrBalance is the current balance of one of your treasury accounts at the BCB, either "settlement" or "electronic". It is read only.
The route is not paginated: a single request returns every account. An empty or short iteration does not prove that there is no balance, because the Core ends a query silently on a network failure or a timeout; in that case, repeat the call.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;

Generator<StrBalance> balances = StrBalance.query();

for (StrBalance balance : balances){
    System.out.println(balance);
}
```

### Query StrNotifications

A StrNotification is an operational event STR publishes to your institution, such as the session opening and closing or a published balance. It is read only.
You can query multiple notifications according to filters. An empty or short iteration does not prove that a notification does not exist; to look one up after an unknown outcome, use `page`.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10);
params.put("after", "2022-01-01");
params.put("before", "2022-01-31");
params.put("referenceDate", "2022-01-01");
params.put("types", new String[] {"strOpen", "strClose"});

Generator<StrNotification> notifications = StrNotification.query(params);

for (StrNotification notification : notifications){
    System.out.println(notification);
}
```

The `limit` must be an `Integer`: a `Long` fails with a `ClassCastException` when the iteration starts.
A number inside `metadata` arrives as a `Double`.

### Get a StrNotification

After its arrival, information on a notification may be retrieved by its id.

```java
import com.starkinfra.*;

StrNotification notification = StrNotification.get("4644337115725824");

System.out.println(notification);
```

### Create a StrStatement

A StrStatement is the statement of one of your treasury accounts at the BCB, "settlement" or "electronic", for a given movement date.
It is created with status "created" and filled asynchronously. Once it reaches "success", download it with `csv` or `chunk`.
The `after` and `before` strings are sent as you write them, on the same movement date and not in the future; the API checks the window.

**Note**: a statement has no `externalId`. After an error that is not a refusal, look the statements up with `page`, following the cursor, before creating another one; see [Handling errors](#handling-errors).

```java
import com.starkinfra.*;
import java.util.HashMap;

HashMap<String, Object> data = new HashMap<>();
data.put("type", "settlement");
data.put("after", "2022-01-01T00:00:00+00:00");
data.put("before", "2022-01-01T23:59:59+00:00");

StrStatement statement = StrStatement.create(new StrStatement(data));

System.out.println(statement);
```

### Query StrStatements

You can query your statements, most recent first. An empty or short iteration does not prove that a statement does not exist; to look one up after an unknown outcome, use `page`.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10);

Generator<StrStatement> statements = StrStatement.query(params);

for (StrStatement statement : statements){
    System.out.println(statement);
}
```

The `limit` must be an `Integer`: a `Long` fails with a `ClassCastException` when the iteration starts.

### Get a StrStatement

After its creation, a statement may be retrieved by its id.

```java
import com.starkinfra.*;

StrStatement statement = StrStatement.get("9902000000000001");

System.out.println(statement);
```

### Get a StrStatement csv file

Once the statement has status "success", you can download every chunk concatenated into a single gzipped CSV file.
The whole file is read into memory. The HTTP client decompresses a response sent with `Content-Encoding: gzip` by itself, so the bytes arrive compressed or not depending on the server; otherwise they arrive as received.
A file that starts with the bytes `0x1f 0x8b` is still gzip-compressed.

```java
import com.starkinfra.*;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

InputStream csv = StrStatement.csv("9902000000000001");

Files.copy(csv, Paths.get("str-statement.csv"), StandardCopyOption.REPLACE_EXISTING);
```

### Get a StrStatement chunk

A single chunk may be downloaded too. Chunks are numbered from 1 up to the statement's `chunkCount`.
Like the csv file, a chunk may arrive gzip-compressed.

```java
import com.starkinfra.*;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

InputStream chunk = StrStatement.chunk("9902000000000001", 1);

Files.copy(chunk, Paths.get("str-statement-chunk-1.csv"), StandardCopyOption.REPLACE_EXISTING);
```

### Create a StrInternalRequestScheduler

A StrInternalRequestScheduler registers at the BCB an automatic movement of funds between your own treasury accounts. Each institution holds a single scheduler.
For each account, "settlement" and "electronic", send either the percentage (a string between "0" and "100") or the amount in cents, never both; at least one of the four values is required. The API checks both rules.

**Note**: a scheduler has no `externalId`. After an error that is not a refusal, look the schedulers up with `page`, following the cursor, before creating another one; see [Handling errors](#handling-errors).

```java
import com.starkinfra.*;
import java.util.HashMap;

HashMap<String, Object> data = new HashMap<>();
data.put("settlementPercentage", "80");
data.put("electronicAmount", 1000000);

StrInternalRequestScheduler scheduler = StrInternalRequestScheduler.create(new StrInternalRequestScheduler(data));

System.out.println(scheduler);
```

### Query StrInternalRequestSchedulers

You can query your schedulers. An empty or short iteration does not prove that a scheduler does not exist; to look one up after an unknown outcome, use `page`.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10);
params.put("status", new String[] {"active"});

Generator<StrInternalRequestScheduler> schedulers = StrInternalRequestScheduler.query(params);

for (StrInternalRequestScheduler scheduler : schedulers){
    System.out.println(scheduler);
}
```

The `limit` must be an `Integer`: a `Long` fails with a `ClassCastException` when the iteration starts.

### Get a StrInternalRequestScheduler

The API refuses the request while the scheduler is "created" or while an update is pending.

```java
import com.starkinfra.*;

StrInternalRequestScheduler scheduler = StrInternalRequestScheduler.get("5629499534213120");

System.out.println(scheduler);
```

### Update a StrInternalRequestScheduler

The update replaces the whole configuration of both accounts: send every value you want to keep, because any value you omit is removed.
The map is sent as you pass it, except that the SDK drops the keys whose value is `null`, so `null` does not clear a field; `""` and `0` are sent as they are.
The change is queued to the BCB and takes effect once the BCB confirms it. The API refuses an update while the scheduler is "created" or a previous update is pending.

**Note**: after an error that is not a refusal, look with `StrInternalRequestScheduler.Log.page`, filtered by the scheduler id, for an "updating" log created after your call before repeating it; see [Handling errors](#handling-errors).

```java
import com.starkinfra.*;
import java.util.HashMap;

HashMap<String, Object> patchData = new HashMap<>();
patchData.put("settlementPercentage", "50");
patchData.put("electronicAmount", 1000000);

StrInternalRequestScheduler scheduler = StrInternalRequestScheduler.update("5629499534213120", patchData);

System.out.println(scheduler);
```

### Query StrInternalRequestScheduler logs

Every change of a StrInternalRequestScheduler creates a log with the type of the event, the snapshot of the entity at that moment and the errors reported for it.
Each error has a `code` and a `message`: compare the code, never the message.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10);
params.put("types", new String[] {"active", "updating"});
params.put("schedulerIds", new String[] {"5629499534213120"});

Generator<StrInternalRequestScheduler.Log> logs = StrInternalRequestScheduler.Log.query(params);

for (StrInternalRequestScheduler.Log log : logs){
    System.out.println(log);
}
```

### Get a StrInternalRequestScheduler log

You can also get a specific log by its id.

```java
import com.starkinfra.*;

StrInternalRequestScheduler.Log log = StrInternalRequestScheduler.Log.get("5718398139318272");

System.out.println(log);
```

### Create BacenUserPermissionHolmes

A BacenUserPermissionHolmes queries the permissions a tax id holds at the BCB. It is created with status "created" and resolved asynchronously; the answer lands in `status`, `result` and `permissions`.
Each item of `permissions` is a `Map<String, Object>` kept as the API sends it, with a "type" and a "result".

**Note**: a query has no `externalId`. Send a tag unique to each call, and after an error that is not a refusal look the queries up with `page` filtered by that tag before calling again; see [Handling errors](#handling-errors).

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

List<BacenUserPermissionHolmes> holmes = new ArrayList<>();
HashMap<String, Object> data = new HashMap<>();
data.put("taxId", "012.345.678-90");
data.put("tags", new String[] {"onboarding-check-0001"});
holmes.add(new BacenUserPermissionHolmes(data));

holmes = BacenUserPermissionHolmes.create(holmes);

for (BacenUserPermissionHolmes item : holmes){
    System.out.println(item);
}
```

### Query BacenUserPermissionHolmes

You can query multiple permission queries according to filters. An empty or short iteration does not prove that a query does not exist; to look one up after an unknown outcome, use `page`.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10);
params.put("status", new String[] {"solved"});
params.put("tags", new String[] {"onboarding-check-0001"});

Generator<BacenUserPermissionHolmes> holmes = BacenUserPermissionHolmes.query(params);

for (BacenUserPermissionHolmes item : holmes){
    System.out.println(item);
}
```

The `limit` must be an `Integer`: a `Long` fails with a `ClassCastException` when the iteration starts.

### Get a BacenUserPermissionHolmes

After its creation, a permission query may be retrieved by its id.

```java
import com.starkinfra.*;

BacenUserPermissionHolmes holmes = BacenUserPermissionHolmes.get("5203062548709376");

System.out.println(holmes);
```

### Query BacenUserPermissionHolmes logs

Every change of a BacenUserPermissionHolmes creates a log with the type of the event, the snapshot of the entity at that moment and the errors reported for it.
Each error has a `code` and a `message`: compare the code, never the message.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10);
params.put("types", new String[] {"solved", "failed"});
params.put("holmesIds", new String[] {"5203062548709376"});

Generator<BacenUserPermissionHolmes.Log> logs = BacenUserPermissionHolmes.Log.query(params);

for (BacenUserPermissionHolmes.Log log : logs){
    System.out.println(log);
}
```

### Get a BacenUserPermissionHolmes log

You can also get a specific log by its id.

```java
import com.starkinfra.*;

BacenUserPermissionHolmes.Log log = BacenUserPermissionHolmes.Log.get("5718398139318272");

System.out.println(log);
```

### Query StrInstitutions

A StrInstitution is a financial institution that takes part in the STR. It is read only and has no id.
The route is not paginated: one call returns the matching institutions up to `limit`, which can be as large as 10000, in a single request. Without `limit`, the default of the API applies, so pass `limit` to receive the whole list.
An empty or short iteration does not prove that the list is empty, because the Core ends a query silently on a network failure or a timeout; in that case, repeat the call.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.Arrays;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10000);
params.put("codes", Arrays.asList("341", "001"));
params.put("search", "itau");

Generator<StrInstitution> institutions = StrInstitution.query(params);

for (StrInstitution institution : institutions){
    System.out.println(institution);
}
```

### Process STR events

The events of these subscriptions arrive typed, each with the Log of its resource: `str-ted-request.in`, `str-ted-request.out`, `str-ted-reversal.in`, `str-ted-reversal.out`, `str-external-request.in`, `str-external-request.out`, `str-institution-request.in`, `str-institution-request.out`, `str-institution-reversal.in`, `str-institution-reversal.out`, `str-internal-request.in`, `str-internal-request.out`, `str-judicial-request.out`, `str-bacen-payment`, `str-bacen-payment-request`, `str-internal-request-scheduler` and `bacen-user-permission-holmes`.
Names are matched by containment, in a fixed order, so a subscription whose name contains one of these names (for example, the name with a suffix) arrives in that name's class; if its log has another shape, the read throws as described below. A subscription whose name contains none of the event names keeps the log as a raw `JsonObject`, in an `Event.UnknownEvent`.
Before these classes existed, the same events arrived as an `Event.UnknownEvent`: code that checks `instanceof Event.UnknownEvent` or casts the log to `JsonObject` for these subscriptions must now read the typed log.

```java
import com.starkinfra.*;

Event event = Event.parse(content, signature);
if (event instanceof Event.StrTedRequestEvent) {
    StrTedRequest.Log log = ((Event.StrTedRequestEvent) event).log;
    System.out.println(log.request);
}
else if (event instanceof Event.StrInternalRequestSchedulerEvent) {
    StrInternalRequestScheduler.Log log = ((Event.StrInternalRequestSchedulerEvent) event).log;
    System.out.println(log.scheduler);
}
else if (event instanceof Event.BacenUserPermissionHolmesEvent) {
    BacenUserPermissionHolmes.Log log = ((Event.BacenUserPermissionHolmesEvent) event).log;
    System.out.println(log.holmes);
}
```

If the log of one of these events cannot be decoded (for example, a text in a numeric field), the method that reads it throws:

- `Event.parse` and `Event.get` throw when they read the event;
- `Event.page` throws, and the page and its cursor are lost;
- `Event.query` yields the events before the faulty one and throws at it; it exposes no cursor, so to recover, switch to `Event.page`;
- `Event.update` and `Event.delete` throw after the request was sent, so the change may already be applied. `Event.get` decodes the same log and throws too, so read the event raw with `Rest.getRaw("/event/" + id, user).content()` and check what was applied (for `update`, the `isDelivered` field) before repeating the call.

To continue after a page that threw, repeat that same request raw, with the same params, including the `cursor` that was passed to `Event.page`. Handle the events of that page from the raw JSON, read the `cursor` from the raw body, and go on with `Event.page` from that cursor:

```java
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.starkinfra.utils.Rest;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 100);
params.put("cursor", cursor); // the cursor of the Event.page call that threw; null on the first page

String content = Rest.getRaw("/event", params, user).content();
JsonObject body = JsonParser.parseString(content).getAsJsonObject();
for (JsonElement event : body.getAsJsonArray("events")) {
    System.out.println(event); // the raw event, with the log as sent by the API
}
JsonElement next = body.get("cursor");
String nextCursor = next == null || next.isJsonNull() ? null : next.getAsString();
// when nextCursor is null there is no next page, so stop;
// otherwise pass it as the "cursor" param of the next Event.page call
```

Narrowing `after` and `before` also skips the faulty event, but they are dates: every event created on the skipped days is skipped with it, and those days must then be read raw as above.

## Lending

If you want to establish a lending operation, you can use Stark Infra to
create a CCB contract. This will enable your business to lend money without
requiring a banking license, as long as you use a Credit Fund
or Securitization company.

The required steps to initiate the operation are:

1. Have funds in your Credit Fund or Securitization account
2. Request the creation of an [Identity Check](#create-individualidentities)
   for the credit receiver (make sure you have their documents and express authorization)
3. (Optional) Create a [Credit Simulation](#create-creditpreviews)
   with the desired installment plan to display information for the credit receiver
4. Create a [Credit Note](#create-creditnotes)
   with the desired installment plan

### Create CreditNotes

For lending operations, you can create a CreditNote to generate a CCB contract.

Note that you must have recently created an identity check for that same Tax ID before
being able to create a credit operation for them.

```java
import com.starkinfra.CreditNote;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

List<HashMap<String, Object>> invoices = new ArrayList<>();
HashMap<String, Object> invoice = new HashMap<String, Object>() {{
    put("amount", 50000);
    put("fine", 10);
    put("interest", 2);
    put("due", "2022-07-05");
    put("taxId", "20.018.183/0001-80");
}};
invoices.add(invoice);

invoice = new HashMap<String, Object>() {{
    put("amount", 51000);
    put("fine", 10);
    put("interest", 2);
    put("due", "2022-08-05");
    put("taxId", "20.018.183/0001-80");
}};
invoices.add(invoice);

HashMap<String, Object> transfer = new HashMap<String, Object>(){{
    put("bankCode", "00000000");
    put("branchCode", "1234");
    put("accountNumber", "129340-1");
    put("taxId", "012.345.678-90");
    put("name", "Jamie Lannister");
}}

List<HashMap<String, Object>> signers = new ArrayList<>();
HashMap<String, Object> signer = new HashMap<String, Object>() {{
    put("name", "Jamie Lannister");
    put("contact", "teste11@gmail.com");
    put("method","link");
}};
signers.add(signer);

List<HashMap<String, Object>> rules = new ArrayList<>();
HashMap<String, Object> rule = new HashMap<String, Object>() {{
    put("key", "invoiceCreationMode");
    put("value", "scheduled");
}};
rules.add(rule);

HashMap<String, Object> templateReplacements = new HashMap<String, Object>() {{
    put("guarantorName", "Jon Snow");
    put("guarantorTaxId", "012.345.678-90");
    put("guarantorAddress", "Av. Paulista, 200 - Bela Vista - Sao Paulo, SP");
}};

List<CreditNote> creditNotes = new ArrayList<>();
HashMap<String, Object> data = new HashMap<>();
data.put("templateId", "5707012469948416");
data.put("name", "Jamie Lannister");
data.put("taxId", "20.018.183/0001-80");
data.put("nominalAmount", 100000);
data.put("scheduled", "2022-05-05");
data.put("invoices", invoices );
data.put("transfer", transfer );
data.put("signers", signers );
data.put("rules", rules );
data.put("templateReplacements", templateReplacements );
data.put("externalId", "my-internal-id-8435356");
data.put("tags", new String[]{"War supply", "Invoice #1234"});
data.put("rebateAmount", 0);
data.put("streetLine1", "Rua ABC");
data.put("streetLine2", "Ap 123");
data.put("district", "Jardim Paulista");
data.put("city", "São Paulo");
data.put("stateCode", "SP");
data.put("zipCode", "01234-567");
creditNotes.add(new CreditNote(data));

creditNote = CreditNote.create(creditNotes);

for(CreditNote creditNote : creditNotes) {
    System.out.println(creditNote);
}
```

**Note**: templateReplacements is optional and its keys depend on your contract template. They are sent exactly as written, so use the camelCase name of each placeholder. Keys with null values are not sent. You can pass a plain HashMap, as above, or a `CreditNote.TemplateReplacements` (`new CreditNote.TemplateReplacements(map)`); both send the same payload, and the `templateReplacements` attribute of a CreditNote object is always a `CreditNote.TemplateReplacements`, which keeps every key returned by the API. Numbers in the response are read as `Double` (ex: `2` comes back as `2.0`), like any other value of a `Map<String, Object>` parsed from JSON.

### Query CreditNotes

You can query multiple credit notes according to filters.

```java
import com.starkinfra.CreditNote;
import com.starkinfra.utils.Generator;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 3);
params.put("status", "success");
params.put("after", "2019-04-01");
params.put("before", "2030-04-30");

Generator<CreditNote> creditNotes = CreditNote.query(params);

for (CreditNote creditNote : creditNotes) {
    System.out.println(creditNote);
}
```

### Get a CreditNote

After its creation, information on a credit note may be retrieved by its id.

```java
import com.starkinfra.CreditNote;

CreditNote creditNote = CreditNote.get("5155165527080960");

System.out.println(creditNote);
```

### Cancel a CreditNote

You can cancel a credit note if it has not been signed yet.

```java
import com.starkinfra.CreditNote;

CreditNote creditNote = CreditNote.cancel("5155165527080960");

System.out.println(creditNote);
```

### Retrieve CCB disbursement pdf file

To retrieve CCB disbursement pdf file, use the `CreditNote.pdf` method with a valid (signed) Credit Note ID.

```java
import com.starkinfra.CreditNote;
import java.io.File;
import java.io.InputStream;
import java.nio.file.StandardCopyOption;

InputStream pdf = CreditNote.pdf("5155165527080960");

java.nio.file.Files.copy(
    pdf,
    new File("credit-note.pdf").toPath(),
    StandardCopyOption.REPLACE_EXISTING
);
```

### Retrieve CCB disbursement payment pdf file

To retrieve CCB disbursement payment pdf file, use the `CreditNote.payment` method with a valid (signed) Credit Note ID.

```java
import com.starkinfra.CreditNote;
import java.io.File;
import java.io.InputStream;
import java.nio.file.StandardCopyOption;

InputStream pdf = CreditNote.payment("5155165527080960");

java.nio.file.Files.copy(
    pdf,
    new File("credit-note-payment.pdf").toPath(),
    StandardCopyOption.REPLACE_EXISTING
);
```

### CCB Token Resend

You can resend the CCB token to the signers in case they missed the original email or link.

```java
import com.starkinfra.CreditNote;
import com.starkinfra.CreditSigner;

CreditNote creditNote = CreditNote.get("5155165527080960");
for (CreditSigner signer : creditNote.signers) {
    CreditSigner.resendToken(signer.id);
}
```

### Query CreditNote logs

You can query credit note logs to better understand credit note life cycles.

```java
import com.starkinfra.CreditNote;
import com.starkinfra.utils.Generator;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 3);
params.put("after", "2019-04-01");
params.put("before", "2030-04-30");

Generator<CreditNote.Log> logs = CreditNote.Log.query(params);

for (CreditNote.Log log : logs) {
    System.out.println(log);
}
```

### Get a CreditNote log

You can also get a specific log by its id.

```java
import com.starkinfra.CreditNote;

CreditNote.Log log = CreditNote.Log.get("5155165527080960");

System.out.println(log);
```

### Create CreditPreviews

You can preview a credit operation before creating them (Currently we only have CreditNote / CCB previews):

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

HashMap<String, Object> sac = new HashMap<>();
sac.put("type", "sac");
sac.put("nominalAmount", 100000);
sac.put("scheduled", getDateString(3));
sac.put("taxId", "20.018.183/0001-80");
sac.put("initialDue", getDateString(4));
sac.put("nominalInterest", 15);
sac.put("count", 1);
sac.put("interval", "year");
sac.put("rebateAmount", 0);

HashMap<String, Object> price = new HashMap<>();
price.put("type", "price");
price.put("nominalAmount", 10000null);
price.put("scheduled", getDateString(3));
price.put("taxId", "20.018.183/0001-80");
price.put("initialDue", getDateString(4));
price.put("nominalInterest", 15);
price.put("count", 15);
price.put("interval", "year");
price.put("rebateAmount", 900);

HashMap<String, Object> american = new HashMap<>();
american.put("type", "american");
american.put("nominalAmount", 100000);
american.put("scheduled", getDateString(3));
american.put("taxId", "20.018.183/0001-80");
american.put("initialDue", getDateString(4));
american.put("nominalInterest", 15);
american.put("count", 5);
american.put("interval", "month");
american.put("rebateAmount", 900);

HashMap<String, Object> bullet = new HashMap<>();
bullet.put("type", "bullet");
bullet.put("nominalAmount", 100000);
bullet.put("scheduled", getDateString(3));
bullet.put("taxId", "20.018.183/0001-80");
bullet.put("initialDue", getDateString(4));
bullet.put("nominalInterest", 15);
bullet.put("rebateAmount", 0);

List<CreditPreview> previews = new ArrayList<>();
previews.add(new CreditPreview(new CreditNotePreview(sac), "credit-note"));
previews.add(new CreditPreview(new CreditNotePreview(price), "credit-note"));
previews.add(new CreditPreview(new CreditNotePreview(american),"credit-note"));
previews.add(new CreditPreview(new CreditNotePreview(bullet), "credit-note"));

List<CreditPreview> previews = CreditPreview.create(previews);

for (CreditPreview preview : previews){
    System.out.println(preview);
}
```

### Create CreditHolmes

Before you request a credit operation, you may want to check previous credit operations
the credit receiver has taken.

For that, open up a CreditHolmes investigation to receive information on all debts and credit
operations registered for that individual or company inside the Central Bank's SCR.

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

List<CreditHolmes> creditHolmes = new ArrayList<>();

HashMap<String, Object> data = new HashMap<>();
data.put("taxId", "012.345.678-90");
data.put("competence", "2022-09-01");
creditHolmes.add(new CreditHolmes(data));

data = new HashMap<>();
data.put("taxId", "012.345.678-90");
data.put("competence", "2022-08-01");
creditHolmes.add(new CreditHolmes(data));

data = new HashMap<>();
data.put("taxId", "012.345.678-90");
data.put("competence", "2022-07-01");
creditHolmes.add(new CreditHolmes(data));

List<CreditHolmes> holmes= CreditHolmes.create(creditHolmes);

for (CreditHolmes sherlock : holmes) {
    System.out.println(sherlock);
}
```

### Query CreditHolmes

You can query multiple credit holmes according to filters.

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

HashMap<String, Object> params = new HashMap<>();
params.put("after", "2019-04-01");
params.put("before", "2030-04-30");
params.put("status", "success");

Generator<CreditHolmes> holmes = CreditHolmes.query(params);

for (CreditHolmes sherlock : holmes) {
    System.out.println(sherlock);
}
```

### Get a CreditHolmes

After its creation, information on a credit holmes may be retrieved by its id.

```java
import com.starkinfra.*;

CreditHolmes holmes = CreditHolmes.get("5657818854064128");

System.out.println(holmes);
```

### Query CreditHolmes logs

You can query credit holmes logs to better understand their life cycles.

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

List<String> types = new ArrayList<>();
types.add("created");

List<String> ids = new ArrayList<>();
ids.add("5433445668880384");

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 50);
params.put("after", "2019-04-01");
params.put("before", "2030-04-30");
params.put("types", types);
params.put("holmesIds", ids);

Generator<CreditHolmes.Log> logs = CreditHolmes.Log.query(params);

for (CreditHolmes.Log log : logs) {
    System.out.println(log);
}
```

### Get a CreditHolmes log

You can also get a specific log by its id.

```java
import com.starkinfra.*;

CreditHolmes.Log log = CreditHolmes.Log.get("5155165527080960");

System.out.println(log);
```

## Identity

Several operations, especially credit ones, require that the identity
of a person or business is validated beforehand.

Identities are validated according to the following sequence:

1. The Identity resource is created for a specific Tax ID
2. Documents are attached to the Identity resource
3. The Identity resource is updated to indicate that all documents have been attached
4. The Identity is sent for validation and returns a webhook notification to reflect
   the success or failure of the operation

### Create IndividualIdentities

You can create an IndividualIdentity to validate a document of a natural person

```java
import com.starkinfra.*;

HashMap<String, Object> identity = new HashMap<>();
identity.put("name", "Walter White");
identity.put("taxId", "012.345.678-90");
identity.put("tags", new String[]{"breaking", "bad"});

List<IndividualIdentity> identities = new ArrayList<>();
identities.add(new IndividualIdentity(identity));

identities = IndividualIdentity.create(identities);

for (IndividualIdentity identity : identities){
    System.out.println(identity);
}
```

**Note**: Instead of using IndividualIdentity objects, you can also pass each element in dictionary format

### Query IndividualIdentities

You can query multiple IndividualIdentities according to filters.

```java
import com.starkinfra.*;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 3);
params.put("status", "success");
params.put("after", "2019-04-01");
params.put("before", "2030-04-30");

Generator<IndividualIdentity> identities = IndividualIdentity.query(params);

for (IndividualIdentity identity : identities) {
    System.out.println(identity);
}
```

### Get an IndividualIdentity

After its creation, information on a IndividualIdentity may be retrieved by its id.

```java
import com.starkinfra.*;

IndividualIdentity identity = IndividualIdentity.get("5155165527080960");

System.out.println(identity);
```

### Update an IndividualIdentity

You can update a specific identity status to send it to validation.

```java
import com.starkinfra.*;

IndividualIdentity identity = IndividualIdentity.update("5155165527080960", "processing")

System.out.println(identity);
```

**Note**: For apply it to processing status, the required document images must have already been submitted

### Cancel an IndividualIdentity

You can cancel a IndividualIdentity before update status to processing.

```java
import com.starkinfra.*;

IndividualIdentity identity = IndividualIdentity.cancel("5155165527080960");

System.out.println(identity);
```

### Query IndividualIdentity logs

You can query IndividualIdentity logs to better understand IndividualIdentity life cycles.

```java
import com.starkinfra.IndividualIdentity;
import com.starkinfra.utils.Generator;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 3);
params.put("after", "2019-04-01");
params.put("before", "2030-04-30");

Generator<IndividualIdentity.Log> logs = IndividualIdentity.Log.query(params);

for (IndividualIdentity.Log log : logs) {
    System.out.println(log);
}
```

### Get an IndividualIdentity log

You can also get a specific log by its id.

```java
import com.starkinfra.*;

IndividualIdentity.Log log = IndividualIdentity.Log.get("5155165527080960");

System.out.println(log);
```

### Create IndividualAccountRequests

You can create IndividualAccountRequests to open a Stark Infra account for an individual. The address is a structured nested object.

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

HashMap<String, Object> address = new HashMap<>();
address.put("street", "Rua do Estilo Barroco");
address.put("number", "648");
address.put("neighborhood", "Santo Amaro");
address.put("city", "Sao Paulo");
address.put("state", "SP");
address.put("zipCode", "05724005");

HashMap<String, Object> data = new HashMap<>();
data.put("name", "Tony Stark");
data.put("taxId", "012.345.678-90");
data.put("address", address);
data.put("income", 1000000L);
data.put("tags", new String[]{"employees", "monthly"});

List<IndividualAccountRequest> requests = new ArrayList<>();
requests.add(new IndividualAccountRequest(data));

requests = IndividualAccountRequest.create(requests);

for (IndividualAccountRequest request : requests) {
    System.out.println(request);
}
```

**Note**: Instead of using IndividualAccountRequest objects, you can also pass each element in dictionary format

### Query IndividualAccountRequests

You can query multiple IndividualAccountRequests according to filters.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 3);
params.put("status", "created");
params.put("after", "2019-04-01");
params.put("before", "2030-04-30");

Generator<IndividualAccountRequest> requests = IndividualAccountRequest.query(params);

for (IndividualAccountRequest request : requests) {
    System.out.println(request);
}
```

### Get an IndividualAccountRequest

After its creation, information on an IndividualAccountRequest may be retrieved by its id.

```java
import com.starkinfra.*;

IndividualAccountRequest request = IndividualAccountRequest.get("5189530608992256");

System.out.println(request);
```

### Update an IndividualAccountRequest

You can update an IndividualAccountRequest by its id. The address is replaced as a whole object.

```java
import com.starkinfra.*;
import java.util.HashMap;

HashMap<String, Object> patchData = new HashMap<>();
patchData.put("status", "processing");

IndividualAccountRequest request = IndividualAccountRequest.update("5189530608992256", patchData);

System.out.println(request);
```

### Query IndividualAccountRequest logs

You can query IndividualAccountRequest logs to better understand IndividualAccountRequest life cycles.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 3);
params.put("after", "2019-04-01");
params.put("before", "2030-04-30");

Generator<IndividualAccountRequest.Log> logs = IndividualAccountRequest.Log.query(params);

for (IndividualAccountRequest.Log log : logs) {
    System.out.println(log);
}
```

### Get an IndividualAccountRequest log

You can also get a specific log by its id.

```java
import com.starkinfra.*;

IndividualAccountRequest.Log log = IndividualAccountRequest.Log.get("5189530608992256");

System.out.println(log);
```

### Create IndividualAccountAttachments

You can attach supporting documents to an IndividualAccountRequest. Pass the raw image bytes and a MIME content type; the SDK encodes them as a data: URL before sending.

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.nio.file.Files;
import java.nio.file.Paths;

byte[] content = Files.readAllBytes(Paths.get("identity-front.png"));

HashMap<String, Object> data = new HashMap<>();
data.put("type", "identity-front");
data.put("content", content);
data.put("contentType", "image/png");
data.put("accountRequestId", "5189530608992256");
data.put("tags", new String[]{"employees"});

List<IndividualAccountAttachment> attachments = new ArrayList<>();
attachments.add(new IndividualAccountAttachment(data));

attachments = IndividualAccountAttachment.create(attachments);

for (IndividualAccountAttachment attachment : attachments) {
    System.out.println(attachment);
}
```

**Note**: Instead of using IndividualAccountAttachment objects, you can also pass each element in dictionary format

### Query IndividualAccountAttachments

You can query multiple IndividualAccountAttachments according to filters.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 3);
params.put("status", "created");
params.put("after", "2019-04-01");
params.put("before", "2030-04-30");

Generator<IndividualAccountAttachment> attachments = IndividualAccountAttachment.query(params);

for (IndividualAccountAttachment attachment : attachments) {
    System.out.println(attachment);
}
```

### Get an IndividualAccountAttachment

After its creation, information on an IndividualAccountAttachment may be retrieved by its id.

```java
import com.starkinfra.*;

IndividualAccountAttachment attachment = IndividualAccountAttachment.get("5656565656565656");

System.out.println(attachment);
```

### Cancel an IndividualAccountAttachment

You can cancel an IndividualAccountAttachment by its id.

```java
import com.starkinfra.*;

IndividualAccountAttachment attachment = IndividualAccountAttachment.cancel("5656565656565656");

System.out.println(attachment);
```

### Query IndividualAccountAttachment logs

You can query IndividualAccountAttachment logs to better understand IndividualAccountAttachment life cycles.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 3);
params.put("after", "2019-04-01");
params.put("before", "2030-04-30");

Generator<IndividualAccountAttachment.Log> logs = IndividualAccountAttachment.Log.query(params);

for (IndividualAccountAttachment.Log log : logs) {
    System.out.println(log);
}
```

### Get an IndividualAccountAttachment log

You can also get a specific log by its id.

```java
import com.starkinfra.*;

IndividualAccountAttachment.Log log = IndividualAccountAttachment.Log.get("5656565656565656");

System.out.println(log);
```

### Create BusinessIdentities

You can create a BusinessIdentity to validate a company through its tax ID (CNPJ).

```java
import com.starkinfra.*;

HashMap<String, Object> identity = new HashMap<>();
identity.put("taxId", "20.018.183/0001-80");
identity.put("tags", new String[]{"onboarding-123"});

List<BusinessIdentity> identities = new ArrayList<>();
identities.add(new BusinessIdentity(identity));

identities = BusinessIdentity.create(identities);

for (BusinessIdentity identity : identities){
    System.out.println(identity);
}
```

**Note**: Instead of using BusinessIdentity objects, you can also pass each element in dictionary format

### Query BusinessIdentities

You can query multiple BusinessIdentities according to filters.

```java
import com.starkinfra.*;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 3);
params.put("status", "success");
params.put("after", "2019-04-01");
params.put("before", "2030-04-30");

Generator<BusinessIdentity> identities = BusinessIdentity.query(params);

for (BusinessIdentity identity : identities) {
    System.out.println(identity);
}
```

### Get a BusinessIdentity

After its creation, information on a BusinessIdentity may be retrieved by its id.

```java
import com.starkinfra.*;

BusinessIdentity identity = BusinessIdentity.get("5155165527080960");

System.out.println(identity);
```

### Update a BusinessIdentity

You can update a specific BusinessIdentity status to "processing" to send it to validation, and/or update its tags.

```java
import com.starkinfra.*;

HashMap<String, Object> patchData = new HashMap<>();
patchData.put("status", "processing");

BusinessIdentity identity = BusinessIdentity.update("5155165527080960", patchData);

System.out.println(identity);
```

**Note**: Before sending your BusinessIdentity to validation by patching its status, you must send all the required documents using the create method of the BusinessAttachment resource. Note that you must reference the BusinessIdentity in the create method of the BusinessAttachment resource by its id.

### Cancel a BusinessIdentity

You can cancel a BusinessIdentity before updating its status to processing.

```java
import com.starkinfra.*;

BusinessIdentity identity = BusinessIdentity.cancel("5155165527080960");

System.out.println(identity);
```

### Query BusinessIdentity logs

You can query BusinessIdentity logs to better understand BusinessIdentity life cycles.

```java
import com.starkinfra.BusinessIdentity;
import com.starkinfra.utils.Generator;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 3);
params.put("after", "2019-04-01");
params.put("before", "2030-04-30");

Generator<BusinessIdentity.Log> logs = BusinessIdentity.Log.query(params);

for (BusinessIdentity.Log log : logs) {
    System.out.println(log);
}
```

### Get a BusinessIdentity log

You can also get a specific log by its id.

```java
import com.starkinfra.*;

BusinessIdentity.Log log = BusinessIdentity.Log.get("5155165527080960");

System.out.println(log);
```

### Create BusinessAttachments

You can create a BusinessAttachment to attach documents to a specific BusinessIdentity.
You must reference the desired BusinessIdentity by its id. A BusinessIdentity accepts at most 2 attachments.

```java
import com.starkinfra.*;
import java.nio.file.Files;
import java.io.File;

File documentFile = new File(path);
byte[] documentBytes = Files.readAllBytes(documentFile.toPath());

HashMap<String, Object> attachment = new HashMap<>();
attachment.put("name", "contrato-social.pdf");
attachment.put("content", documentBytes);
attachment.put("contentType", "application/pdf");
attachment.put("businessIdentityId", "5155165527080960");
attachment.put("tags", new String[]{"doc-principal"});

List<BusinessAttachment> attachments = new ArrayList<>();
attachments.add(new BusinessAttachment(attachment));

attachments = BusinessAttachment.create(attachments);

for (BusinessAttachment attachment : attachments){
    System.out.println(attachment);
}
```

**Note**: Instead of using BusinessAttachment objects, you can also pass each element in dictionary format

### Query BusinessAttachments

You can query multiple BusinessAttachments according to filters.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 3);
params.put("status", "approved");
params.put("after", "2019-04-01");
params.put("before", "2030-04-30");

Generator<BusinessAttachment> attachments = BusinessAttachment.query(params);

for (BusinessAttachment attachment : attachments) {
    System.out.println(attachment);
}
```

### Get a BusinessAttachment

After its creation, information on a BusinessAttachment may be retrieved by its id.
Pass `expand` with `["content"]` to also retrieve the document content.

```java
import com.starkinfra.*;

HashMap<String, Object> params = new HashMap<>();
params.put("expand", new String[]{"content"});

BusinessAttachment attachment = BusinessAttachment.get("5155165527080960", params);

System.out.println(attachment);
```

### Cancel a BusinessAttachment

You can cancel a BusinessAttachment that has not been sent to processing yet.

```java
import com.starkinfra.*;

BusinessAttachment attachment = BusinessAttachment.cancel("5155165527080960");

System.out.println(attachment);
```

### Query BusinessAttachment logs

You can query BusinessAttachment logs to better understand BusinessAttachment life cycles.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 3);
params.put("after", "2019-04-01");
params.put("before", "2030-04-30");

Generator<BusinessAttachment.Log> logs = BusinessAttachment.Log.query(params);

for (BusinessAttachment.Log log : logs) {
    System.out.println(log);
}
```

### Get a BusinessAttachment log

You can also get a specific log by its id.

```java
import com.starkinfra.*;

BusinessAttachment.Log log = BusinessAttachment.Log.get("5155165527080960");

System.out.println(log);
```

### Create BusinessAccountRequests

You can create a BusinessAccountRequest to open a Stark Infra account for a company. Each of the company's owners completes an identity verification through a webview, delivered as the owner's `validatorLink`. The approval flow runs asynchronously.

```java
import com.starkinfra.*;

BusinessAccountRequest.Address address = new BusinessAccountRequest.Address(
    "Av. Faria Lima", "2000", "Itaim Bibi", "Sao Paulo", "SP", "04538-132", "Sala 42"
);

List<BusinessAccountRequest.Owner> owners = new ArrayList<>();
owners.add(new BusinessAccountRequest.Owner(
    "012.345.678-90", "Jamie Lannister", "partner", null, null, null
));
owners.add(new BusinessAccountRequest.Owner(
    "812.531.960-36", "Cersei Lannister", "representative", null, null, null
));

List<BusinessAccountRequest> requests = new ArrayList<>();
requests.add(new BusinessAccountRequest(
    address, 100000000L, "Stark Bank S.A.", "20.018.183/0001-80", owners,
    new String[]{"employees", "monthly"}, null, null, null, null, null, null
));

requests = BusinessAccountRequest.create(requests);

for (BusinessAccountRequest request : requests){
    System.out.println(request);
}
```

**Note**: Instead of using BusinessAccountRequest, Address and Owner objects, you can also pass each element in dictionary format

### Query BusinessAccountRequests

You can query multiple business account requests according to filters.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10);
params.put("after", "2020-04-01");
params.put("before", "2020-04-30");
params.put("status", "approved");
params.put("tags", new String[]{"employees", "monthly"});

Generator<BusinessAccountRequest> requests = BusinessAccountRequest.query(params);

for (BusinessAccountRequest request : requests) {
    System.out.println(request);
}
```

### Get a BusinessAccountRequest

After its creation, information on a business account request may be retrieved by its id. Use it to read the per-owner verification status.

```java
import com.starkinfra.*;

BusinessAccountRequest request = BusinessAccountRequest.get("5155165527080960");

for (BusinessAccountRequest.Owner owner : request.owners) {
    System.out.println(owner.name + " " + owner.status);
}
```

Each owner also carries a `validatorLink`, the webview where that owner completes biometrics and document capture. Treat it as a credential: deliver it to its owner through a secure channel, and never log it or write it to disk.

### Query BusinessAccountRequest logs

You can query business account request logs to better understand business account request life cycles.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10);
params.put("after", "2020-04-01");
params.put("before", "2020-04-30");

Generator<BusinessAccountRequest.Log> logs = BusinessAccountRequest.Log.query(params);

for (BusinessAccountRequest.Log log : logs) {
    System.out.println(log);
}
```

### Get a BusinessAccountRequest log

You can also get a specific log by its id.

```java
import com.starkinfra.*;

BusinessAccountRequest.Log log = BusinessAccountRequest.Log.get("5155165527080960");

System.out.println(log);
```

## Ledger

Ledgers are used to track the balance of a given amount by inserting LedgerTransactions to them.
They can represent a bank account, a digital wallet, an inventory product, etc.

### Create Ledgers

You can create Ledgers to track balances by passing a list of Ledger objects.

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

HashMap<String, Object> data = new HashMap<>();
data.put("externalId", "my-internal-id-123456");
data.put("tags", new String[]{"account/123", "savings"});

HashMap<String, Object> metadata = new HashMap<>();
metadata.put("accountId", "123");
metadata.put("accountType", "savings");
data.put("metadata", metadata);

List<Ledger.Rule> rules = new ArrayList<>();
rules.add(new Ledger.Rule("minimumBalance", 0));
data.put("rules", rules);

List<Ledger> ledgers = new ArrayList<>();
ledgers.add(new Ledger(data));

ledgers = Ledger.create(ledgers);

for (Ledger ledger : ledgers){
    System.out.println(ledger);
}
```

**Note**: Instead of using Ledger objects, you can also pass each element in dictionary format

### Query Ledgers

You can query multiple Ledgers according to filters.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10);
params.put("after", "2019-04-01");
params.put("before", "2030-04-30");
params.put("tags", new String[]{"account/123", "savings"});

Generator<Ledger> ledgers = Ledger.query(params);

for (Ledger ledger : ledgers) {
    System.out.println(ledger);
}
```

### Get a Ledger

After its creation, information on a Ledger may be retrieved by its id.

```java
import com.starkinfra.*;

Ledger ledger = Ledger.get("5656565656565656");

System.out.println(ledger);
```

### Update a Ledger

You can update a specific Ledger by passing its id.

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

List<Ledger.Rule> rules = new ArrayList<>();
rules.add(new Ledger.Rule("minimumBalance", 0));

HashMap<String, Object> patchData = new HashMap<>();
patchData.put("rules", rules);

Ledger ledger = Ledger.update("5656565656565656", patchData);

System.out.println(ledger);
```

### Query Ledger logs

You can query Ledger logs to better understand Ledger life cycles.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;

HashMap<String, Object> params = new HashMap<>();
params.put("limit", 10);
params.put("after", "2019-04-01");
params.put("before", "2030-04-30");

Generator<Ledger.Log> logs = Ledger.Log.query(params);

for (Ledger.Log log : logs) {
    System.out.println(log);
}
```

### Get a Ledger log

You can also get a specific log by its id.

```java
import com.starkinfra.*;

Ledger.Log log = Ledger.Log.get("5656565656565656");

System.out.println(log);
```

### Create LedgerTransactions

You can insert LedgerTransactions into a Ledger to track its balance.

```java
import com.starkinfra.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

HashMap<String, Object> data = new HashMap<>();
data.put("amount", 11234);
data.put("ledgerId", "5656565656565656");
data.put("externalId", "my-internal-id-123456");
data.put("source", "bank-transfer/123");
data.put("tags", new String[]{"transfer/123", "savings"});

HashMap<String, Object> metadata = new HashMap<>();
metadata.put("orderId", "123");
metadata.put("orderType", "purchase");
data.put("metadata", metadata);

List<LedgerTransaction> transactions = new ArrayList<>();
transactions.add(new LedgerTransaction(data));

transactions = LedgerTransaction.create(transactions);

for (LedgerTransaction transaction : transactions){
    System.out.println(transaction);
}
```

**Note**: Instead of using LedgerTransaction objects, you can also pass each element in dictionary format

### Query LedgerTransactions

You can query multiple LedgerTransactions according to filters.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;

HashMap<String, Object> params = new HashMap<>();
params.put("ledgerId", "5656565656565656");
params.put("limit", 10);
params.put("flow", "in");
params.put("after", "2019-04-01");
params.put("before", "2030-04-30");

Generator<LedgerTransaction> transactions = LedgerTransaction.query(params);

for (LedgerTransaction transaction : transactions) {
    System.out.println(transaction);
}
```

### Get a LedgerTransaction

After its creation, information on a LedgerTransaction may be retrieved by its id.

```java
import com.starkinfra.*;

LedgerTransaction transaction = LedgerTransaction.get("5656565656565656");

System.out.println(transaction);
```

## Webhook

### Create a webhook subscription

To create a webhook subscription and be notified whenever an event occurs, run:

```java
import com.starkinfra.*;
import java.util.HashMap;

HashMap<String, Object> data = new HashMap<>();
data.put("url", "https://webhook.site/dd784f26-1d6a-4ca6-81cb-fda0267761ec");
data.put("subscriptions", new String[]{
    "contract", "credit-note", "signer", "business-identity",
    "issuing-card", "issuing-invoice", "issuing-purchase",
    "pix-request.in", "pix-request.out", "pix-reversal.in", "pix-reversal.out", "pix-claim", "pix-key", "pix-chargeback", "pix-infraction"
});

Webhook webhook = Webhook.create(data);

System.out.println(webhook);
```

## Query webhooks

To search for registered webhooks, run:

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;

Generator<Webhook> webhooks = Webhook.query();

for (Webhook webhook : webhooks){
    System.out.println(webhook);
}
```

## Get a webhook

You can get a specific webhook by its id.

```java
import com.starkinfra.*;

Webhook webhook = Webhook.get("5730174175805440");

System.out.println(webhook);
```

## Delete a webhook

You can also delete a specific webhook by its id.

```java
import com.starkinfra.*;

Webhook webhook = Webhook.delete("6699417864241152");

System.out.println(webhook);
```

### Process webhook events

It's easy to process events delivered to your Webhook endpoint.
Remember to pass the signature header so the SDK can make sure it was StarkInfra that sent you the event.

In the HTTP/2 protocol, header names always arrive in lowercase
(RFC 9113 §8.2.1). Therefore, the signature header appears as
`digital-signature` instead of `Digital-Signature`. When looking it up, do not
distinguish between uppercase and lowercase letters, as in the example below;
otherwise, your endpoint may reject valid events for considering the signature
missing.

```java
import com.starkinfra.*;
import java.util.Map;
import java.util.TreeMap;

Request request = Listener.listen(); // this is the method you made to get the events posted to your webhook

String content = request.content.toString();
Map<String, String> headers = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
headers.putAll(request.headers);
String signature = headers.get("digital-signature");

Event event = Event.parse(content, signature);
if (event.subscription.contains("pix-request")) {
    PixRequest.Log log = ((Event.PixRequestEvent) event).log;
    System.out.println(log.request);
}
else if (event.subscription.contains("pix-reversal")) {
    PixReversal.Log log = ((Event.PixReversalEvent) event).log;
    System.out.println(log.reversal);
}
else if (event.subscription.contains("issuing-card")) {
    IssuingCard.Log log = ((Event.IssuingCardEvent) event).log;
    System.out.println(log.card);
}
else if (event.subscription.contains("issuing-invoice")) {
    IssuingInvoice.Log log = ((Event.IssuingInvoiceEvent) event).log;
    System.out.println(log.invoice);
}
else if (event.subscription.contains("issuing-purchase")) {
    IssuingPurchase.Log log = ((Event.IssuingPurchaseEvent) event).log;
    System.out.println(log.purchase);
}
else if (event.subscription.contains("credit-note")) {
    CreditNote.Log log = ((Event.CreditNoteEvent) event).log;
    System.out.println(log.note);
}
else if (event.subscription.contains("business-identity")) {
    BusinessIdentity.Log log = ((Event.BusinessIdentityEvent) event).log;
    System.out.println(log.identity);
}
```

### Query webhook events

To search for webhooks events, run:

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("isDelivered", false);
params.put("after", "2020-04-01");
params.put("before", "2020-04-30");

Generator<Event> events = Event.query(params);

for (Event event : events){
    System.out.println(event);
}
```

### Get a webhook event

You can get a specific webhook event by its id.

```java
import com.starkinfra.*;

Event event = Event.get("5730174175805440");

System.out.println(event);
```

### Delete a webhook event

You can also delete a specific webhook event by its id.

```java
import com.starkinfra.*;

Event event = Event.delete("6312789471657984");

System.out.println(event);
```

### Set webhook events as delivered

This can be used in case you've lost events.
With this function, you can manually set events retrieved from the API as
"delivered" to help future event queries with `isDelivered=false`.

```java
import com.starkinfra.*;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("isDelivered", true);

Event event = Event.update("5824181711142912", params);

System.out.println(event);
```

### Query failed webhook event delivery attempts information

You can also get information on failed webhook event delivery attempts.

```java
import com.starkinfra.*;
import java.util.HashMap;

HashMap<String, Object> params = new HashMap<>();
params.put("after", "2020-03-20");

Generator<Event.Attempt> attempts = Event.Attempt.query(params);

for (Event.Attempt attempt: attempts) {
    System.out.println(attempt);
}
```

### Get a failed webhook event delivery attempt information

To retrieve information on a single attempt, use the following function:

```java
import com.starkinfra.*;

Event.Attempt attempt = Event.Attempt.get("1616161616161616");

System.out.println(attempt);
```

### Query Stark Infra public keys

You can query the public keys Stark Infra uses to sign its responses, such as webhook messages. The most recent key is the one currently in use.

```java
import com.starkinfra.*;
import com.starkinfra.utils.Generator;

Generator<PublicKey> publicKeys = PublicKey.query();

for (PublicKey publicKey : publicKeys) {
    System.out.println(publicKey);
}
```

# Request

This resource allows you to send HTTP requests to StarkInfra routes.

## GET

You can perform a GET request to any StarkInfra route.

It's possible to get a single resource using its id in the path.

```java
import com.starkinfra.*;

String path = "/pix-request" + "/" + "5699165527090460";

String request = Request.get(path).content();

System.out.println(request);
```

You can also get the specific resource log,

```java
import com.starkinfra.*;

String path = "/pix-request" + "/log/" + "5699165527090460";

String request = Request.get(path).content();

System.out.println(request);
```

This same method will be used to list all created items for the requested resource.

```java
import com.starkinfra.*;

String path = "/pix-request";
Map<String, Object> query = new HashMap<>();
query.put("limit", 10);
String request = Request.get(path, query).content();

System.out.println(request);
```

To list logs, you will use the same logic as for getting a single log.

```java
import com.starkinfra.*;

String path = "/pix-request/log";
Map<String, Object> query = new HashMap<>();
query.put("limit", 10);
String request = Request.get(path, query).content();

System.out.println(request);
```

## POST

You can perform a POST request to any StarkInfra route.

This will create an object for each item sent in your request

**Note**: It's not possible to create multiple resources simultaneously. You need to send separate requests if you want to create multiple resources, such as invoices and boletos.

```java
import com.starkinfra.*;

String path = "/issuing-holder";
Map<String, Object> holder = new HashMap<>();
holder.put("name", "Jaime Lannister" + UUID.randomUUID().toString());
holder.put("externalId", UUID.randomUUID().toString());
holder.put("taxId", "20.018.183/0001-80");

List<Object> holderList = new ArrayList<Object>();
holderList.add(holder);

Map<String, Object> data = new HashMap<>();
data.put("holders", holderList);

String request = Request.post(path, data).content();

System.out.println(request);
```

## PATCH

You can perform a PATCH request to any StarkInfra route.

It's possible to update a single item of a StarkInfra resource.
```java
import com.starkinfra.*;

String path = "issuing-holder" + "/" + "5155165527080960";

HashMap<String, Object> data = new HashMap<>();;
data.put("status", "blocked");

request = Request.patch(path, data).content();

System.out.println(request);
```

## DELETE

You can perform a DELETE request to any StarkInfra route.

It's possible to delete a single item of a StarkInfra resource.
```java
import com.starkinfra.*;

String path = "/issuing-holder" + "/" + "5155165527080960";

request = Request.delete(path).content();

System.out.println(request);
```

# Handling errors

The SDK may raise one of four types of errors: __InputErrors__, __InternalServerError__, __UnknownError__, __InvalidSignatureError__

__InputErrors__ will be raised whenever the API detects an error in your request (status code 400).
If you catch such an error, you can get its elements to verify each of the
individual errors that were detected in your request by the API.
For example:

```java
import com.starkinfra.*;
import com.starkcore.error.InputErrors;
import com.starkcore.error.ErrorElement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

List<PixReversal> reversals = new ArrayList<>();
HashMap<String, Object> data = new HashMap<>();
data.put("amount", 1000);
data.put("externalId", "my-external-id:17238435823958934");
data.put("endToEndId", "E00000000202201060100rzsJzG9PzMg");
data.put("reason", "fraud");
reversals.add(new PixReversal(data));

try {
    PixReversal.create(reversals);
} catch (InputErrors e) {
    for (ErrorElement error : e.errors){
        System.out.println(error.code);
        System.out.println(error.message);
    }
}
```

__InternalServerError__ will be raised if the API runs into an internal error.
If you ever stumble upon this one, rest assured that the development team
is already rushing in to fix the mistake and get you back up to speed.

__UnknownError__ will be raised if a request encounters an error that is
neither __InputErrors__ nor an __InternalServerError__, such as connectivity problems.

__Refusal or unknown outcome in STR__: a refusal is an `InputErrors` with at least one code in `errors`. Every other failure leaves the
outcome of a `create` unknown, because the entities may have been created: an `InputErrors` without codes (a 400 whose body is not the API's list of errors),
an `InternalServerError` (500), an `UnknownError` (502, 503 and any other status outside 2xx), an `IOException` on a dropped connection
(a `SocketTimeoutException` on a timeout) and an exception thrown while reading the response. The last one includes a 2xx other than 200, which surfaces
as a `NullPointerException`, or as an `AssertionError` when assertions are enabled, and a `catch (Exception)` does not catch the second case.
After an unknown outcome, look the batch up with `page`, following the cursor, filtering by `externalIds`, and resend only the missing ones with their same `externalId`s, never new ones. If the lookup fails or you cannot confirm which entities were created, do not resend any requests until you can verify the outcome. `repeatedExternalId` means the entity already exists, even on the first call, because the HTTP client can resend a request. Do not use `query` for this lookup: it ends the iteration silently on a network failure or a timeout, so an empty or short iteration does not prove that an entity does not exist.
`StrStatement`, `StrInternalRequestScheduler` and `BacenUserPermissionHolmes` have no `externalId`: their sections say what to look up.

__InvalidSignatureError__ will be raised specifically by starkinfra.Event.parse()
when the provided content and signature do not check out with the Stark Infra public
key.

# Help and Feedback

If you have any questions about our SDK, just email us.
We will respond you quickly, pinky promise. We are here to help you integrate with us ASAP.
We also love feedback, so don't be shy about sharing your thoughts with us.

Email: help@starkbank.com
