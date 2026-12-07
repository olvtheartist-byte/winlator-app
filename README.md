<p align="center">
	<img src="logo.png" width="376" height="128" alt="Winlator Logo" />
</p>

# Winlator 845 Edition

A device-focused development fork of Winlator, targeting Android devices with Qualcomm Snapdragon 845 / Adreno 630 (including Samsung Galaxy S9+) while retaining the upstream Winlator architecture and third-party notices.

**Current status:** early development. The Android app is based on the upstream Winlator app source. Device-specific optimizations are being introduced incrementally and must pass Android build and runtime validation before being described as active.

## Target platform

- Android 10 (API 29) and newer devices supported by the inherited app baseline
- Qualcomm Snapdragon 845
- Qualcomm Adreno 630
- ARM64 userspace

## Development principles

- Preserve upstream license notices and third-party attributions.
- Prefer measurable optimizations over cosmetic “performance” switches.
- Keep experimental settings opt-in and clearly disclose when a control is not yet connected to the runtime.
- Never disable Android thermal management or platform safety protections.
- Keep compatibility and stability as selectable priorities; experimental settings may cause crashes or rendering issues.

## Build

The project uses the Gradle wrapper. A GitHub Actions workflow builds the debug APK on pushes to the development branch and uploads it as an artifact.

```sh
./gradlew --no-daemon assembleDebug
```

## Experimental risk settings

The separate **Configurações de risco** page includes one runtime-connected option: **Box64 DynaCache**. When enabled, the launcher sets `BOX64_DYNACACHE=1` and caps the persistent code cache at 512 MiB per container environment. It is disabled by default, preserving the inherited behavior, and can be turned off if a title behaves incorrectly. The Box64 0.4.4 usage documentation confirms these variables and the cache-size limit. The shader-cache, synchronization, and memory-policy switches remain informational placeholders and do not yet change runtime behavior.

## Upstream and credits

This project is a derivative development fork. The original Winlator project and all third-party components retain their respective licenses and attributions.

- Original app: https://github.com/brunodev85/winlator
- Wine: https://www.winehq.org/
- Box86 / Box64: https://github.com/ptitSeb
- Mesa (Turnip / Zink / VirGL): https://www.mesa3d.org
- DXVK: https://github.com/doitsujin/dxvk
- VKD3D: https://gitlab.winehq.org/wine/vkd3d
- CNC DDraw: https://github.com/FunkyFr3sh/cnc-ddraw
