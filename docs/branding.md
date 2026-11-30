# Brand assets

The current Nuralix artwork is a placeholder. These are the files to replace when final artwork
arrives:

| Asset | File |
| --- | --- |
| Adaptive launcher foreground | `app/src/main/res/drawable/ic_launcher_foreground.xml` |
| Themed icon layer | `app/src/main/res/drawable/ic_launcher_monochrome.xml` |
| Launcher background colour | `app/src/main/res/values/colors.xml` (`ic_launcher_background`) |
| Splash | `app/src/main/res/values/themes.xml` (uses the launcher foreground) |
| In-app mark, light | `app/src/main/res/drawable/nuralix_app_mark.xml` |
| In-app mark, dark | `app/src/main/res/drawable-night/nuralix_app_mark.xml` |
| Wordmark, light | `app/src/main/res/drawable-nodpi/nuralix_wordmark.png` |
| Wordmark, dark | `app/src/main/res/drawable-night-nodpi/nuralix_wordmark.png` |
| Notification small icon | `feature/system/src/main/res/drawable/ic_nuralix_mark.xml` |
| App name | `app/src/main/res/values/strings.xml` (`app_name`) |

Keep the launcher foreground inside the adaptive icon's 66 dp safe zone. Notification icons
must be a single-colour silhouette on a transparent background.

The wordmark is drawn at 200 × 36 dp in the server list, from a 1280 × 230 px PNG. Keep that
aspect ratio and transparent background.

`feature/system/src/main/AndroidManifest.xml` also has a literal `Nuralix Agent` label for one
activity; update it if the product name changes.
