package com.winlator.core;

/**
 * Applies opt-in cache settings to the environment passed to Box64/Wine.
 * Kept independent of Android preferences so the actual runtime values can
 * be covered by local JVM unit tests.
 */
public abstract class ExperimentalRuntimeConfig {
    public static final int BOX64_DYNACACHE_LIMIT_MIB = 512;

    public static void applyBox64DynaCache(EnvVars envVars, boolean enabled) {
        envVars.put("BOX64_DYNACACHE", enabled ? "1" : "0");
        if (enabled) {
            envVars.put("BOX64_DYNACACHE_LIMIT", BOX64_DYNACACHE_LIMIT_MIB);
        }
        else {
            envVars.remove("BOX64_DYNACACHE_LIMIT");
        }
    }

    public static void applyMesaShaderCache(EnvVars envVars, boolean expanded) {
        if (expanded) {
            envVars.put("MESA_SHADER_CACHE_DISABLE", "false");
            envVars.put("MESA_SHADER_CACHE_MAX_SIZE", "1G");
        }
    }
}
