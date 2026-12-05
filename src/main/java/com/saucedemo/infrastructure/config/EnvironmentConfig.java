package com.saucedemo.infrastructure.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;
import java.util.Properties;

/**
 * Loads environment-specific configuration from {@code config/<env>.properties}
 * on the classpath. The environment is selected via {@code -Denv=...} and
 * defaults to {@value #DEFAULT_ENV}.
 *
 * <p>Lookup order for every key: JVM system property ({@code -Dbase.url=...}),
 * then the environment file. This lets CI override any value without new files.
 *
 * <p>Prefer the typed accessors on {@link TestEnvironment} in framework code.
 */
public final class EnvironmentConfig {

    private static final String ENV_SYSTEM_PROPERTY = "env";
    private static final String DEFAULT_ENV = "dev";
    private static final String CONFIG_RESOURCE_PATTERN = "config/%s.properties";

    private static final String ACTIVE_ENV = resolveEnv();
    private static final Properties PROPERTIES = loadProperties(ACTIVE_ENV);

    private EnvironmentConfig() {
    }

    /** Name of the active environment, e.g. {@code dev}. */
    public static String activeEnvironment() {
        return ACTIVE_ENV;
    }

    /** Returns the raw value for {@code key}, or {@code null} if not set. */
    public static String get(String key) {
        String override = System.getProperty(key);
        if (override != null && !override.isBlank()) {
            return override;
        }
        return PROPERTIES.getProperty(key);
    }

    /** Returns the value for {@code key}, throwing if missing or blank. */
    public static String required(String key) {
        String value = get(key);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException(
                    "Missing required config key '" + key + "' for environment '" + ACTIVE_ENV + "'");
        }
        return value.trim();
    }

    /** Returns the int value for {@code key}, falling back to {@code defaultValue} when missing or blank. */
    public static int getInt(String key, int defaultValue) {
        String value = get(key);
        if (value == null || value.isBlank()) {
            return defaultValue;
        }
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            throw new IllegalStateException(
                    "Invalid integer value for config key '" + key + "': " + value, e);
        }
    }

    private static String resolveEnv() {
        String env = System.getProperty(ENV_SYSTEM_PROPERTY);
        return (env == null || env.isBlank())
                ? DEFAULT_ENV
                : env.trim().toLowerCase(Locale.ROOT);
    }

    private static Properties loadProperties(String env) {
        String resourcePath = String.format(CONFIG_RESOURCE_PATTERN, env);
        ClassLoader classLoader = EnvironmentConfig.class.getClassLoader();
        try (InputStream inputStream = classLoader.getResourceAsStream(resourcePath)) {
            if (inputStream == null) {
                throw new IllegalStateException("Config file not found on classpath: " + resourcePath);
            }
            Properties properties = new Properties();
            properties.load(inputStream);
            return properties;
        } catch (IOException e) {
            throw new IllegalStateException("Unable to load config file: " + resourcePath, e);
        }
    }
}
