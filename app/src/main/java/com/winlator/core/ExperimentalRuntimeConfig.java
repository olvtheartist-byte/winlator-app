package com.winlator.core;

/**
 * Applies opt-in cache settings to the environment passed to Box64/Wine.
 * Kept independent of Android preferences so the actual runtime values can
 * be covered by local JVM unit tests.
 */
public abstract class ExperimentalRuntimeConfig {
    public static final int BOX64_DYNACACHE_LIMIT_MIB = 512;

    public static void applyBox64DynaCache(EnvVars envVars, boolean limited) {
        if (limited) {
            envVars.put("BOX64_DYNACACHE", "1");
            envVars.put("BOX64_DYNACACHE_LIMIT", BOX64_DYNACACHE_LIMIT_MIB);
        }
        else {
            // Box64 0.4.4 already enables DynaCache by default (2 GiB limit).
            // Leave the variables unset so the upstream default remains intact.
            envVars.remove("BOX64_DYNACACHE");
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
