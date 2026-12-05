package com.saucedemo.infrastructure.config;

/**
 * Typed, intention-revealing view over {@link EnvironmentConfig}. All config
 * keys are named in this one class, so the rest of the code never sees raw strings.
 */
public final class TestEnvironment {

    private static final int DEFAULT_TIMEOUT_SECONDS = 10;

    private TestEnvironment() {
    }

    public static String baseUrl() {
        return EnvironmentConfig.required("base.url");
    }

    /** Max seconds for explicit UI waits. */
    public static int timeoutSeconds() {
        return EnvironmentConfig.getInt("timeout", DEFAULT_TIMEOUT_SECONDS);
    }

    /** Browser title expected once a user is signed in. */
    public static String expectedTitle() {
        return EnvironmentConfig.required("expected.title");
    }

    /** URL path of the landing page after a successful login. */
    public static String expectedLandingPath() {
        return EnvironmentConfig.required("expected.path");
    }
}
