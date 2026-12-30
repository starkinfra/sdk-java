# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/)
and this project adheres to the following versioning pattern:

Given a version number MAJOR.MINOR.PATCH, increment:

- MAJOR version when the **API** version is incremented. This may include backwards incompatible changes;
- MINOR version when **breaking changes** are introduced OR **new functionalities** are added in a backwards compatible manner;
- PATCH version when backwards compatible bug **fixes** are implemented.


## [Unreleased]
### Added
- StrTedRequest and StrTedReversal resources, each with its logs
- StrInternalRequest, StrExternalRequest, StrInstitutionRequest, StrInstitutionReversal and StrJudicialRequest resources, each with its logs
- StrBacenPayment and StrBacenPaymentRequest resources, each with its logs
- StrBalance and StrNotification resources
- StrStatement resource with csv and chunk downloads
- StrInternalRequestScheduler and BacenUserPermissionHolmes resources, each with its logs
- StrInstitution resource
- Event classes for the logs of the STR subscriptions and of bacen-user-permission-holmes: StrTedRequestEvent, StrTedReversalEvent, StrExternalRequestEvent, StrInstitutionRequestEvent, StrInstitutionReversalEvent, StrInternalRequestEvent, StrJudicialRequestEvent, StrBacenPaymentEvent, StrBacenPaymentRequestEvent, StrInternalRequestSchedulerEvent and BacenUserPermissionHolmesEvent
### Changed
- the events of the STR subscriptions and of bacen-user-permission-holmes, which arrived as UnknownEvent with the raw log, now arrive in their own classes with the log typed; code that checks for UnknownEvent or reads the log as a JsonObject for them must change
- a log of these subscriptions that does not decode now makes Event.parse, get, page, query, update and delete throw (before, the raw JsonObject always decoded); see the README section "Process STR events"

## [0.27.0] - 2026-12-18
### Changed
- starkcore to v0.9.0 and starkbank-ecdsa to v3.0.0 (P-256 and P-384 support, hedged RFC 6979 nonces and low-S signatures; secp256k1 keys keep working as before)

## [0.26.0] - 2026-12-15
### Added
- PublicKey resource with query and page methods
### Changed
- starkcore to v0.8.0, which verifies signatures against every Stark public key the API lists (up to 10), not only the newest

## [0.25.1] - 2026-12-07
### Changed
- updated starkcore to v0.7.1, which fetches the Stark public key again when a signature verification fails

## [0.25.0] - 2026-12-02
### Added
- templateReplacements parameter to CreditNote, typed as CreditNote.TemplateReplacements (a HashMap of free keys; a plain HashMap is still accepted and sent identically)
- IssuingCard.updateMulti method, to update several cards in one request (PATCH /v2/issuing-card)
- holderName, holderTaxId and holderExternalId to the IssuingCard.update patch data, to assign a holder to a pending card
### Changed
- holderName, holderTaxId and holderExternalId are documented as optional in IssuingCard, so a physical card can be created without a holder

## [0.24.0] - 2026-11-12
### Added
- disputeId attribute to PixRequest resource
- PixKeyHolmes.Log sub-resource
- PixKeyHolmes get method

## [0.23.0] - 2026-10-23
### Added
- PixSubscriptionBacenId utility to generate Pix subscription bacenIds
- parse method to PixPullSubscription
- payment and pdf methods to CreditNote, resendToken method to CreditSigner
- BusinessAccountRequest resource
- installmentCount, merchantCategoryNumber and confirmed attributes to IssuingPurchase resource
- IssuingBillingInvoice resource
- IssuingBillingTransaction resource
- limit and maxLimit attributes to IssuingBalance resource
- isPinDefined attribute to IssuingCard resource
- customerType attribute to IssuingProduct resource
- embosserName attribute to IssuingStock resource
- schedule and purposes attributes to IssuingRule resource
- group attribute to MerchantCategory resource
- walletDeviceScore and walletAccountScore attributes to IssuingToken resource
- data, description and jws attributes to BrcodePreview resource
- bacenId attribute to PixClaim resource
- chunkCount attribute to PixStatement resource
- type attribute to StaticBrcode resource
- IndividualAccountRequest resource
- IndividualAccountAttachment resource
### Fixed
- docstrings for Pix, Issuing and Credit resources to match the business rules stated in the API reference
- BacenId, EndToEndId, ReturnId and PixSubscriptionBacenId date part generated in UTC instead of the machine timezone

