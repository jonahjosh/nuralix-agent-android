# Releasing

This fork does not publish to Google Play. Builds are made by GitHub Actions and attached to the
workflow run.

## Builds

`.github/workflows/build.yml` runs on every push to `main` and on **Actions → Build APK → Run
workflow**. It produces:

- `Nuralix-Agent-Android-debug.apk`: the `debug` build, installed alongside the release build
  because its application ID ends in `.debug`.
- `Nuralix-Agent-Android-universal.apk`: the minified `release` build, signed with the fork's
  release key. It installs directly; Android may ask you to allow installs from your browser or
  file manager the first time.

Both are uploaded as workflow artifacts with 30-day retention. Unit tests run after the APKs are
built and do not block the artifacts.

## Pre-release

A successful push to `main` also updates the rolling `nuralix-latest` GitHub pre-release with
`Nuralix-Agent-Android-universal.apk`. Manual runs only upload artifacts.

Builds made before the release key was introduced generated a new debug key on every run, so
installing over one fails with "App not installed"; uninstall it once. Builds since then share
one key.

## Versions

`versionCode` is the GitHub Actions run number. `versionName` is `0.1.0-<short sha>` unless
`OC_VERSION_NAME` is set. No tags or Play version codes are involved.

## Signing

Release builds sign with the key in the `NURALIX_KEYSTORE_BASE64` Actions secret, unlocked by
`NURALIX_KEYSTORE_PASSWORD`, with alias `NURALIX_KEY_ALIAS` and key password
`NURALIX_KEY_PASSWORD`. `build.yml` writes it to the runner's temp directory before Gradle runs.
Local release builds without those variables fall back to the debug key.

```bash
keytool -genkeypair -keystore nuralix-release.keystore -storetype PKCS12 -alias nuralix \
  -keyalg RSA -keysize 4096 -validity 10000 \
  -dname "CN=Nuralix Agent, OU=Android, O=Nuralix, C=US"
base64 -w0 nuralix-release.keystore | gh secret set NURALIX_KEYSTORE_BASE64
```

Back the keystore up somewhere safe. Replacing it changes the app's signature, so testers must
uninstall once before installing a build signed by the new key. This is a sideload key, not a Play
upload key; do not use it for a store release.

## Upstream releases

Upstream's Play publishing lives in the upstream repository and is not part of this fork. See
[upstream.md](upstream.md) for bringing upstream changes forward.
