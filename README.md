# Overdrive Companion (Android)

A lightweight Android WebView wrapper for the official Overdrive Link site.

## Behavior
- Opens `https://overdriveps5.dev/connect` first so you can enter the pairing code shown in Overdrive on your PS5.
- Uses the official website's own connection flow; it does not collect, store, or transmit the code itself.
- After the official site completes pairing, the site can continue to its normal experience inside the app.
- Enables JavaScript and DOM storage required by the website and keeps normal WebView cookies between launches.
- Restricts in-app navigation to HTTPS pages on `overdriveps5.dev`; unrelated domains are not loaded inside the app.

## Build APK with GitHub Actions
1. Push these project files to the `main` branch.
2. Open **Actions → Build Overdrive Companion APK**. A push to `main` starts a build automatically; you can also run it manually.
3. Open the completed workflow run and download the `OverdriveCompanion-debug-apk` artifact.
4. Extract it and install `app-debug.apk` on your Android device.

## Build locally
Requires Android SDK Platform 35, Java 17, and Gradle 8.9:

```bash
gradle assembleDebug
```

The APK will be at `app/build/outputs/apk/debug/app-debug.apk`.
