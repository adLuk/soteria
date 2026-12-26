package org.glassfish.soteria.mechanisms.openid.config;

import jakarta.security.enterprise.authentication.mechanism.http.OpenIdAuthenticationMechanismDefinition;

import java.util.Map;
import java.util.function.Consumer;

public interface OpenIdAuthenticationMechanismDefinitionConsumer extends Consumer<Map<String, OpenIdAuthenticationMechanismDefinition>> {

}
