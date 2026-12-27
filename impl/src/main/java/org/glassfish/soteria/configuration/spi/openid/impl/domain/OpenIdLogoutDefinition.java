package org.glassfish.soteria.configuration.spi.openid.impl.domain;

import java.util.Objects;

public class OpenIdLogoutDefinition {

    protected boolean notifyProvider;

    protected String notifyProviderExpression;

    protected String redirectURI;

    protected boolean accessTokenExpiry;

    protected String accessTokenExpiryExpression;

    protected boolean identityTokenExpiry;

    protected String identityTokenExpiryExpression;

    public OpenIdLogoutDefinition() {
    }

    public OpenIdLogoutDefinition(
            boolean notifyProvider, String notifyProviderExpression, String redirectURI, boolean accessTokenExpiry,
            String accessTokenExpiryExpression, boolean identityTokenExpiry, String identityTokenExpiryExpression
    ) {
        this.notifyProvider = notifyProvider;
        this.notifyProviderExpression = notifyProviderExpression;
        this.redirectURI = redirectURI;
        this.accessTokenExpiry = accessTokenExpiry;
        this.accessTokenExpiryExpression = accessTokenExpiryExpression;
        this.identityTokenExpiry = identityTokenExpiry;
        this.identityTokenExpiryExpression = identityTokenExpiryExpression;
    }

    public boolean isNotifyProvider() {
        return notifyProvider;
    }

    public void setNotifyProvider(boolean notifyProvider) {
        this.notifyProvider = notifyProvider;
    }

    public String getNotifyProviderExpression() {
        return notifyProviderExpression;
    }

    public void setNotifyProviderExpression(String notifyProviderExpression) {
        this.notifyProviderExpression = notifyProviderExpression;
    }

    public String getRedirectURI() {
        return redirectURI;
    }

    public void setRedirectURI(String redirectURI) {
        this.redirectURI = redirectURI;
    }

    public boolean isAccessTokenExpiry() {
        return accessTokenExpiry;
    }

    public void setAccessTokenExpiry(boolean accessTokenExpiry) {
        this.accessTokenExpiry = accessTokenExpiry;
    }

    public String getAccessTokenExpiryExpression() {
        return accessTokenExpiryExpression;
    }

    public void setAccessTokenExpiryExpression(String accessTokenExpiryExpression) {
        this.accessTokenExpiryExpression = accessTokenExpiryExpression;
    }

    public boolean isIdentityTokenExpiry() {
        return identityTokenExpiry;
    }

    public void setIdentityTokenExpiry(boolean identityTokenExpiry) {
        this.identityTokenExpiry = identityTokenExpiry;
    }

    public String getIdentityTokenExpiryExpression() {
        return identityTokenExpiryExpression;
    }

    public void setIdentityTokenExpiryExpression(String identityTokenExpiryExpression) {
        this.identityTokenExpiryExpression = identityTokenExpiryExpression;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        OpenIdLogoutDefinition that = (OpenIdLogoutDefinition) o;
        return notifyProvider == that.notifyProvider && accessTokenExpiry == that.accessTokenExpiry && identityTokenExpiry == that.identityTokenExpiry && Objects.equals(notifyProviderExpression, that.notifyProviderExpression) && Objects.equals(redirectURI, that.redirectURI) && Objects.equals(accessTokenExpiryExpression, that.accessTokenExpiryExpression) && Objects.equals(identityTokenExpiryExpression, that.identityTokenExpiryExpression);
    }

    @Override
    public int hashCode() {
        return Objects.hash(notifyProvider, notifyProviderExpression, redirectURI, accessTokenExpiry, accessTokenExpiryExpression, identityTokenExpiry, identityTokenExpiryExpression);
    }

    @Override
    public String toString() {
        return "OpenIdLogoutDefinition{" +
                "notifyProvider=" + notifyProvider +
                ", notifyProviderExpression='" + notifyProviderExpression + '\'' +
                ", redirectURI='" + redirectURI + '\'' +
                ", accessTokenExpiry=" + accessTokenExpiry +
                ", accessTokenExpiryExpression='" + accessTokenExpiryExpression + '\'' +
                ", identityTokenExpiry=" + identityTokenExpiry +
                ", identityTokenExpiryExpression='" + identityTokenExpiryExpression + '\'' +
                '}';
    }
}
