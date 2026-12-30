# Change Log
All notable changes, such as SDK releases, updates and fixes, are documented in this file.

+ note: when you update new version, you also need to check the latest proguard file 
+ https://docs.zoloz.com/zoloz/saas/integration/neug2p#G6ZlO

## Version 2.3.2.261228100903
+ Add button-confirm mode and new response fields for VideoVerify
+ Optimize multi-action frame caching for Android SDK
+ Fix ZDoc Toyger init failure retry storm that flooded SYSTEM_ERROR per case
+ Fix NoSuchMethodError in scan AAR caused by DialogHelper.alert return-value change
+ Fix NPE on BioServiceManager singleton in BaseCameraPermissionActivity
+ Dedupe identical SYSTEM_ERROR reports and add backoff for upload retries
+ Improve Pixel Fold verification experience in webc-lite

## Version 2.3.1.261210101813
+ Integrate strong-typed device fingerprint and upgrade partner SDK dependencies
+ Upgrade dtsecurity merchant header fingerprint SDK and clean up legacy AAR
+ Upgrade toyger native dependency and fix JNI crashes in HK wallet flows
+ Fix Android 6 low-version crash and zdoc crash issues
+ Fix TimestampListener NPE under concurrent access
+ Fix missing face video in ABMB flow
+ Harden voice broadcast locale handling and missing-resource alerts
+ Improve face model loading compatibility with legacy merged assets

## Version 2.3.0.261125100851
+ Add document full-process video capture for Real ID & IDR
+ Fix NFC passport reading failure and version rollback on SCB
+ Fix "Unable to start activity" crash in module-bio (Vantage)
+ Fix ZIM upload timeout code 97 not mapped to network family
+ Fix black screen after photo selection and white face guide page in zdoc-capture
+ Fix camera freeze after liveness on SM-A5260 (RealID/Airstar)
+ Fix crash on Android 6 low-end devices
+ Generate zdoc dynamic resource keep rules, compatible with AGP 9 resource shrinking
+ Update face base model assets to 1.0.2

## Version  2.2.9.261111145551
+ Integrate device fingerprint SDK for Android eKYC
+ Fix device fingerprint init and OAID collection blocking main thread, JNI encoding and malformed DER certificate crash
+ Harden face voice broadcast, fix missing-resource alert in Connect flow and hasVoice threshold
+ Fix black preview screen after QR scan fallback to manual capture in RealId & IDR
+ Remove deprecated NdkCamera code from SDK

## Version  2.2.8.261029095929
+ Fix NFC invalid context causing no callback to SDK
+ Fix zimInitResp crash on initialization failure
+ Fix toygerService cross-thread invocation crash
+ Fix camera metadata null pointer and document autofocus NPE
+ Add RealID location detection option with VPN detection and permission optimization
+ Fix Pixel Fold screen switch issue for document capture
+ Android client stability improvements and logging refactoring

## Version  2.2.7.261014100657
+ NFC passport MRZ OCR upload with complete MRZ information
+ Add MrzOcrInfoParser for NFC passport data extraction and optimization
+ Upgrade NFC module version to 2.0.0.260928181225

## Version  2.2.5.260909145122
+ Upgrade SecureRandom and SHA-256 algorithm for weak hash/random remediation
+ Add WebSocket client for video verification
+ Remove deprecated RPC-Lite module
+ Update security utility classes for config and signing

## Version  2.2.4.260825162546
+ Add dynamic configurable video verification timeout
+ Add direction judgment module (OrientationJudge)
+ Enhance NFC EEP DG11 read validation
+ Fix OrientationJudge NPE and camera fallback logic

## Version  2.2.3.260806152621
+ Simplify and optimize voice recognition and TTS logic, migrate to Aliyun standard API
+ Adapt Android 16 large screen in manifest
+ Set appkey dynamically based on language environment
+ Refactor TTS voice config management
+ Adapt Google Play policy, upgrade targetSdk to Android 16
+ Remove deprecated build.gradle file
+ Update multi-language appkey naming
+ Update toyger for 2026 8A
+ Fix TTS null pointer exception
+ Add no-network-connection toast prompt in demo
+ Fix blink prompt not displaying after multi-action retry
## Version  2.2.1.260710151010
+ Enhance zdoc document recognition (CancelCode, ZdocAlgorithmFragment)
+ Optimize video will-verification controller and view
+ Enhance ZIM platform (ZimPlatform, ZimLitePlatform)
+ Update NFC-CN library
## Version  2.2.0.260623133930
+ Add chameleon example image switch reporting
+ Optimize passport auto-classify prompt copy and i18n
+ Fix crash log upload in BaseCameraPermissionFragment
+ Update toyger and face_base_assets
+ Fix client config text display when empty
## Version  2.1.9.260609095840
+ Add face brand logo and text hiding config
+ Fix TTS interruption logic
+ Optimize video encoding params
+ Update apsecurity sdk to support 16KB page size
+ Fix example image display logic
+ Fix null list return issue and add chameleon example image config switch

