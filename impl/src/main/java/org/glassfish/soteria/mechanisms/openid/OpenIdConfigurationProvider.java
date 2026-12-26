package org.glassfish.soteria.mechanisms.openid;

import jakarta.servlet.http.HttpServletRequest;
import org.glassfish.soteria.mechanisms.openid.domain.OpenIdConfiguration;

import java.util.function.Function;

@FunctionalInterface
public interface OpenIdConfigurationProvider extends Function<String, OpenIdConfiguration> {

    OpenIdConfiguration apply(String request);
}
