# Sign Fps Meter releases using Termux

GitHub Actions can build and sign the APK with the same private key every time and publish it directly to GitHub Releases. Until all four signing secrets are set, the workflow publishes a debug-signed APK instead. If only some secrets are set, it fails rather than silently publishing a differently signed build.

## 1. Create a key on your phone

In Termux, install Java and the GitHub CLI:

```sh
pkg update
pkg install openjdk-21 gh
```

If `openjdk-21` is unavailable in your Termux repository, install an available `openjdk` package that provides `keytool`. Generate the key in your private Termux home directory (not inside the Git repository):

```sh
cd ~
umask 077
keytool -genkeypair -v -keystore fpsmeter-release.jks -storetype PKCS12 -alias fpsmeter -keyalg RSA -keysize 2048 -validity 10000
```

Choose a strong keystore password and fill in the requested identity details. For PKCS12, use the same key password if prompted. **Keep the keystore and password safe and back them up securely.** Losing either means future builds cannot update existing installations. Never commit or share the file or passwords.

## 2. Add secrets from Termux

Authenticate `gh` with `gh auth login`, following the on-device instructions. Choose GitHub.com and HTTPS and complete authentication in your browser. Then run:

```sh
gh secret set KEYSTORE_BASE64 --repo 1-aftab/fps-meter < <(base64 < ~/fpsmeter-release.jks | tr -d '\n')
gh secret set KEYSTORE_PASSWORD --repo 1-aftab/fps-meter
gh secret set KEY_ALIAS --repo 1-aftab/fps-meter
gh secret set KEY_PASSWORD --repo 1-aftab/fps-meter
```

For the last three commands, enter the keystore password, the alias `fpsmeter`, and the key password respectively, when prompted. Avoid putting passwords in commands, shell history, chat, or files in the repository. The commands are intended for Termux's Bash shell; `gh secret set` reads the keystore from standard input without printing it. Check the secret **names** with:

```sh
gh secret list --repo 1-aftab/fps-meter
```

## 3. Run and download

Once the updated workflow is merged to `main`, push to `main` or run it from Termux:

```sh
gh workflow run release.yml --repo 1-aftab/fps-meter --ref main
gh run list --repo 1-aftab/fps-meter --workflow release.yml --limit 5
gh release list --repo 1-aftab/fps-meter --limit 5
```

After a successful run, download `Fps-Meter-release.apk` from that run's GitHub Release. The workflow uses `assembleRelease`, signs using your secret keystore, and uploads directly to Releases, not Actions artifacts. Future releases signed with the same key can update each other, subject to Android version-code rules.

**First transition:** the existing APKs are debug-signed with different keys. Switching to your release key normally requires uninstalling the old app first, which deletes its local data. Keep using the same keystore afterward; changing it creates the same problem. GitHub Actions and write access to repository contents must be enabled.
