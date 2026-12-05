package io.nekohasekai.sfa;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public final class ReleaseIdentityTest {
    @Test
    public void compileValidationUsesExactReleaseIdentity() {
        assertEquals("io.nekohasekai.sfa", BuildConfig.APPLICATION_ID);
        assertTrue(BuildConfig.VERSION_CODE > 0);
        if ("true".equals(System.getenv("CUSTOM_ANDROID_COMPILE_CHECK"))) {
            String versionName = System.getenv("CUSTOM_COMPILE_VERSION_NAME");
            String versionCode = System.getenv("CUSTOM_COMPILE_VERSION_CODE");
            assertNotNull(versionName);
            assertNotNull(versionCode);
            assertEquals(versionName, BuildConfig.VERSION_NAME);
            assertEquals(Integer.parseInt(versionCode), BuildConfig.VERSION_CODE);
            assertEquals("release", BuildConfig.BUILD_TYPE);
            assertFalse(BuildConfig.DEBUG);
            assertTrue(BuildConfig.CUSTOM_RELEASE);
        }
    }
}
