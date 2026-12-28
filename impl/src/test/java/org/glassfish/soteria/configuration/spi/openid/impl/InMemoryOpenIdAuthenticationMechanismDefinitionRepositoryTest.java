package org.glassfish.soteria.configuration.spi.openid.impl;

import jakarta.security.enterprise.authentication.mechanism.http.OpenIdAuthenticationMechanismDefinition;
import org.glassfish.soteria.configuration.spi.openid.OpenIdAuthenticationMechanismDefinitionMapper;
import org.glassfish.soteria.configuration.spi.openid.impl.domain.OpenIdConfigurationDefinition;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class InMemoryOpenIdAuthenticationMechanismDefinitionRepositoryTest {

    @Test
    void construct() {
        assertThrows(IllegalArgumentException.class, () -> new InMemoryOpenIdAuthenticationMechanismDefinitionRepository(null));
        OpenIdAuthenticationMechanismDefinitionMapper mock = mock(OpenIdAuthenticationMechanismDefinitionMapper.class);
        InMemoryOpenIdAuthenticationMechanismDefinitionRepository repository = new InMemoryOpenIdAuthenticationMechanismDefinitionRepository(mock);
        assertNotNull(repository);
        assertSame(repository.mapper, mock);
        assertNull(repository.map);
    }

    @Test
    void accept() {
        OpenIdAuthenticationMechanismDefinitionMapper mock = mock(OpenIdAuthenticationMechanismDefinitionMapper.class);
        InMemoryOpenIdAuthenticationMechanismDefinitionRepository repository = new InMemoryOpenIdAuthenticationMechanismDefinitionRepository(mock);
        Map<String, OpenIdAuthenticationMechanismDefinition> map = null;
        repository.accept(map);
        assertNull(repository.map);

        map = new HashMap<>();
        repository.accept(map);
        assertNull(repository.map);

        String providerId = "key";
        map.put(providerId, null);
        repository.accept(map);
        assertNull(repository.map);
        verify(mock, times(1)).apply(eq(null), eq(providerId));
        verify(mock, times(1)).apply(any(), any());

        OpenIdAuthenticationMechanismDefinition definition = mock(OpenIdAuthenticationMechanismDefinition.class);
        map.put(providerId, definition);
        repository.accept(map);
        assertNull(repository.map);
        verify(mock, times(1)).apply(eq(definition), eq(providerId));
        verify(mock, times(2)).apply(any(), any());

        OpenIdConfigurationDefinition result = mock(OpenIdConfigurationDefinition.class);
        when(mock.apply(definition, providerId)).thenReturn(result);
        repository.accept(map);
        assertNotNull(repository.map);
        verify(mock, times(2)).apply(eq(definition), eq(providerId));
        verify(mock, times(3)).apply(any(), any());
        assertSame(result, repository.map.get(providerId));

        map.clear();
        map.put(null, definition);
        when(mock.apply(definition, null)).thenReturn(result);
        repository.accept(map);
        assertNotNull(repository.map);
        verify(mock, times(1)).apply(eq(definition), eq(null));
        verify(mock, times(4)).apply(any(), any());
        assertSame(result, repository.map.get(null));
    }

    @Test
    void apply() {
        OpenIdAuthenticationMechanismDefinitionMapper mock = mock(OpenIdAuthenticationMechanismDefinitionMapper.class);
        InMemoryOpenIdAuthenticationMechanismDefinitionRepository repository = new InMemoryOpenIdAuthenticationMechanismDefinitionRepository(mock);
        assertNull(repository.map);

        assertThrows(IllegalStateException.class, () -> repository.apply(null));

        OpenIdConfigurationDefinition result = mock(OpenIdConfigurationDefinition.class);
        repository.add(null, result);
        assertNotNull(repository.map);
        verify(mock, times(0)).apply(any(), any());

        OpenIdConfigurationDefinition applied = repository.apply(null);
        assertSame(result, applied);

        applied = repository.apply("null");
        assertNull(applied);
    }

    @Test
    void add() {
        OpenIdAuthenticationMechanismDefinitionMapper mock = mock(OpenIdAuthenticationMechanismDefinitionMapper.class);
        InMemoryOpenIdAuthenticationMechanismDefinitionRepository repository = new InMemoryOpenIdAuthenticationMechanismDefinitionRepository(mock);
        assertNull(repository.map);

        boolean result = repository.add(null, null);
        assertFalse(result);
        assertNull(repository.map);

        String key = "provider";
        result = repository.add(key, null);
        assertFalse(result);
        assertNull(repository.map);

        OpenIdConfigurationDefinition config = mock(OpenIdConfigurationDefinition.class);
        result = repository.add(key, config);
        assertTrue(result);
        assertNotNull(repository.map);
        assertSame(config, repository.map.get(key));

        OpenIdConfigurationDefinition config2 = mock(OpenIdConfigurationDefinition.class);
        result = repository.add(key, config2);
        assertFalse(result);
        assertNotNull(repository.map);
        assertSame(config, repository.map.get(key));

        result = repository.add(null, config2);
        assertTrue(result);
        assertNotNull(repository.map);
        assertSame(config, repository.map.get(key));
        assertSame(config2, repository.map.get(null));
    }

    @Test
    void convertMap() {
        OpenIdAuthenticationMechanismDefinitionMapper mock = mock(OpenIdAuthenticationMechanismDefinitionMapper.class);
        InMemoryOpenIdAuthenticationMechanismDefinitionRepository repository = new InMemoryOpenIdAuthenticationMechanismDefinitionRepository(mock);
        assertNull(repository.map);

        Map<String, OpenIdAuthenticationMechanismDefinition> map = null;
        Map<String, OpenIdConfigurationDefinition> result = repository.convertMap(map);
        assertNull(result);
        verify(mock, times(0)).apply(any(), any());

        map = new HashMap<>();
        result = repository.convertMap(map);
        assertNull(result);
        verify(mock, times(0)).apply(any(), any());

        String providerId = "key";
        map.put(providerId, null);
        result = repository.convertMap(map);
        assertNull(result);
        verify(mock, times(1)).apply(eq(null), eq(providerId));
        verify(mock, times(1)).apply(any(), any());

        OpenIdAuthenticationMechanismDefinition definition = mock(OpenIdAuthenticationMechanismDefinition.class);
        map.put(providerId, definition);
        result = repository.convertMap(map);
        assertNull(result);
        verify(mock, times(1)).apply(eq(definition), eq(providerId));
        verify(mock, times(2)).apply(any(), any());

        OpenIdConfigurationDefinition converted = mock(OpenIdConfigurationDefinition.class);
        when(mock.apply(definition, providerId)).thenReturn(converted);

        result = repository.convertMap(map);
        assertNotNull(result);
        assertSame(converted, result.get(providerId));
        verify(mock, times(2)).apply(eq(definition), eq(providerId));
        verify(mock, times(3)).apply(any(), any());

        map.clear();
        map.put(null, definition);
        when(mock.apply(definition, null)).thenReturn(converted);
        result = repository.convertMap(map);
        assertNotNull(result);
        assertSame(converted, result.get(null));
        verify(mock, times(1)).apply(eq(definition), eq(null));
        verify(mock, times(4)).apply(any(), any());
    }
}