package org.glassfish.soteria.configuration.spi.openid.impl;

import jakarta.inject.Inject;
import jakarta.security.enterprise.authentication.mechanism.http.OpenIdAuthenticationMechanismDefinition;
import org.glassfish.soteria.configuration.spi.openid.OpenIdAuthenticationMechanismDefinitionConsumer;
import org.glassfish.soteria.configuration.spi.openid.OpenIdAuthenticationMechanismDefinitionMapper;
import org.glassfish.soteria.configuration.spi.openid.OpenIdAuthenticationMechanismDefinitionRepository;
import org.glassfish.soteria.configuration.spi.openid.impl.domain.OpenIdConfigurationDefinition;

import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * In-memory implementation of {@link OpenIdAuthenticationMechanismDefinitionRepository}. Used as default implementation
 * in case when no other instance of configuration repository is available during application startup bean scanning.
 */
public class InMemoryOpenIdAuthenticationMechanismDefinitionRepository
        implements OpenIdAuthenticationMechanismDefinitionRepository, OpenIdAuthenticationMechanismDefinitionConsumer {
    /**
     * Logger for this repository class.
     */
    protected static final Logger LOGGER = Logger.getLogger(InMemoryOpenIdAuthenticationMechanismDefinitionRepository.class.getName());

    /**
     * Map of OpenID configuration definitions, where key is the OpenID provider URL.
     */
    protected Map<String, OpenIdConfigurationDefinition> map;
    /**
     * OpenID authentication mechanism definition mapper.
     */
    protected OpenIdAuthenticationMechanismDefinitionMapper mapper;

    /**
     * Creates new instance of {@link InMemoryOpenIdAuthenticationMechanismDefinitionRepository}.
     *
     * @param mapper OpenID authentication mechanism definition mapper.
     * @throws IllegalArgumentException if mapper is null.
     */
    @Inject
    public InMemoryOpenIdAuthenticationMechanismDefinitionRepository(
            OpenIdAuthenticationMechanismDefinitionMapper mapper
    ) throws IllegalArgumentException {
        if (mapper == null) {
            throw new IllegalArgumentException("mapper cannot be null");
        }
        this.mapper = mapper;
        LOGGER.log(Level.FINE, "In memory OpenID repository created with {0} mapper instance", mapper);
    }

    /**
     * Accepts OpenID authentication mechanism definitions configurations provided as annotations and discovered
     * during application startup bean scanning.
     *
     * @param map the input configuration map.
     */
    @Override
    public void accept(Map<String, OpenIdAuthenticationMechanismDefinition> map) {
        this.map = convertMap(map);
        LOGGER.log(Level.FINE, "Accepted configuration map: {0} and processed to {1}",
                new Object[]{map, this.map});
    }

    /**
     * Applies OpenID authentication mechanism definition configuration to the repository.
     *
     * @param id the function argument
     * @return the OpenID configuration definition
     * @throws IllegalStateException if the repository has not been initialized
     */
    @Override
    public OpenIdConfigurationDefinition apply(String id) throws IllegalStateException {
        if (map == null) {
            throw new IllegalStateException("Repository has not been initialized!");
        }
        OpenIdConfigurationDefinition retValue = null;
        if (map.containsKey(id)) {
            retValue = map.get(id);
        }
        LOGGER.log(Level.FINE, "Search for provider configuration with id: {0} produced: {1}",
                new Object[]{id, retValue});
        return retValue;
    }

    /**
     * Applies OpenID authentication mechanism definition configuration to the repository.
     *
     * @param id         the function argument, can be null.
     * @param definition the OpenID configuration definition, must not be null.
     * @return true if the definition was added, false otherwise
     */
    public boolean add(String id, OpenIdConfigurationDefinition definition) {
        boolean retValue = false;
        if (definition != null) {
            if (map == null) {
                map = new HashMap<>();
                map.put(id, definition);
                retValue = true;
            } else if (!map.containsKey(id)) {
                map.put(id, definition);
                retValue = true;
            }
        }
        LOGGER.log(Level.FINE, "Attempt to add provider with id: {0} and configuration {1} ended with result: {2}",
                new Object[]{id, definition, retValue});
        return retValue;
    }

    /**
     * Converts the input configuration map to the repository map.
     *
     * @param map the input configuration map.
     * @return the repository map.
     */
    protected Map<String, OpenIdConfigurationDefinition> convertMap(
            Map<String, OpenIdAuthenticationMechanismDefinition> map
    ) {
        Map<String, OpenIdConfigurationDefinition> retValue = null;
        if (map != null && !map.isEmpty()) {
            retValue = new HashMap<>();
            for (Map.Entry<String, OpenIdAuthenticationMechanismDefinition> definition : map.entrySet()) {
                OpenIdConfigurationDefinition configurationDefinition = mapper.apply(definition.getValue(),
                        definition.getKey());
                if (configurationDefinition != null) {
                    LOGGER.log(Level.FINER, "Conversion of provider configuration with id: {0} and " +
                                    "configuration {1} result in {2}",
                            new Object[]{definition.getKey(), definition.getValue(), configurationDefinition});
                    retValue.put(definition.getKey(), configurationDefinition);
                } else {
                    LOGGER.log(Level.FINER, "Conversion of provider configuration with id: {0} and " +
                                    "configuration {1} failed",
                            new Object[]{definition.getKey(), definition.getValue()});
                }
            }
            if (retValue.isEmpty()) {
                LOGGER.log(Level.FINER, "Conversion of provider configuration map: {0} no valid configuration",
                        map);
                retValue = null;
            }
        }
        LOGGER.log(Level.FINE, "Conversion of provider configuration map: {0} produced: {1}",
                new Object[]{map, retValue});
        return retValue;
    }
}
