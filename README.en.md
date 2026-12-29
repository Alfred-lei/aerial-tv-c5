# Aerial TV · Vidda C5 Pro Max Community Edition

An independent Android TV launcher derived from [Aerial TV 2.38](https://github.com/pengchujin/aerial-tv), adapted and tested specifically on Vidda C5 Pro Max. Not affiliated with Vidda, Hisense, Apple, or the upstream authors.

[简体中文](README.md) · [Releases](https://github.com/Alfred-lei/aerial-tv-c5/releases/latest)

## On-device screenshots

Historical C5.7 screenshots (C5.11 redesigns the Control Center), captured on the Vidda C5 Pro Max (Android 14 / Q1024), not mockups. Home and Control Center images are original 1920 × 1080 screen captures. Settings screenshots are cropped to omit the private LAN configuration QR code.

| Idle home | Remote-control focus |
| --- | --- |
| ![Idle home](docs/screenshots/home-idle.png) | ![Remote-control focus](docs/screenshots/home-focus.png) |
| **Control Center · live metrics** | **Personalization · clock and date** |
| ![Control Center](docs/screenshots/control-center.png) | ![Clock settings](docs/screenshots/clock-settings.png) |

[View layout settings](docs/screenshots/layout-settings.png)


## Highlights
- Transparent, frosted or hidden app shelf; four focus modes including borderless glass; idle focus fades after 4.5 seconds.
- Custom clock/date/weather, optional network throughput and RAM free/used/percentage, hidden while scrolling down.
- Modular Control Center with source, network, native picture and sound modes, brightness settings, live RAM/CPU and vendor cleanup; the top-right button opens launcher settings. Native C5 ambience follows the system idle setting.
- LAN phone configuration, original vendor app artwork, independent application ID.
- No root or firmware modifications required to try the app.

## Installation & testing
Download the signed public `Aerial-TV-C5-2.38-c5.11-standard.apk` from Releases. Existing guard users should install `Aerial-TV-C5-2.38-c5.11-guard.apk` instead. Verify SHA-256. Install using the TV's supported USB installer or authorized ADB:
```sh
adb install -r Aerial-TV-C5-2.38-c5.11-standard.apk
```
Open Aerial from the stock app list. Keep the original launcher installed. The standard variant registers HOME; the separately provided guard variant does not. Keep the stock launcher installed and only select a new HOME if supported. Optional guard/accessibility setup is not required for initial evaluation. To remove it, turn off any guard services you enabled and uninstall package `app.orchard.tv.c5custom` using app settings. See [installation guide](docs/INSTALL.md).

Tested on Vidda C5 Pro Max, Android 14 / Q1024. The same source was tested on-device using the local upgrade signature; the separately signed public APK has been signature-verified, not independently fresh-installed on that model. 908 total test executions passed (454 per variant). Other models/firmwares are unverified. CPU unavailable is shown as a dash; vendor cleanup retains the vendor UI.

## Build
JDK 17, Android SDK 36:
```sh
./gradlew :app:testStandardDebugUnitTest :app:testGuardDebugUnitTest :app:assembleStandardRelease :app:assembleGuardRelease
```
Use your own signing key; never commit credentials or signing files. Local debug-signed builds cannot upgrade a differently signed APK.

## License & safety
MIT, retaining copyright © 2026 pengchujin and upstream contributors. [License](LICENSE), [font license](FONT-LICENSE-OFL.txt), [security/privacy](SECURITY.md), [disclaimer](DISCLAIMER.md). Third-party media, logos and services retain their respective rights. Provided as-is without warranties; no guarantees of compatibility, performance improvements or support. Do not remove the stock launcher or modify firmware. Report issues with redacted logs only.