## Version  2.1.8.260513101836
+ Security Enhancement
+ Remove ISP module
+ NFC upgrade
+ Build optimization

## Version  2.1.7.260423163215
+ Security Enhancement
+ 

## Version  2.1.6.260414110801
+ update environment
+ NFC supports mainland China documents.

## Version 2.1.5.260330153149

## Version  2.1.4.260311152000

+ Fix UI compatibility issues and security enhancement.

## Version  2.1.3.260206183705

+ Fix compatibility issues on some devices

## Version 2.1.2.260115144712
## Version 2.1.1.251229142921
## Version 2.1.0.251217170122
## Version 2.0.9.251125163451
+ When you upgrade to 2.0.0 later version, you need to read carefully about this notice
+  https://docs.zoloz.com/zoloz/saas/maintenance/w-lbpzxt
+ there ars some  changes about integration the SDK
+ refer to  https://docs.zoloz.com/zoloz/saas/releasenotes/
+ this version，for easier customer integration, we have merged the libc++_shared.so library into the zolozcore package.
+ you don't need to integrated the libc++_shared.so again.
## Version 2.0.8.251113151316
+ When you upgrade to 2.0.0 later version, you need to read carefully about this notice
+  https://docs.zoloz.com/zoloz/saas/maintenance/w-lbpzxt
+ there ars some  changes about integration the SDK
+ refer to  https://docs.zoloz.com/zoloz/saas/releasenotes/
+ this version，for easier customer integration, we have merged the libc++_shared.so library into the zolozcore package.
+ you don't need to integrated the libc++_shared.so again.
## Version 2.0.7.251029113342
+ When you upgrade to 2.0.0 later version, you need to read carefully about this notice
+  https://docs.zoloz.com/zoloz/saas/maintenance/w-lbpzxt
+ there ars some  changes about integration the SDK
+ refer to  https://docs.zoloz.com/zoloz/saas/releasenotes/
+ this version，for easier customer integration, we have merged the libc++_shared.so library into the zolozcore package.
+ you don't need to integrated the libc++_shared.so again.

## Version 2.0.6.251009104745
+ When you upgrade to 2.0.0 later version, you need to read carefully about this notice
+  https://docs.zoloz.com/zoloz/saas/maintenance/w-lbpzxt
+ there ars some  changes about integration the SDK
+ refer to  https://docs.zoloz.com/zoloz/saas/releasenotes/
+ this version，for easier customer integration, we have merged the libc++_shared.so library into the zolozcore package.
+ you don't need to integrated the libc++_shared.so again.

## Version 2.0.5.250916100104
+ When you upgrade to 2.0.0 later version, you need to read carefully about this notice
+  https://docs.zoloz.com/zoloz/saas/maintenance/w-lbpzxt
+ there ars some  changes about integration the SDK
+ refer to  https://docs.zoloz.com/zoloz/saas/releasenotes/
+ this version，for easier customer integration, we have merged the libc++_shared.so library into the zolozcore package.
+ you don't need to integrated the libc++_shared.so again.

## Version 2.0.4.250825152718
+ When you upgrade to 2.0.0 later version, you need to read carefully about this notice
+  https://docs.zoloz.com/zoloz/saas/maintenance/w-lbpzxt
+ there ars some  changes about integration the SDK
+ refer to  https://docs.zoloz.com/zoloz/saas/releasenotes/
+ this version，for easier customer integration, we have merged the libc++_shared.so library into the zolozcore package.
+ you don't need to integrated the libc++_shared.so again.

## Version 2.0.3.250811111422
+ When you upgrade to 2.0.0 later version, you need to read carefully about this notice
+ https://docs.zoloz.com/zoloz/saas/maintenance/w-lbpzxt
+ there ars some  changes about integration the SDK
+ refer to  https://docs.zoloz.com/zoloz/saas/releasenotes/
+

