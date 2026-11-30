# Releasing

This fork does not publish to Google Play. Builds are made by GitHub Actions and attached to the
workflow run.

## Builds

`.github/workflows/build.yml` runs on every push to `main` and on **Actions → Build APK → Run
workflow**. It produces:

- `Nuralix-Agent-Android-debug.apk`: the `debug` build, installed alongside the release build
  because its application ID ends in `.debug`.
- `Nuralix-Agent-Android-universal.apk`: the minified `release` build, signed with the CI debug
  key. It installs directly; Android may ask you to allow installs from your browser or file
  manager the first time.

Both are uploaded as workflow artifacts with 30-day retention. Unit tests run after the APKs are
built and do not block the artifacts.

## Pre-release

A successful push to `main` also updates the rolling `nuralix-latest` GitHub pre-release with
`Nuralix-Agent-Android-universal.apk`. Manual runs only upload artifacts.

If an update fails with a signature mismatch, uninstall the previous build once. The signing key is
kept in the Actions cache; clearing the cache starts a new key.

## Versions

`versionCode` is the GitHub Actions run number. `versionName` is `0.1.0-<short sha>` unless
`OC_VERSION_NAME` is set. No tags or Play version codes are involved.

## Signing

The release build signs with the debug keystore that Gradle creates on the runner. The workflow
caches `~/.android/debug.keystore` so successive APKs keep one signature. This is a sideload key,
not a Play upload key; do not use it for a store release.

## Upstream releases

Upstream's Play publishing lives in the upstream repository and is not part of this fork. See
[upstream.md](upstream.md) for bringing upstream changes forward.
