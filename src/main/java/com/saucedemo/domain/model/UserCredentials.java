package com.saucedemo.domain.model;

import java.util.Objects;

/** Immutable username/password pair. The password is never printed by {@link #toString()}. */
public record UserCredentials(String username, String password) {

    public UserCredentials {
        Objects.requireNonNull(username, "username");
        Objects.requireNonNull(password, "password");
    }

    @Override
    public String toString() {
        return "UserCredentials[username=" + username + ", password=****]";
    }
}
