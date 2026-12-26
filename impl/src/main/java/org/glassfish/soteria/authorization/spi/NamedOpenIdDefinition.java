package org.glassfish.soteria.authorization.spi;

import jakarta.security.enterprise.authentication.mechanism.http.OpenIdAuthenticationMechanismDefinition;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Defines a named OpenID authentication mechanism.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target({})
public @interface NamedOpenIdDefinition {
    /**
     * Unique provider identifier (e.g. "google", "github", "microsoft").
     */
    String name();

    /**
     * Standard Jakarta Security provider definition.
     */
    OpenIdAuthenticationMechanismDefinition definition();
}
