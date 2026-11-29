# BlockAds Lite

A lite custom version of [BlockAds](https://github.com/pass-with-high-score/blockads-android) (GPL-3.0), made by Claude AI.

## What changed
- Home screen shows only three buttons: **Browser**, **Firewall**, **Settings**.
- Bottom navigation removed. Filter lists, custom domain rules and browser element rules moved into **Settings → Ad blocking**, together with the system-wide protection switch.
- Removed from Settings: Proxy & VPN, Tailscale, Exclude LAN, sponsor link, update checks / update channels, community links.
- App name: **BlockAds Lite**. Package ID `app.pwhs.blockads.lite`, so it installs next to the original app.
- About screen notes that this is a lite custom version.

## Build the APK
**On GitHub (easiest):** push this folder to a GitHub repo. The workflow in `.github/workflows/build-lite-apk.yml` runs automatically. Open the **Actions** tab, select the latest run, and download the `BlockAds-Lite-apk` artifact.

**On your computer:** open the folder in Android Studio (JDK 17+), let Gradle sync, then run
`./gradlew :app:assembleFdroidDebug`. The APK is written to `app/build/outputs/apk/fdroid/debug/`.
