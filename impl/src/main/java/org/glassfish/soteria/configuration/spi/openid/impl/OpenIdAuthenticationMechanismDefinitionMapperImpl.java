package org.glassfish.soteria.configuration.spi.openid.impl;

import jakarta.security.enterprise.authentication.mechanism.http.OpenIdAuthenticationMechanismDefinition;
import jakarta.security.enterprise.authentication.mechanism.http.openid.ClaimsDefinition;
import jakarta.security.enterprise.authentication.mechanism.http.openid.LogoutDefinition;
import jakarta.security.enterprise.authentication.mechanism.http.openid.OpenIdProviderMetadata;
import org.glassfish.soteria.configuration.spi.openid.impl.domain.OpenIdClaimsDefinitionConfiguration;
import org.glassfish.soteria.configuration.spi.openid.impl.domain.OpenIdConfigurationDefinition;
import org.glassfish.soteria.configuration.spi.openid.impl.domain.OpenIdLogoutDefinition;
import org.glassfish.soteria.configuration.spi.openid.impl.domain.OpenIdProviderMetadataConfiguration;
import org.glassfish.soteria.configuration.spi.openid.OpenIdAuthenticationMechanismDefinitionMapper;

public class OpenIdAuthenticationMechanismDefinitionMapperImpl implements OpenIdAuthenticationMechanismDefinitionMapper {

    @Override
    public OpenIdConfigurationDefinition apply(OpenIdAuthenticationMechanismDefinition definition, String providerId) {
        OpenIdConfigurationDefinition retValue = null;
        if (definition != null) {
            retValue = new OpenIdConfigurationDefinition();
            retValue.setProviderId(providerId);
            retValue.setProviderURI(definition.providerURI());
            retValue.setProviderMetadata(this.map(definition.providerMetadata()));

            retValue.setClientId(definition.clientId());
            retValue.setClientSecret(definition.clientSecret());

            retValue.setClaims(this.map(definition.claimsDefinition()));
            retValue.setLogout(this.map(definition.logout()));

            retValue.setRedirectURI(definition.redirectURI());
            retValue.setRedirectToOriginalResource(definition.redirectToOriginalResource());
            retValue.setRedirectToOriginalResourceExpression(definition.redirectToOriginalResourceExpression());

            retValue.setScopes(definition.scope());
            retValue.setScopeExpression(definition.scopeExpression());

            retValue.setResponseType(definition.responseType());
            retValue.setResponseMode(definition.responseMode());
            retValue.setPrompt(definition.prompt());
            retValue.setPromptExpression(definition.promptExpression());

            retValue.setDisplay(definition.display());
            retValue.setDisplayExpression(definition.displayExpression());

            retValue.setUseNonce(definition.useNonce());
            retValue.setUseNonceExpression(definition.useNonceExpression());
            retValue.setUseSession(definition.useSession());
            retValue.setUseSessionExpression(definition.useSessionExpression());

            retValue.setExtraParams(definition.extraParameters());
            retValue.setExtraParamsExpression(definition.extraParametersExpression());

            retValue.setJwksConnectionTimeout(definition.jwksConnectTimeout());
            retValue.setJwksConnectionTimeoutExpression(definition.jwksConnectTimeoutExpression());

            retValue.setJwksReadTimeout(definition.jwksReadTimeout());
            retValue.setJwksReadTimeoutExpression(definition.jwksReadTimeoutExpression());

            retValue.setTokenAutoRefresh(definition.tokenAutoRefresh());
            retValue.setTokenAutoRefreshExpression(definition.tokenAutoRefreshExpression());
            retValue.setTokenMinValidity(definition.tokenMinValidity());
            retValue.setTokenMinValidityExpression(definition.tokenMinValidityExpression());

            retValue.setQualifiers(definition.qualifiers());
        }
        return retValue;
    }

    protected OpenIdProviderMetadataConfiguration map(OpenIdProviderMetadata definition) {
        OpenIdProviderMetadataConfiguration retValue = null;
        if (definition != null) {
            retValue = new OpenIdProviderMetadataConfiguration();
            retValue.setAuthorizationEndpoint(definition.authorizationEndpoint());
            retValue.setTokenEndpoint(definition.tokenEndpoint());
            retValue.setUserinfoEndpoint(definition.userinfoEndpoint());
            retValue.setEndSessionEndpoint(definition.endSessionEndpoint());
            retValue.setJwksUri(definition.jwksURI());
            retValue.setIssuer(definition.issuer());
            retValue.setSubjectTypeSupported(definition.subjectTypeSupported());
            retValue.setIdTokenSigningAlgorithmsSupported(definition.idTokenSigningAlgorithmsSupported());
            retValue.setResponseTypeSupported(definition.responseTypeSupported());
        }
        return retValue;
    }

    protected OpenIdClaimsDefinitionConfiguration map(ClaimsDefinition definition) {
        OpenIdClaimsDefinitionConfiguration retValue = null;
        if (definition != null) {
            retValue = new OpenIdClaimsDefinitionConfiguration();
            retValue.setCallerGroupsClaim(definition.callerGroupsClaim());
            retValue.setCallerNameClaim(definition.callerNameClaim());
        }
        return retValue;
    }

    protected OpenIdLogoutDefinition map(LogoutDefinition definition) {
        OpenIdLogoutDefinition retValue = null;
        if (definition != null) {
            retValue = new OpenIdLogoutDefinition();
            retValue.setNotifyProvider(definition.notifyProvider());
            retValue.setNotifyProviderExpression(definition.notifyProviderExpression());
            retValue.setRedirectURI(definition.redirectURI());
            retValue.setAccessTokenExpiry(definition.accessTokenExpiry());
            retValue.setAccessTokenExpiryExpression(definition.accessTokenExpiryExpression());
            retValue.setIdentityTokenExpiry(definition.identityTokenExpiry());
            retValue.setIdentityTokenExpiryExpression(definition.identityTokenExpiryExpression());
        }
        return retValue;
    }
}