### Changed
- default timeout from 5 seconds to 15 seconds
- IssuingPurchase.Page.issuingPurchases attribute renamed to purchases

### Removed
- url attribute from IssuingToken resource
- IndividualDocument resource and its Log: no API route serves them

## [0.22.0] - 2026-06-23
### Added
- BusinessIdentity resource
- BusinessAttachment resource
- rules and debtorWorkspaceId parameters to CreditNote resource
- reason attribute to PixRequest resource
- Ledger resource
- LedgerLog resource
- LedgerTransaction resource
- IssuingStockRule resource
- PixFraud Log resource
- PixKeyHolmes resource
- PixInternalTransactionReport resource

## [0.21.0] - 2026-05-28
### Added
- PixPullRequest resource
- PixPullSubscription resource
- Deprecated create pix infraction
- expired attribute to BrcodePreview resource
### Changed
- updated starkbank-ecdsa to v2.0.0
- updated starkcore to v0.5.0

## [0.20.1] - 2026-02-05
### Fixed
- ErrorElement parse

## [0.20.0] - 2026-01-07
### Added
- new fields to PixChargeback and PixInfraction resources
- PixDispute resource and methods

## [0.19.1] - 2025-09-29
### Changed
- core version

## [0.19.0] - 2025-07-24
### Added
- option to change timeout settings

## [0.18.0] - 2025-07-15
### Added
- priority parameter to PixRequest resource

## [0.17.0] - 2025-06-27
### Added
- subcription attribute to BrcodePreview resource

## [0.16.0] - 2025-06-02
### Added
- deliveryMethod to Webhook resource

## [0.15.0] - 2025-05-21
### Added
- query params to PixKey.cancel
### Changed
- Starkcore dependency version

## [0.14.1] - 2025-05-08
### Fixed
- CreditNote resource

## [0.14.0] - 2025-03-19
### Added
- operatorEmail and operatorPhone to PixInfraction resource

## [0.13.3] - 2024-12-27
### Fixed
- Event log attribute
- The fix involves the return type of PixRequest.parse, as it should return a PixRequest instead of an Event.

## [0.13.2] - 2024-10-24
### Changed
- SDK version

## [0.13.1] - 2024-09-09
### Fixed
- event parse method

## [0.13.0] - 2024-07-18
### Changed
- use core as dependecy
### Fixed
- Request docString

## [0.12.0] - 2024-07-17
### Added
- Request methods
- PixReversal description

## [0.11.3] - 2024-06-19
### Fixed
- Event parse errors

## [0.11.2] - 2024-06-07
### Fixed
- PixClaim log error list

## [0.11.1] - 2024-05-21
### Fixed
- due parameter to BrcodePreview resource

## [0.11.0] - 2024-04-01
### Added
- update method to Issuing Purchase resource

## [0.10.0] - 2024-03-05
### Added
- IssuingToken resource
- IssuingTokenDesign resource
- IssuingTokenRequest resource
- IssuingTokenActivation resource

## [0.9.0] - 2023-11-14
### Fixed 
- merchantCategoryType, description and holderId parameters to IssuingPurchase resource
- IssuingPurchase docstring in readme
- double slash request on Rest.getSubResource
### Changed
- senderTaxId and receiverTaxId parameters to DynamicBrcode resource
- type parameter to PixInfraction resource
### Added 
- method, fraudType and fraudId parameters to PixInfraction resource
- PixFraud resource
- PixUser resource

## [0.8.0] - 2023-06-19
### Added
- metadata parameter to IssuingPurchase resource

## [0.7.0] - 2023-05-11
### Added
- payerId and endToEndId parameter to BrcodePreview resource
- description parameter to StaticBrcode resource
### Changed
- nominalAmount and amount parameter to conditionally required to CreditNote resource

