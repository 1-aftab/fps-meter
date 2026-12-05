# Fps Meter

Android FPS overlay based on the source from [FPS-Meter-Android](https://github.com/rdevz-ph/FPS-Meter-Android). See [LICENSE](LICENSE) for the original license and [known issues](KNOWN_ISSUES_AND_LIMITATIONS.md) and [setup instructions](tutorials/README.md) for device requirements.

The application ID is `com.aftab.fpsmeter` (distinct from the original app). Download `Fps-Meter-debug.apk` from this repository's **Releases** page. This is a debug-signed build, not a production-signed release: signing keys can differ between builds, so updating may require uninstalling the previous build and losing its local data. It can coexist with the original app.

The build workflow runs unit tests and builds the APK, then publishes it directly to a GitHub Release; it does not upload Actions artifacts. GitHub Actions must be enabled with permission to write repository contents. A push to `main` or the working branch triggers a build; manual runs are also available after the workflow is present on the default branch.

To build locally, install JDK 21 and Android SDK 36, then run `./gradlew testDebugUnitTest assembleDebug`. The APK is at `app/build/outputs/apk/debug/app-debug.apk`.

This private copy asks for a passkey on first use. This is a convenience gate, not strong security: the fixed passkey is embedded in the app and can be extracted. Clearing app data or reinstalling requires the passkey again; it is not backed up.
