package org.glassfish.soteria.configuration.spi.openid.impl;

import jakarta.security.enterprise.authentication.mechanism.http.OpenIdAuthenticationMechanismDefinition;
import org.glassfish.soteria.configuration.spi.openid.OpenIdAuthenticationMechanismDefinitionConsumer;
import org.glassfish.soteria.configuration.spi.openid.OpenIdAuthenticationMechanismDefinitionMapper;
import org.glassfish.soteria.configuration.spi.openid.OpenIdAuthenticationMechanismDefinitionRepository;
import org.glassfish.soteria.configuration.spi.openid.impl.domain.OpenIdConfigurationDefinition;

import java.util.HashMap;
import java.util.Map;

public class InMemoryOpenIdAuthenticationMechanismDefinitionRepository implements OpenIdAuthenticationMechanismDefinitionRepository, OpenIdAuthenticationMechanismDefinitionConsumer {

    protected Map<String, OpenIdConfigurationDefinition> map;

    protected OpenIdAuthenticationMechanismDefinitionMapper mapper;

    public InMemoryOpenIdAuthenticationMechanismDefinitionRepository(
            OpenIdAuthenticationMechanismDefinitionMapper mapper,
            Map<String, OpenIdAuthenticationMechanismDefinition> map
    ) {
        if (mapper == null) {
            throw new IllegalArgumentException("mapper cannot be null");
        }
        this.mapper = mapper;
        this.map = convertMap(map);
    }

    @Override
    public void accept(Map<String, OpenIdAuthenticationMechanismDefinition> map) {
        this.map = convertMap(map);
    }

    @Override
    public OpenIdConfigurationDefinition apply(String id) {
        OpenIdConfigurationDefinition retValue = null;
        if (map.containsKey(id)) {
            retValue = map.get(id);
        }
        return retValue;
    }

    protected Map<String, OpenIdConfigurationDefinition> convertMap(
            Map<String, OpenIdAuthenticationMechanismDefinition> map
    ) {
        Map<String, OpenIdConfigurationDefinition> retValue = null;
        if (map != null) {
            retValue = new HashMap<>();
            for (Map.Entry<String, OpenIdAuthenticationMechanismDefinition> definition : map.entrySet()) {
                OpenIdConfigurationDefinition configurationDefinition = mapper.apply(definition.getValue(), definition.getKey());
                retValue.put(definition.getKey(), configurationDefinition);
            }
        }
        return retValue;
    }
}