## Version 2.0.2.250724111229
+ When you upgrade to 2.0.0 later version, you need to read carefully about this notice
+ https://docs.zoloz.com/zoloz/saas/maintenance/w-lbpzxt
+ there ars some  changes about integration the SDK
+ refer to  https://docs.zoloz.com/zoloz/saas/releasenotes/
+ 
## Version 2.0.1.250715140231
+ **above this version, this SDK can support Android 16KB pageSize**
+ When you upgrade to 2.0.0 later version, you need to read carefully about this notice
+ https://docs.zoloz.com/zoloz/saas/maintenance/w-lbpzxt
+ there ars some changes about integration the SDK
+ refer to  https://docs.zoloz.com/zoloz/saas/releasenotes/

## Version 2.0.0.250624102841
+ When you upgrade to 2.0.0 later version, you need to read carefully about this notice
+ there ars some changes about integration the SDK
+ https://docs.zoloz.com/zoloz/saas/maintenance/w-lbpzxt
+ Specific changes:
+ Add libc++_shared.so in the src/main/libs directory.
+ Add configuration settings in the build.gradle file under the app directory.
  ```
  sourceSets {
    main {
     jniLibs.srcDirs = ['src/main/libs']
    }
   }
  ```
+ refer to  https://docs.zoloz.com/zoloz/saas/releasenotes/


## Version 1.5.6.250610163507
+ refer to  https://docs.zoloz.com/zoloz/saas/releasenotes/

## Version 1.5.5.250519101845
+ refer to  https://docs.zoloz.com/zoloz/saas/releasenotes/

## Version 1.5.4.250430113339
+ refer to  https://docs.zoloz.com/zoloz/saas/releasenotes/


## Version 1.5.3.250415165302
+ refer to  https://docs.zoloz.com/zoloz/saas/releasenotes/


## Version 1.5.2.250328102654
+ refer to  https://docs.zoloz.com/zoloz/saas/releasenotes/

## Version 1.5.1.250221170434
+ refer to  https://docs.zoloz.com/zoloz/saas/releasenotes/a087-zlq#JMDD9

## Version 1.5.0.250114155639
+ refer to  https://docs.zoloz.com/zoloz/saas/releasenotes/bzitr7el#ubCdW

## Version 1.4.9.250106110026
+ refer to  https://docs.zoloz.com/zoloz/saas/releasenotes/xalv_6vz#IZjZO

## Version 1.4.8.241216154318
+ refer to  https://docs.zoloz.com/zoloz/saas/releasenotes/juvgoelg#UdIfy

## Version 1.4.7.241202192124
+ refer to  https://docs.zoloz.com/zoloz/saas/releasenotes/o-swbkmo#R8RGM

## Version 1.4.6.241114114940
+ refer to  https://docs.zoloz.com/zoloz/saas/releasenotes/yny3lcwj#Z46vY

## Version 1.4.5.240925162606
+ refer to  https://docs.zoloz.com/zoloz/saas/releasenotes/ynxuckag#hzPGQ

## Version 1.4.4.240904145406
**Note** : This version integrates Nearx into ZolozKit. 
+ If you have previously utilized the features of Nearx,
+ when upgrading to this version, you need to remove the line of implementation for Nearx
+ Otherwise, there will be a class conflict
+ refer to  https://docs.zoloz.com/zoloz/saas/releasenotes/ii81yc8j#C3l2Y

## Version 1.4.3.240814151616
+ refer to  https://docs.zoloz.com/zoloz/saas/releasenotes/

## Version 1.4.2.240710110801
+ refer to  https://docs.zoloz.com/zoloz/saas/releasenotes/ipwf9m-h#C3l2Y

## Version 1.4.2.240628152408
+ refer to  https://docs.zoloz.com/zoloz/saas/releasenotes/ekyc-saas-updates-20240705#XMR41

## Version 1.4.1.240604171116
+ refer to  https://docs.zoloz.com/zoloz/saas/releasenotes/ekyc-saas-updates-20240606#XMR41

## Version 1.4.0.240520142748
+ refer to  https://docs.zoloz.com/zoloz/saas/releasenotes/ekyc-saas-updates-20240522#XMR41

## Version 1.3.7.240326103427
+ Fix some bugs.
+ refer to  https://docs.zoloz.com/zoloz/saas/releasenotes/ekyc-saas-updates-20240411#XMR41

## Version 1.3.7.240319135852
+ Fix some bugs.
+ refer to  https://docs.zoloz.com/zoloz/saas/releasenotes/

