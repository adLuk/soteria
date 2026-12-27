package org.glassfish.soteria.configuration.spi.openid;

import jakarta.security.enterprise.authentication.mechanism.http.OpenIdAuthenticationMechanismDefinition;
import org.glassfish.soteria.configuration.spi.openid.impl.domain.OpenIdConfigurationDefinition;

import java.util.function.BiFunction;

@FunctionalInterface
public interface OpenIdAuthenticationMechanismDefinitionMapper extends BiFunction<OpenIdAuthenticationMechanismDefinition, String, OpenIdConfigurationDefinition> {
}
