package org.glassfish.soteria.mechanisms.openid.config;

import jakarta.security.enterprise.authentication.mechanism.http.OpenIdAuthenticationMechanismDefinition;

import java.util.function.Function;

public interface OpenIdAuthenticationMechanismDefinitionRepository extends Function<String, OpenIdAuthenticationMechanismDefinition> {
}
