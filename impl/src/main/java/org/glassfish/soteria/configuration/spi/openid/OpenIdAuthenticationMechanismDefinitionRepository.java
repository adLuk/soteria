package org.glassfish.soteria.configuration.spi.openid;

import org.glassfish.soteria.configuration.spi.openid.impl.domain.OpenIdConfigurationDefinition;

import java.util.function.Function;

public interface OpenIdAuthenticationMechanismDefinitionRepository extends Function<String, OpenIdConfigurationDefinition> {
}
