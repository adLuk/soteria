package org.glassfish.soteria.authorization.spi;


/**
 * Multi OpenID authentication mechanism definition.`
 */
public @interface MultiOpenIdAuthenticationMechanismDefinition {
    /**
     * Array of named OpenID authentication configurations.
     */
    NamedOpenIdDefinition[] value();

    /**
     * Default provider name (if none is specified in the request).
     * If left empty, the first one in the list will be used or a selection will be shown.
     */
    String defaultProvider() default "";

    /**
     * Name of HTTP query parameter or header for selecting provider during login
     * (e.g. /login?provider=google).
     */
    String providerParamName() default "provider";
}
