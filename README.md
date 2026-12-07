<p align="center">
	<img src="logo.png" width="376" height="128" alt="Winlator Logo" />
</p>

# Winlator 845 Edition

A device-focused development fork of Winlator, targeting Android devices with Qualcomm Snapdragon 845 / Adreno 630 (including Samsung Galaxy S9+) while retaining the upstream Winlator architecture and third-party notices.

**Current status:** development build. JVM tests and the debug APK build have passed in CI for the current application revision. Android lint and APK-output verification are also included in the CI pipeline. Real-device behavior and game performance have not yet been validated; those checks are intentionally left for testing on the target phone.

## Target platform

- Android 10 (API 29) and newer devices supported by the inherited app baseline
- Qualcomm Snapdragon 845
- Qualcomm Adreno 630
- ARM64 userspace

The app intentionally retains Android target SDK 28 because the inherited Winlator container filesystem depends on the legacy external-storage access model. This fork is distributed as a sideloaded APK, not through Google Play. Do not raise the target SDK without first migrating and validating the container storage implementation.

## Development principles

- Preserve upstream license notices and third-party attributions.
- Prefer measurable optimizations over cosmetic “performance” switches.
- Avoid shipping Turnip debug flags that are not recognized by the Adreno 630 driver build.
- Keep experimental settings opt-in and clearly disclose when a control is not yet connected to the runtime.
- Never disable Android thermal management or platform safety protections.
- Keep compatibility and stability as selectable priorities; experimental settings may cause crashes or rendering issues.

## Build

The project uses the Gradle wrapper. The fork uses the distinct Android application ID `com.winlator.edition845` so it can be installed alongside the original Winlator without replacing its data. GitHub Actions runs JVM unit tests, Android lint, builds the debug APK, verifies that the APK exists, and uploads it as an artifact.

```sh
./gradlew --no-daemon testDebugUnitTest lintDebug assembleDebug
```

To obtain the latest APK, open the repository's **Actions** tab, select the successful **Android build** run for the `winlator-845-edition` branch, and download the `winlator-845-debug` artifact.

## Experimental risk settings

The separate **Configurações de risco** page includes two runtime-connected options. **Box64 DynaCache** enables Box64's persistent dynamic-recompiler cache with a 512 MiB cache-folder limit; it is off by default. **Mesa shader cache** raises the Winlator container default of 512 MiB to 1 GiB and explicitly enables the on-disk cache; it is also off by default. The Mesa option can reuse previously compiled shaders in later runs when a Mesa driver is active, but cannot remove first-run shader compilation stutter. Both options are opt-in and can be disabled if a game behaves incorrectly. Only runtime-connected options are shown; unfinished synchronization and memory controls are intentionally omitted rather than presented as working settings.

## Upstream and credits

This project is a derivative development fork. The original Winlator project and all third-party components retain their respective licenses and attributions.

- Original app: https://github.com/brunodev85/winlator
- Wine: https://www.winehq.org/
- Box86 / Box64: https://github.com/ptitSeb
- Mesa (Turnip / Zink / VirGL): https://www.mesa3d.org
- DXVK: https://github.com/doitsujin/dxvk
- VKD3D: https://gitlab.winehq.org/wine/vkd3d
- CNC DDraw: https://github.com/FunkyFr3sh/cnc-ddraw
