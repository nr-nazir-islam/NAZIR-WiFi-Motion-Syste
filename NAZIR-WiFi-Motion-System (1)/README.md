# NAZIR Wi-Fi Motion System — Rootless 3D CSI

Android prototype for **raw Wi-Fi CSI-only** sensing experiments and a 3D room-view UI.

## Important limitation
Stock Android does not provide a universal public API for raw Wi-Fi CSI. This project does **not** read RSSI, scan-result signal levels, or substitute RSSI for CSI. On an unsupported phone it clearly reports `CSI NOT AVAILABLE`.

A real capture backend must be implemented for a specific chipset/vendor driver that exposes raw CSI to a non-root app. Rootless CSI access is not guaranteed on all Android phones. Vivo Y21 / V2111 compatibility is currently unverified.

Wi-Fi + hotspot concurrency is controlled by device firmware/hardware; this app does not bypass those restrictions.

## Included
- Native Kotlin Android app; no root permission requested.
- Device and Android-version diagnostics.
- Explicit CSI capability status (no fabricated CSI samples).
- 3D-style room wireframe preview. It is a visualization placeholder, **not** measured human position.
- No RSSI fallback.
- GitHub Actions APK build workflow.

## Build
Open in Android Studio with JDK 17 and Android SDK 35, or push to GitHub and run **Build Android APK** under Actions.

The generated debug APK is at `app/build/outputs/apk/debug/app-debug.apk`.
