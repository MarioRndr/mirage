# Mirage TV Launcher

Prototype launcher for Android 9 (API 28+) / HiSilicon Hi3751V350.

## Build APK in GitHub Actions
1. Open **Actions** in this repository.
2. Select **Build Mirage TV APK**.
3. Click **Run workflow** on branch `main`.
4. When the run completes, download the `MirageTV-debug-apk` artifact.

## Important limitations
- DTV, ATV, HDMI 1, HDMI 2 and AV tiles are visual placeholders in prototype 0.1. They do not switch inputs yet.
- The proprietary HiSilicon input-switch activity/permission must be identified on the target TV before wiring these actions.
- The launcher does not request Accessibility permission and does not modify firmware.
- Keep the original launcher installed. Test Mirage TV as a normal app first; do not set it as the default home until input behavior and compatibility are validated.
