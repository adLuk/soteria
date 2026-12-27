package org.glassfish.soteria.configuration.spi.openid.impl.domain;

import java.util.Objects;

public class OpenIdProviderMetadataConfiguration {

    protected String authorizationEndpoint;

    protected String tokenEndpoint;

    protected String userinfoEndpoint;

    protected String endSessionEndpoint;

    protected String jwksUri;

    protected String issuer;

    protected String subjectTypeSupported;

    protected String idTokenSigningAlgorithmsSupported;

    protected String responseTypeSupported;

    public OpenIdProviderMetadataConfiguration() {
    }

    public OpenIdProviderMetadataConfiguration(
            String authorizationEndpoint, String tokenEndpoint, String userinfoEndpoint, String endSessionEndpoint,
            String jwksUri, String issuer, String subjectTypeSupported, String idTokenSigningAlgorithmsSupported,
            String responseTypeSupported
    ) {
        this.authorizationEndpoint = authorizationEndpoint;
        this.tokenEndpoint = tokenEndpoint;
        this.userinfoEndpoint = userinfoEndpoint;
        this.endSessionEndpoint = endSessionEndpoint;
        this.jwksUri = jwksUri;
        this.issuer = issuer;
        this.subjectTypeSupported = subjectTypeSupported;
        this.idTokenSigningAlgorithmsSupported = idTokenSigningAlgorithmsSupported;
        this.responseTypeSupported = responseTypeSupported;
    }

    public String getAuthorizationEndpoint() {
        return authorizationEndpoint;
    }

    public void setAuthorizationEndpoint(String authorizationEndpoint) {
        this.authorizationEndpoint = authorizationEndpoint;
    }

    public String getTokenEndpoint() {
        return tokenEndpoint;
    }

    public void setTokenEndpoint(String tokenEndpoint) {
        this.tokenEndpoint = tokenEndpoint;
    }

    public String getUserinfoEndpoint() {
        return userinfoEndpoint;
    }

    public void setUserinfoEndpoint(String userinfoEndpoint) {
        this.userinfoEndpoint = userinfoEndpoint;
    }

    public String getEndSessionEndpoint() {
        return endSessionEndpoint;
    }

    public void setEndSessionEndpoint(String endSessionEndpoint) {
        this.endSessionEndpoint = endSessionEndpoint;
    }

    public String getJwksUri() {
        return jwksUri;
    }

    public void setJwksUri(String jwksUri) {
        this.jwksUri = jwksUri;
    }

    public String getIssuer() {
        return issuer;
    }

    public void setIssuer(String issuer) {
        this.issuer = issuer;
    }

    public String getSubjectTypeSupported() {
        return subjectTypeSupported;
    }

    public void setSubjectTypeSupported(String subjectTypeSupported) {
        this.subjectTypeSupported = subjectTypeSupported;
    }

    public String getIdTokenSigningAlgorithmsSupported() {
        return idTokenSigningAlgorithmsSupported;
    }

    public void setIdTokenSigningAlgorithmsSupported(String idTokenSigningAlgorithmsSupported) {
        this.idTokenSigningAlgorithmsSupported = idTokenSigningAlgorithmsSupported;
    }

    public String getResponseTypeSupported() {
        return responseTypeSupported;
    }

    public void setResponseTypeSupported(String responseTypeSupported) {
        this.responseTypeSupported = responseTypeSupported;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        OpenIdProviderMetadataConfiguration that = (OpenIdProviderMetadataConfiguration) o;
        return Objects.equals(authorizationEndpoint, that.authorizationEndpoint) && Objects.equals(tokenEndpoint, that.tokenEndpoint) && Objects.equals(userinfoEndpoint, that.userinfoEndpoint) && Objects.equals(endSessionEndpoint, that.endSessionEndpoint) && Objects.equals(jwksUri, that.jwksUri) && Objects.equals(issuer, that.issuer) && Objects.equals(subjectTypeSupported, that.subjectTypeSupported) && Objects.equals(idTokenSigningAlgorithmsSupported, that.idTokenSigningAlgorithmsSupported) && Objects.equals(responseTypeSupported, that.responseTypeSupported);
    }

    @Override
    public int hashCode() {
        return Objects.hash(authorizationEndpoint, tokenEndpoint, userinfoEndpoint, endSessionEndpoint, jwksUri, issuer, subjectTypeSupported, idTokenSigningAlgorithmsSupported, responseTypeSupported);
    }

    @Override
    public String toString() {
        return "OpenIdProviderMetadataConfiguration{" +
                "authorizationEndpoint='" + authorizationEndpoint + '\'' +
                ", tokenEndpoint='" + tokenEndpoint + '\'' +
                ", userinfoEndpoint='" + userinfoEndpoint + '\'' +
                ", endSessionEndpoint='" + endSessionEndpoint + '\'' +
                ", jwksUri='" + jwksUri + '\'' +
                ", issuer='" + issuer + '\'' +
                ", subjectTypeSupported='" + subjectTypeSupported + '\'' +
                ", idTokenSigningAlgorithmsSupported='" + idTokenSigningAlgorithmsSupported + '\'' +
                ", responseTypeSupported='" + responseTypeSupported + '\'' +
                '}';
    }
}
