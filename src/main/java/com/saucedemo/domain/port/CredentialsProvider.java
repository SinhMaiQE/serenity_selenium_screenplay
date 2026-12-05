package com.saucedemo.domain.port;

import com.saucedemo.domain.model.UserCredentials;
import com.saucedemo.domain.model.UserRole;

/**
 * Port for looking up credentials. Implementations live in the infrastructure
 * layer (env vars, config files, a vault...), so the rest of the framework
 * does not depend on where secrets come from.
 */
@FunctionalInterface
public interface CredentialsProvider {

    UserCredentials credentialsFor(UserRole role);
}