## [0.6.0] - 2023-04-27
### Added
- IssuingEmbossingKit resource
- pin parameter to update method in IssuingCard resource
- cashierBankCode attribute to StaticBrcode resource
### Removed
- cardDesignId and envelopeDesignId attributes to IssuingEmbossingRequest resource

## [0.5.0] - 2023-02-14
### Added
- IndividualIdentity resource

## [0.4.0] - 2022-12-28
### Added
- CreditHolmes resource

## [0.3.0] - 2022-12-02
### Added
- productId attribute to IssuingPurchase resource
- IssuingDesign resource
- IssuingStock resource
- IssuingRestock resource
- IssuingEmbossingRequest resource

## [0.2.0] - 2022-09-16
### Added
- StaticBrcode resource
- BrcodePreview resource
- DynamicBrcode resource
- CardMethod sub-resource
- CreditPreview sub-resource
- MerchantCountry sub-resource
- MerchantCategory sub-resource
- CreditNotePreview sub-resource
- flow parameter to query and page methods in PixClaim resource
- tags parameter to PixChargeback, PixClaim and PixInfraction resources
- tags parameter to query and page methods in PixChargeback, PixClaim and PixInfraction resources
- code attribute to IssuingProduct resource
- nominalInterest attribute to CreditNote resource
- zipCode, purpose, isPartialAllowed, cardTags and holderTags attributes to IssuingPurchase resource
- brcode, link and due attributes to IssuingInvoice resource
### Changed
- IssuingBin resource to IssuingProduct
- fine and interest attributes to return only in CreditNote.Invoice sub-resource
- expiration attribute returned-only to optional parameter in the CreditNote resource
- settlement parameter to fundingType and client parameter to holderType in Issuing Product resource
- bankCode parameter to claimerBankCode in PixClaim resource
- agent parameter to flow in PixClaim and PixInfraction resources
- agent parameter to flow on query and page methods in PixClaim resource
- Creditnote.Signer sub-resource to CreditSigner resource
### Removed
- IssuingAuthorization resource
- category parameter from IssuingProduct resource
- agent parameter from PixClaim.Log resource
- bacenId parameter from PixChargeback and PixInfraction resources

## [0.1.0] - 2022-06-03
### Added
- credit receiver's billing address on CreditNote

## [0.0.3] - 2022-05-23
### Added
- PixDomain resource for Indirect and Direct Participants
- code attribute to IssuingProduct resource
- PixDirector resource for Direct Participants
- CreditNote.Signer sub-resource
- CreditNote.Invoice sub-resource
- CreditNote.Transfer sub-resource
- get method to IssuingInvoice.Log resource
- Webhook resource to receive Events
- merchantFee atribute to IssuingPurchase
### Changed
- CreditNote.transfer parameter to payment and paymentType
- InfractionReport resource name to PixInfraction
- ReversalRequest resource name to PixChargeback
- PixInfraction and PixChargeback to post in batches
- delete methods name to cancel

## [0.0.2] - 2022-05-02
### Added
- PixKey resource for Indirect and Direct Participants
- PixClaim resource for Indirect and Direct Participants
- InfractionReport resource for Indirect and Direct Participants
- ReversalRequest resource for Indirect and Direct Participants
- get(), query(), page(), delete() and update() functions to Event resource.
- Event.Attempt sub-resource to allow retrieval of information on failed webhook event delivery attempts
- CreditNote resource for money lending with Stark's Infra endorsement.
- IssuingAuthorization resource for Sub Issuers
- IssuingBalance resource for Sub Issuers
- IssuingBin resource for Sub Issuers
- IssuingCard resource for Sub Issuers
- IssuingHolder resource for Sub Issuers
- IssuingInvoice resource for Sub Issuers
- IssuingPurchase resource for Sub Issuers
- IssuingTransaction resource for Sub Issuers

## [0.0.1] - 2022-03-16
### Added
- PixRequest resource for Indirect and Direct Participants
- PixReversal resource for Indirect and Direct Participants
- PixBalance resource for Indirect and Direct Participants
- PixStatement resource for Direct Participants
- Event resource for webhook receptions
