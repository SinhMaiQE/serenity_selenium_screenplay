package com.saucedemo.domain.model;

import java.util.Arrays;
import java.util.Locale;
import java.util.stream.Collectors;

/**
 * Test users known to the system under test.
 *
 * <p>Pure domain type: it knows nothing about where credentials are stored.
 * Resolving a role to {@link UserCredentials} is the job of a
 * {@link com.saucedemo.domain.port.CredentialsProvider}.
 */
public enum UserRole {

    STANDARD,
    LOCKED_OUT,
    PROBLEM,
    PERFORMANCE_GLITCH,
    INVALID;

    /** Parses a role name from feature files (case-insensitive, accepts spaces or dashes). */
    public static UserRole from(String value) {
        String normalized = value == null
                ? ""
                : value.trim().replace('-', '_').replace(' ', '_').toUpperCase(Locale.ROOT);
        try {
            return UserRole.valueOf(normalized);
        } catch (IllegalArgumentException ex) {
            String allowed = Arrays.stream(values()).map(Enum::name).collect(Collectors.joining(", "));
            throw new IllegalArgumentException(
                    "Invalid user role '" + value + "'. Supported roles: " + allowed, ex);
        }
    }

    /** Key used by configuration sources, e.g. {@code locked_out}. */
    public String key() {
        return name().toLowerCase(Locale.ROOT);
    }
}
