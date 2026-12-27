package org.glassfish.soteria.configuration.spi.openid.impl.domain;

import jakarta.security.enterprise.authentication.mechanism.http.openid.DisplayType;
import jakarta.security.enterprise.authentication.mechanism.http.openid.PromptType;

import java.util.Arrays;
import java.util.Objects;

public class OpenIdConfigurationDefinition {

    protected String providerId;

    protected String providerURI;

    protected OpenIdProviderMetadataConfiguration providerMetadata;

    protected String clientId;

    protected String clientSecret;

    protected OpenIdClaimsDefinitionConfiguration claims;

    protected OpenIdLogoutDefinition logout;

    protected String redirectURI;

    protected boolean redirectToOriginalResource;

    protected String redirectToOriginalResourceExpression;

    protected String[] scopes;

    protected String scopeExpression;

    protected String responseType;

    protected String responseMode;

    protected PromptType[] prompt;

    protected String promptExpression;

    protected DisplayType display;

    protected String displayExpression;

    protected boolean useNonce;

    protected String useNonceExpression;

    protected boolean useSession;

    protected String useSessionExpression;

    protected String[] extraParams;

    protected String extraParamsExpression;

    protected int jwksConnectionTimeout;

    protected String jwksConnectionTimeoutExpression;

    protected int jwksReadTimeout;

    protected String jwksReadTimeoutExpression;

    protected boolean tokenAutoRefresh;

    protected String tokenAutoRefreshExpression;

    protected int tokenMinValidity;

    protected String tokenMinValidityExpression;

    protected Class<?>[] qualifiers;

    public OpenIdConfigurationDefinition() {
    }

    public OpenIdConfigurationDefinition(
            String providerId,String providerURI, OpenIdProviderMetadataConfiguration providerMetadata, String clientId,
            String clientSecret, OpenIdClaimsDefinitionConfiguration claims, OpenIdLogoutDefinition logout,
            String redirectURI, boolean redirectToOriginalResource, String redirectToOriginalResourceExpression,
            String[] scopes, String scopeExpression, String responseType, String responseMode, PromptType[] prompt,
            String promptExpression, DisplayType display, String displayExpression, boolean useNonce,
            String useNonceExpression, boolean useSession, String useSessionExpression, String[] extraParams,
            String extraParamsExpression, int jwksConnectionTimeout, String jwksConnectionTimeoutExpression,
            int jwksReadTimeout, String jwksReadTimeoutExpression, boolean tokenAutoRefresh,
            String tokenAutoRefreshExpression, int tokenMinValidity, String tokenMinValidityExpression,
            Class<?>[] qualifiers
    ) {
        this.providerId = providerId;
        this.providerURI = providerURI;
        this.providerMetadata = providerMetadata;
        this.clientId = clientId;
        this.clientSecret = clientSecret;
        this.claims = claims;
        this.logout = logout;
        this.redirectURI = redirectURI;
        this.redirectToOriginalResource = redirectToOriginalResource;
        this.redirectToOriginalResourceExpression = redirectToOriginalResourceExpression;
        this.scopes = scopes;
        this.scopeExpression = scopeExpression;
        this.responseType = responseType;
        this.responseMode = responseMode;
        this.prompt = prompt;
        this.promptExpression = promptExpression;
        this.display = display;
        this.displayExpression = displayExpression;
        this.useNonce = useNonce;
        this.useNonceExpression = useNonceExpression;
        this.useSession = useSession;
        this.useSessionExpression = useSessionExpression;
        this.extraParams = extraParams;
        this.extraParamsExpression = extraParamsExpression;
        this.jwksConnectionTimeout = jwksConnectionTimeout;
        this.jwksConnectionTimeoutExpression = jwksConnectionTimeoutExpression;
        this.jwksReadTimeout = jwksReadTimeout;
        this.jwksReadTimeoutExpression = jwksReadTimeoutExpression;
        this.tokenAutoRefresh = tokenAutoRefresh;
        this.tokenAutoRefreshExpression = tokenAutoRefreshExpression;
        this.tokenMinValidity = tokenMinValidity;
        this.tokenMinValidityExpression = tokenMinValidityExpression;
        this.qualifiers = qualifiers;
    }

    public String getProviderId() {
        return providerId;
    }

    public void setProviderId(String providerId) {
        this.providerId = providerId;
    }

    public String getProviderURI() {
        return providerURI;
    }

    public void setProviderURI(String providerURI) {
        this.providerURI = providerURI;
    }

    public OpenIdProviderMetadataConfiguration getProviderMetadata() {
        return providerMetadata;
    }

    public void setProviderMetadata(OpenIdProviderMetadataConfiguration providerMetadata) {
        this.providerMetadata = providerMetadata;
    }

    public String getClientId() {
        return clientId;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }

    public String getClientSecret() {
        return clientSecret;
    }

    public void setClientSecret(String clientSecret) {
        this.clientSecret = clientSecret;
    }

    public OpenIdClaimsDefinitionConfiguration getClaims() {
        return claims;
    }

    public void setClaims(OpenIdClaimsDefinitionConfiguration claims) {
        this.claims = claims;
    }

