# Local APK signing

The current workflow publishes a debug-signed `Fps-Meter-debug.apk` to GitHub Releases. It is installable as-is, but debug keys can differ between builds. To sign an optimized release APK yourself, build an unsigned `assembleRelease` APK and zip-align it using Android build tools first. Earlier unsigned, aligned pre-release APKs remain available in GitHub Releases. The workflow does not use repository signing secrets.

1. Download the unsigned APK from the pre-release to your phone.
2. Sign it with your existing `fpsmeter-release.jks` keystore and alias `fpsmeter`, using Android's `apksigner` or a trusted APK signing app. Use the password you created for that key. Do not modify the APK after signing it.
3. Verify the APK signature with `apksigner verify --verbose --print-certs`, or the equivalent feature in your signing app.
4. Upload the signed APK to a GitHub Release. Keep the keystore and passwords backed up securely; do not upload them or commit them to the repository.

Always use the same keystore for future updates. A change in signing key requires uninstalling the existing app before installing the new APK, which deletes its local data. Release signing alone does not automatically make an APK compatible with earlier debug-signed builds.
