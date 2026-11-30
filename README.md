# Nuralix Agent for Android

Nuralix Agent is the Android client for an OpenCode server. It keeps the upstream app's
sessions, voice calls, notifications, sharing and pairing flows, and it runs on Android 10
(API 29) and newer.

This repository is a fork of [anomalyco/opencode-android](https://github.com/anomalyco/opencode-android).
The server protocol, HTTP/SSE routes, pairing links and JSON payloads are unchanged: pair it with
the same OpenCode server you already use.

## Install

Builds are produced by GitHub Actions, not from a local Android SDK:

- **Rolling build:** every push to `main` uploads a debug APK and a universal release APK
  (`Nuralix-Agent-Android-universal.apk`) to the workflow run's **Artifacts**.
- **Pre-release:** successful `main` builds also publish the universal APK on the
  [`nuralix-latest`](../../releases/tag/nuralix-latest) pre-release.
- To build on demand, open **Actions → Build APK → Run workflow**.

The release APK is signed with the fork's release key so it installs directly. Android may ask
you to allow installs from your browser or file manager the first time.

If Android says **"App not installed"**, uninstall any build made before the release key was
introduced once; those builds used a different throwaway key. Also check the download is exactly
the size shown on the release page.

## Pair with your computer

1. On your computer, run `opencode pair --remote` in a terminal (works from any network), or
   type `/pair` in OpenCode and open **Settings → Pairing**.
2. On the phone, open **Nuralix Agent**, scan the QR code, or paste the pairing link.
3. **Enter a Server Manually** works too if you already know the server address and password.

Pairing links and the `opencode://` / `opencode-ios://` schemes are unchanged, so existing
servers and QR codes keep working.

## Build locally

Local builds are optional; CI is the source of truth.

```sh
scripts/check.sh                 # assemble, lint and unit tests for every module
./gradlew :app:assembleDebug     # app/build/outputs/apk/debug/app-debug.apk
```

Needs JDK 17 and an Android SDK with platform 37.

## Upstream

`upstream-sync.yml` checks `anomalyco/opencode-android` weekly and opens an issue when `dev` has
newer commits. See [docs/upstream.md](docs/upstream.md) for the manual merge and conflict notes.

## Brand assets

The launcher icon, in-app mark, wordmark and notification icon in this repository are
placeholders. Replace the files listed in [docs/branding.md](docs/branding.md) when the final
Nuralix artwork is ready.

## Attribution

The app is derived from OpenCode Android by Anomaly. Upstream copyright and licence notices
remain in the source files and documentation.