    public OpenIdLogoutDefinition getLogout() {
        return logout;
    }

    public void setLogout(OpenIdLogoutDefinition logout) {
        this.logout = logout;
    }

    public String getRedirectURI() {
        return redirectURI;
    }

    public void setRedirectURI(String redirectURI) {
        this.redirectURI = redirectURI;
    }

    public boolean isRedirectToOriginalResource() {
        return redirectToOriginalResource;
    }

    public void setRedirectToOriginalResource(boolean redirectToOriginalResource) {
        this.redirectToOriginalResource = redirectToOriginalResource;
    }

    public String getRedirectToOriginalResourceExpression() {
        return redirectToOriginalResourceExpression;
    }

    public void setRedirectToOriginalResourceExpression(String redirectToOriginalResourceExpression) {
        this.redirectToOriginalResourceExpression = redirectToOriginalResourceExpression;
    }

    public String[] getScopes() {
        return scopes;
    }

    public void setScopes(String[] scopes) {
        this.scopes = scopes;
    }

    public String getScopeExpression() {
        return scopeExpression;
    }

    public void setScopeExpression(String scopeExpression) {
        this.scopeExpression = scopeExpression;
    }

    public String getResponseType() {
        return responseType;
    }

    public void setResponseType(String responseType) {
        this.responseType = responseType;
    }

    public String getResponseMode() {
        return responseMode;
    }

    public void setResponseMode(String responseMode) {
        this.responseMode = responseMode;
    }

    public PromptType[] getPrompt() {
        return prompt;
    }

    public void setPrompt(PromptType[] prompt) {
        this.prompt = prompt;
    }

    public String getPromptExpression() {
        return promptExpression;
    }

    public void setPromptExpression(String promptExpression) {
        this.promptExpression = promptExpression;
    }

    public DisplayType getDisplay() {
        return display;
    }

    public void setDisplay(DisplayType display) {
        this.display = display;
    }

    public String getDisplayExpression() {
        return displayExpression;
    }

    public void setDisplayExpression(String displayExpression) {
        this.displayExpression = displayExpression;
    }

    public boolean isUseNonce() {
        return useNonce;
    }

    public void setUseNonce(boolean useNonce) {
        this.useNonce = useNonce;
    }

    public String getUseNonceExpression() {
        return useNonceExpression;
    }

    public void setUseNonceExpression(String useNonceExpression) {
        this.useNonceExpression = useNonceExpression;
    }

    public boolean isUseSession() {
        return useSession;
    }

    public void setUseSession(boolean useSession) {
        this.useSession = useSession;
    }

    public String getUseSessionExpression() {
        return useSessionExpression;
    }

    public void setUseSessionExpression(String useSessionExpression) {
        this.useSessionExpression = useSessionExpression;
    }

    public String[] getExtraParams() {
        return extraParams;
    }

    public void setExtraParams(String[] extraParams) {
        this.extraParams = extraParams;
    }

    public String getExtraParamsExpression() {
        return extraParamsExpression;
    }

    public void setExtraParamsExpression(String extraParamsExpression) {
        this.extraParamsExpression = extraParamsExpression;
    }

    public int getJwksConnectionTimeout() {
        return jwksConnectionTimeout;
    }

    public void setJwksConnectionTimeout(int jwksConnectionTimeout) {
        this.jwksConnectionTimeout = jwksConnectionTimeout;
    }

    public String getJwksConnectionTimeoutExpression() {
        return jwksConnectionTimeoutExpression;
    }

    public void setJwksConnectionTimeoutExpression(String jwksConnectionTimeoutExpression) {
        this.jwksConnectionTimeoutExpression = jwksConnectionTimeoutExpression;
    }

    public int getJwksReadTimeout() {
        return jwksReadTimeout;
    }

    public void setJwksReadTimeout(int jwksReadTimeout) {
        this.jwksReadTimeout = jwksReadTimeout;
    }

    public String getJwksReadTimeoutExpression() {
        return jwksReadTimeoutExpression;
    }

    public void setJwksReadTimeoutExpression(String jwksReadTimeoutExpression) {
        this.jwksReadTimeoutExpression = jwksReadTimeoutExpression;
    }

    public boolean isTokenAutoRefresh() {
        return tokenAutoRefresh;
    }

    public void setTokenAutoRefresh(boolean tokenAutoRefresh) {
        this.tokenAutoRefresh = tokenAutoRefresh;
    }

    public String getTokenAutoRefreshExpression() {
        return tokenAutoRefreshExpression;
    }

    public void setTokenAutoRefreshExpression(String tokenAutoRefreshExpression) {
        this.tokenAutoRefreshExpression = tokenAutoRefreshExpression;
    }

    public int getTokenMinValidity() {
        return tokenMinValidity;
    }

    public void setTokenMinValidity(int tokenMinValidity) {
        this.tokenMinValidity = tokenMinValidity;
    }

    public String getTokenMinValidityExpression() {
        return tokenMinValidityExpression;
    }

    public void setTokenMinValidityExpression(String tokenMinValidityExpression) {
        this.tokenMinValidityExpression = tokenMinValidityExpression;
    }

