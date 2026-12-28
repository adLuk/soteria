package org.glassfish.soteria.configuration.spi.openid;

import jakarta.security.enterprise.authentication.mechanism.http.OpenIdAuthenticationMechanismDefinition;

import java.util.Map;
import java.util.function.Consumer;

/**
 * Consumer of OpenID authentication mechanism definitions configurations provided as annotations and discovered
 * during application startup bean scanning.
 */
public interface OpenIdAuthenticationMechanismDefinitionConsumer extends Consumer<Map<String, OpenIdAuthenticationMechanismDefinition>> {
    /**
     * Accepts OpenID authentication mechanism definitions configurations provided as annotations and discovered
     * during application startup bean scanning.
     *
     * @param map the input configuration map.
     */
    @Override
    void accept(Map<String, OpenIdAuthenticationMechanismDefinition> map);
}
