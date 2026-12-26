package org.glassfish.soteria.mechanisms.openid.config;

import jakarta.security.enterprise.authentication.mechanism.http.OpenIdAuthenticationMechanismDefinition;

import java.util.Map;

public class InMemoryOpenIdAuthenticationMechanismDefinitionRepository implements OpenIdAuthenticationMechanismDefinitionRepository, OpenIdAuthenticationMechanismDefinitionConsumer {

    protected Map<String, OpenIdAuthenticationMechanismDefinition> map;

    public InMemoryOpenIdAuthenticationMechanismDefinitionRepository(Map<String, OpenIdAuthenticationMechanismDefinition> map) {
        this.map = map;
    }

    @Override
    public void accept(Map<String, OpenIdAuthenticationMechanismDefinition> map) {
        this.map = map;
    }

    @Override
    public OpenIdAuthenticationMechanismDefinition apply(String id) {
        OpenIdAuthenticationMechanismDefinition retValue = null;
        if (map.containsKey(id)) {
            retValue = map.get(id);
        }
        return retValue;
    }
}