## Version 1.3.6.240223182256
+ refer to  https://docs.zoloz.com/zoloz/saas/releasenotes/ekyc-saas-updates-20240301#XMR41

## Version  1.3.5.240102094458
+ refer to  https://docs.zoloz.com/zoloz/saas/releasenotes/ekyc-saas-updates-20240104#Ai48R


## Version  1.3.4.231205171033
+ refer to  https://docs.zoloz.com/zoloz/saas/releasenotes/ekyc-saas-updates-20231208#8JBXT


## Version 1.3.3.231103135532
+ Added a new operation guide diagram in the NativeSDK scanning page for Real ID and ID Recognition. Users will be prompted to center their ID within the capture box, for both the front and back sides of the document.
  **Notice:**
   We will not update this changeLog later, Refer to this link about the SDK release note detail : https://docs.zoloz.com/zoloz/saas/releasenotes/
+ refer to https://docs.zoloz.com/zoloz/saas/releasenotes/ekyc-saas-updates-20231103#IZj88

## Version 1.3.2.231020100216
+ Improve identification document prompt experience

**Notice:**
If you are upgrading from an older version, you need to configure the newly added text In the Portal's UI Configuration page.
![img_1.png](img_1.png)
If the configuration for the newly added texts, namely "zdoc_msg_too_dark", "zdoc_msg_too_bright", and "zdoc_msg_abrasion", is not available,
the corresponding English texts will be displayed by default. This may cause inconsistency with the set language.
I would recommend re-importing from In the Portal's UI Configuration page and configuring these new texts. Once you have made the necessary configurations, you can export the file again.

## Version 1.3.1.230925144644
+ Fix some bugs.
+ Improve face detection capabilities
+ Add new feature for doc detection by NFC

## Version 1.3.0.230907171559
+ Fix some bugs.

**Notice:**

If other SDKs are integrated at the same time, and you run into issue "More than one file was found with OS independent path 'lib/arm64-v8a/libc++_shared.so'".
The main reason is that the ZOLOZ SDK and other SDKs add the libc++_shared.so library. The solution is to add the following configuration in the build.gradle.

```groovy
  packagingOptions {
    pickFirst 'lib/arm64-v8a/libc++_shared.so'
    pickFirst 'lib/armeabi-v7a/libc++_shared.so'
  }
```

## Version 1.2.17.230721110219
+ Fix some bugs.

## Version 1.2.16.230625174717
+ Fix some bugs.

## Version 1.2.15.230522102749
+ Fix some bugs.

## Version 1.2.14.230511093806
+ Fix some bugs.

## Version 1.2.13.230404102843
+ Fix some bugs.

## Version 1.2.12.230322103026
+ Fix some bugs.

## Version 1.2.11.230224141004
+ Add text to the face capture interface as it supports displaying multiple paragraphs of custom content.
+ Fix some bugs.

## Version 1.2.10.230112141843
+ Fix face retry data issues

## Version 1.2.9.221014103813
+ Fix some bugs.

## Deprecated
## Version 1.2.9.221008144313
+ Fix some bugs.
+ Improve ui config capabilities

## Deprecated
## Version 1.2.8.220817145238
+ Accessibility Support

## Deprecated
## Version 1.2.7.220715155219
+ Improve face detection capabilities

## Deprecated
## Version 1.2.6.220705114203
+ Fix device id issues

## Version 1.2.6.220616153250
+ Improve face detection capabilities


## Version 1.2.5.220513101757
+ Improve face detection capabilities

## Version 1.2.4.220419103223
+ Improve face detection capabilities

## Version 1.2.3.220328142726

+ Fix compatibility issues on some devices

## Version 1.2.3.220215114217

+ Improve face detection capabilities

## Version 1.2.2

+ fix the conflict class for MPaaS.

## Version 1.2.1

+ Improve flash detection capabilities
+ Improve camera focus capabilities
+ Improve the reverse side of documents detection capabilities
+ Improve occlusion detection capabilities

## Version 1.2.0

+ Support multi face detection
+ Improve occlusion detection capabilities

## Version 1.1.0

+ Improve SDK security.
+ Fixed the camera focus issue on old Samsung devices.

## Version 1.0.3

+ Fixed webview config.

## Version 1.0.2

+ Fixed UI Configuration bugs.

## Version 1.0.0

+ First release ZOLOZ sdk for RealId/Connect product.