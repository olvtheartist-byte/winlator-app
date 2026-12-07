package com.winlator.core;

import com.winlator.container.Container;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class ExperimentalRuntimeConfigTest {
    @Test
    public void containerDefaultsKeepMesaCacheAndAvoidUnknownTurnipFlag() {
        assertTrue(Container.DEFAULT_ENV_VARS.contains("MESA_SHADER_CACHE_DISABLE=false"));
        assertTrue(Container.DEFAULT_ENV_VARS.contains("MESA_SHADER_CACHE_MAX_SIZE=512MB"));
        assertFalse(Container.DEFAULT_ENV_VARS.contains("TU_DEBUG=noconform"));
    }

    @Test
    public void box64DynacacheIsDisabledByDefault() {
        EnvVars envVars = new EnvVars();
        ExperimentalRuntimeConfig.applyBox64DynaCache(envVars, false);

        assertEquals("0", envVars.get("BOX64_DYNACACHE"));
        assertEquals("", envVars.get("BOX64_DYNACACHE_LIMIT"));
    }

    @Test
    public void box64DynacacheUsesBoundedPersistentCacheWhenEnabled() {
        EnvVars envVars = new EnvVars();
        ExperimentalRuntimeConfig.applyBox64DynaCache(envVars, true);

        assertEquals("1", envVars.get("BOX64_DYNACACHE"));
        assertEquals("512", envVars.get("BOX64_DYNACACHE_LIMIT"));
    }

    @Test
    public void mesaShaderCachePreservesDefaultsWhenDisabled() {
        EnvVars envVars = new EnvVars("MESA_SHADER_CACHE_DISABLE=false MESA_SHADER_CACHE_MAX_SIZE=512MB");
        ExperimentalRuntimeConfig.applyMesaShaderCache(envVars, false);

        assertEquals("false", envVars.get("MESA_SHADER_CACHE_DISABLE"));
        assertEquals("512MB", envVars.get("MESA_SHADER_CACHE_MAX_SIZE"));
    }

    @Test
    public void mesaShaderCacheCanBeEnabledWithOneGiBCap() {
        EnvVars envVars = new EnvVars("MESA_SHADER_CACHE_DISABLE=true MESA_SHADER_CACHE_MAX_SIZE=512MB");
        ExperimentalRuntimeConfig.applyMesaShaderCache(envVars, true);

        assertEquals("false", envVars.get("MESA_SHADER_CACHE_DISABLE"));
        assertEquals("1G", envVars.get("MESA_SHADER_CACHE_MAX_SIZE"));
    }
}
