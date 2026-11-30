# Upstream sync

Nuralix Agent Android is forked from
[anomalyco/opencode-android](https://github.com/anomalyco/opencode-android). Upstream develops on
`dev`, not `main`.

## Automated check

`.github/workflows/upstream-sync.yml` runs weekly and on demand. It:

1. Fetches `anomalyco/opencode-android`.
2. Reports how many commits `dev` is ahead of the fork's `main`.
3. Opens or updates an issue titled **Upstream sync available** with the comparison link and the
   list of new commits.

It never merges or pushes anything. Bringing changes forward stays deliberate: the fork has moved
every source file, changed the application ID and replaced display strings, so an automatic merge
would usually conflict.

## Manual sync

```sh
git remote add upstream https://github.com/anomalyco/opencode-android.git
git fetch upstream dev
git switch -c sync/upstream-$(date +%Y-%m-%d)
git merge upstream/dev
```

Resolve conflicts in this order:

1. **Package names:** upstream may add files under `ai/opencode`. Move them to
   `ai/nuralix/agent` and replace `ai.opencode` with `ai.nuralix.agent`.
2. **Gradle namespace:** keep the `ai.nuralix.agent` template in
   `build-logic/src/main/kotlin/OpenCodePlugins.kt` and the app's
   `namespace`/`applicationId`.
3. **Branding:** restore `Nuralix Agent` display names and the Nuralix assets. Strings that
   describe the desktop/server app keep `OpenCode`, because the computer side is still OpenCode.
4. **SDK level:** keep `MIN_SDK = 29` and preserve the Android 10/11 compatibility guards.
5. **Protocol:** take upstream's HTTP/SSE routes, JSON keys, pairing-link schemes, CLI commands and
   deep-link hosts unchanged.

Push the branch and open a pull request into `main`. The **Build APK** workflow builds it; install
the debug APK on an Android 10 or 11 device and check pairing, sessions, sharing and notifications
before merging.

## Known intentional differences

- `minSdk` 29 instead of 33.
- `applicationId` `ai.nuralix.agent` and package `ai.nuralix.agent.*`.
- Nuralix display names and brand assets.
- Fork workflows build APKs instead of publishing to Google Play.
