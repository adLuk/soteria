package org.glassfish.soteria.mechanisms.openid;

import jakarta.servlet.http.HttpServletRequest;

import java.util.function.Function;

@FunctionalInterface
public interface OpenIdProviderIdExtractor extends Function<HttpServletRequest, String> {
}
