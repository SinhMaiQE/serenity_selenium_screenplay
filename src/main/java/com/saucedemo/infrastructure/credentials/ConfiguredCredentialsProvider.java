package com.saucedemo.infrastructure.credentials;

import com.saucedemo.domain.model.UserCredentials;
import com.saucedemo.domain.model.UserRole;
import com.saucedemo.domain.port.CredentialsProvider;
import com.saucedemo.infrastructure.config.EnvironmentConfig;

import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Resolves credentials for a {@link UserRole}, in order:
 * <ol>
 *     <li>OS environment variable {@code TEST_<ROLE>_USERNAME} / {@code TEST_<ROLE>_PASSWORD}</li>
 *     <li>config key {@code credentials.<role>.username} / {@code credentials.<role>.password}
 *         (which can itself be a {@code -D} system property)</li>
 * </ol>
 * Results are cached; the class is thread-safe for parallel scenarios.
 */
public final class ConfiguredCredentialsProvider implements CredentialsProvider {

    private static final ConfiguredCredentialsProvider INSTANCE = new ConfiguredCredentialsProvider();

    private final Map<UserRole, UserCredentials> cache = new ConcurrentHashMap<>();

    private ConfiguredCredentialsProvider() {
    }

    public static CredentialsProvider instance() {
        return INSTANCE;
    }

    @Override
    public UserCredentials credentialsFor(UserRole role) {
        return cache.computeIfAbsent(role, r -> new UserCredentials(
                resolve(r, "username"), resolve(r, "password")));
    }

    private static String resolve(UserRole role, String part) {
        String envKey = "TEST_" + role.name() + "_" + part.toUpperCase(Locale.ROOT);
        String fromEnv = System.getenv(envKey);
        if (fromEnv != null && !fromEnv.isBlank()) {
            return fromEnv;
        }
        String configKey = "credentials." + role.key() + "." + part;
        try {
            return EnvironmentConfig.required(configKey);
        } catch (IllegalStateException e) {
            throw new IllegalStateException(
                    "No " + part + " for role " + role + ": set env var " + envKey
                            + " or config key " + configKey, e);
        }
    }
}