    public Class<?>[] getQualifiers() {
        return qualifiers;
    }

    public void setQualifiers(Class<?>[] qualifiers) {
        this.qualifiers = qualifiers;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        OpenIdConfigurationDefinition that = (OpenIdConfigurationDefinition) o;
        return redirectToOriginalResource == that.redirectToOriginalResource && useNonce == that.useNonce && useSession == that.useSession && jwksConnectionTimeout == that.jwksConnectionTimeout && jwksReadTimeout == that.jwksReadTimeout && tokenAutoRefresh == that.tokenAutoRefresh && tokenMinValidity == that.tokenMinValidity && Objects.equals(providerURI, that.providerURI) && Objects.equals(providerMetadata, that.providerMetadata) && Objects.equals(clientId, that.clientId) && Objects.equals(clientSecret, that.clientSecret) && Objects.equals(claims, that.claims) && Objects.equals(logout, that.logout) && Objects.equals(redirectURI, that.redirectURI) && Objects.equals(redirectToOriginalResourceExpression, that.redirectToOriginalResourceExpression) && Objects.deepEquals(scopes, that.scopes) && Objects.equals(scopeExpression, that.scopeExpression) && Objects.equals(responseType, that.responseType) && Objects.equals(responseMode, that.responseMode) && Objects.deepEquals(prompt, that.prompt) && Objects.equals(promptExpression, that.promptExpression) && display == that.display && Objects.equals(displayExpression, that.displayExpression) && Objects.equals(useNonceExpression, that.useNonceExpression) && Objects.equals(useSessionExpression, that.useSessionExpression) && Objects.deepEquals(extraParams, that.extraParams) && Objects.equals(extraParamsExpression, that.extraParamsExpression) && Objects.equals(jwksConnectionTimeoutExpression, that.jwksConnectionTimeoutExpression) && Objects.equals(jwksReadTimeoutExpression, that.jwksReadTimeoutExpression) && Objects.equals(tokenAutoRefreshExpression, that.tokenAutoRefreshExpression) && Objects.equals(tokenMinValidityExpression, that.tokenMinValidityExpression) && Objects.deepEquals(qualifiers, that.qualifiers);
    }

    @Override
    public int hashCode() {
        return Objects.hash(providerURI, providerMetadata, clientId, clientSecret, claims, logout, redirectURI, redirectToOriginalResource, redirectToOriginalResourceExpression, Arrays.hashCode(scopes), scopeExpression, responseType, responseMode, Arrays.hashCode(prompt), promptExpression, display, displayExpression, useNonce, useNonceExpression, useSession, useSessionExpression, Arrays.hashCode(extraParams), extraParamsExpression, jwksConnectionTimeout, jwksConnectionTimeoutExpression, jwksReadTimeout, jwksReadTimeoutExpression, tokenAutoRefresh, tokenAutoRefreshExpression, tokenMinValidity, tokenMinValidityExpression, Arrays.hashCode(qualifiers));
    }

    @Override
    public String toString() {
        return "OpenIdConfigurationDefinition{" +
                "providerURI='" + providerURI + '\'' +
                ", metadata=" + providerMetadata +
                ", clientId='" + clientId + '\'' +
                ", clientSecret='" + clientSecret + '\'' +
                ", claims=" + claims +
                ", logout=" + logout +
                ", redirectURI='" + redirectURI + '\'' +
                ", redirectToOriginalResource=" + redirectToOriginalResource +
                ", redirectToOriginalResourceExpression='" + redirectToOriginalResourceExpression + '\'' +
                ", scopes=" + Arrays.toString(scopes) +
                ", scopeExpression='" + scopeExpression + '\'' +
                ", responseType='" + responseType + '\'' +
                ", responseMode='" + responseMode + '\'' +
                ", prompt=" + Arrays.toString(prompt) +
                ", promptExpression='" + promptExpression + '\'' +
                ", display=" + display +
                ", displayExpression='" + displayExpression + '\'' +
                ", useNonce=" + useNonce +
                ", useNonceExpression=" + useNonceExpression +
                ", useSession=" + useSession +
                ", useSessionExpression=" + useSessionExpression +
                ", extraParams=" + Arrays.toString(extraParams) +
                ", extraParamsExpression='" + extraParamsExpression + '\'' +
                ", jwksConnectionTimeout=" + jwksConnectionTimeout +
                ", jwksConnectionTimeoutExpression='" + jwksConnectionTimeoutExpression + '\'' +
                ", jwksReadTimeout=" + jwksReadTimeout +
                ", jwksReadTimeoutExpression='" + jwksReadTimeoutExpression + '\'' +
                ", tokenAutoRefresh=" + tokenAutoRefresh +
                ", tokenAutoRefreshExpression='" + tokenAutoRefreshExpression + '\'' +
                ", tokenMinValidity=" + tokenMinValidity +
                ", tokenMinValidityExpression='" + tokenMinValidityExpression + '\'' +
                ", qualifiers=" + Arrays.toString(qualifiers) +
                '}';
    }
}
