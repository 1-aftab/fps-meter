<div align="center">
  <img src="docs/fps-meter-logo.svg" width="144" height="144" alt="Fps Meter waveform logo" />
  <h1>Fps Meter</h1>
  <p><strong>A personal Android performance overlay for games and apps.</strong></p>
  <p>See frame rates and device metrics at a glance, without leaving your game.</p>
  <p>
    <a href="https://github.com/1-aftab/fps-meter/releases"><img alt="Download from GitHub Releases" src="https://img.shields.io/badge/Download-GitHub%20Releases-333333?style=for-the-badge&amp;logo=github" /></a>
    <img alt="Android API 26 and above" src="https://img.shields.io/badge/Android-API%2026%2B-444444?style=for-the-badge&amp;logo=android" />
    <img alt="Language Kotlin" src="https://img.shields.io/badge/Language-Kotlin-555555?style=for-the-badge&amp;logo=kotlin" />
    <img alt="Version 4.0" src="https://img.shields.io/badge/Version-4.0-666666?style=for-the-badge" />
    <img alt="MIT license" src="https://img.shields.io/badge/License-MIT-777777?style=for-the-badge" />
  </p>
</div>

---

## What it does

Fps Meter is a private-use Android app that places a movable performance display over other apps. Use it to check frame rate and supported device metrics while playing, and review recorded sessions afterward. Its interface, floating bubble, and launcher logo use a clean monochrome style.

### Features

- **Live FPS overlay** — choose a compact or RTSS-style layout, adjust the position, size and opacity, and show frame time alongside FPS.
- **Two measurement methods** — Choreographer provides low-overhead display frame pacing; SurfaceFlinger can measure game frame presentation with Shizuku or root. Results depend on the device and method.
- **Optional VK/GL badge** — show or hide the detected renderer in overlay settings. It is off by default on new installs; existing preferences are preserved.
- **Device telemetry** — optional battery information, temperatures, CPU/GPU load, RAM and swap where supported by the device and permissions.
- **Floating controls** — use the draggable bubble or Quick Settings tile to control the overlay. The bubble can also control FPS recording.
- **Game sessions** — configure supported auto-start and recording options, then review FPS history and performance analytics.
- **First-use passkey** — the app asks for a passkey before its first use. This is a convenience gate, not strong security: the fixed passkey is embedded in the APK and can be extracted. Clearing app data or reinstalling requires it again.

## Requirements & setup

| Requirement | Details |
| --- | --- |
| Android | Android 8.0 or later (**API 26+**) |
| Overlay | Allow **Display over other apps** to show the meter |
| Notifications | Allow notifications when prompted on Android 13+ for the foreground service |
| Shizuku / root | Optional for privileged SurfaceFlinger measurements and some hardware metrics; availability varies by device |
| Accessibility | Optional for automatically starting/stopping the overlay for selected apps |

1. Download `Fps-Meter-debug.apk` from [GitHub Releases](https://github.com/1-aftab/fps-meter/releases) and install it.
2. Open Fps Meter and enter the first-use passkey.
3. Grant the overlay permission, select the metrics you want, and start the overlay.
4. For supported game-specific FPS measurements, set up Shizuku or root and select the SurfaceFlinger provider. For automatic per-game activation, enable the accessibility service.

See [known issues and limitations](KNOWN_ISSUES_AND_LIMITATIONS.md) and the [setup guide](tutorials/README.md) for more details. Some metrics may be unavailable or inaccurate depending on Android version, device manufacturer, permissions, or the game.

## Technology

| Component | Used in this project |
| --- | --- |
| Language | Kotlin 2.2.10 |
| UI | Jetpack Compose and Material 3 |
| Android | Minimum API 26 · target and compile API 36 |
| Build | Gradle wrapper 9.3.1 · Android Gradle Plugin 9.1.0 · JDK 21 |
| Privileged access | Shizuku API 13.0.0 or optional root |
| Testing | JUnit, AndroidX test and Espresso |
| Application ID | `com.aftab.fpsmeter` |
| App version | `4.0` (version code `32`) |

## Build & releases

The GitHub Actions workflow runs unit tests and publishes an **unsigned, zip-aligned release APK** directly to a GitHub pre-release. It does not use Actions artifacts or GitHub signing secrets. A push to `main` triggers the workflow; manual runs are also available. The workflow needs permission to write repository contents.

Download `Fps-Meter-unsigned.apk`, sign it locally with your own keystore using Android `apksigner` (or a compatible signing app), verify the signature, and upload the signed APK to your own release. An unsigned APK cannot be installed. Keep your keystore safe and reuse it for updates. Switching from an APK signed with a different key requires uninstalling it first and will delete its local data. See the [local signing notes](tutorials/KEYSTORE_SETUP.md).

### Build locally

Install **JDK 21** and the Android SDK with API 36, then run:

```bash
./gradlew testDebugUnitTest assembleDebug
```

Find the APK at `app/build/outputs/apk/debug/app-debug.apk`.

## License

This project includes code distributed under the MIT License. The original copyright notice and license terms are retained in [LICENSE](LICENSE).
