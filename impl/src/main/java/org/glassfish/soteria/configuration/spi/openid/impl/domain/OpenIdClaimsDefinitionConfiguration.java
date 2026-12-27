package org.glassfish.soteria.configuration.spi.openid.impl.domain;

import java.util.Objects;

public class OpenIdClaimsDefinitionConfiguration {

    protected String callerNameClaim;

    protected String callerGroupsClaim;

    public OpenIdClaimsDefinitionConfiguration() {
    }

    public OpenIdClaimsDefinitionConfiguration(String callerNameClaim, String callerGroupsClaim) {
        this.callerNameClaim = callerNameClaim;
        this.callerGroupsClaim = callerGroupsClaim;
    }

    public String getCallerNameClaim() {
        return callerNameClaim;
    }

    public void setCallerNameClaim(String callerNameClaim) {
        this.callerNameClaim = callerNameClaim;
    }

    public String getCallerGroupsClaim() {
        return callerGroupsClaim;
    }

    public void setCallerGroupsClaim(String callerGroupsClaim) {
        this.callerGroupsClaim = callerGroupsClaim;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        OpenIdClaimsDefinitionConfiguration that = (OpenIdClaimsDefinitionConfiguration) o;
        return Objects.equals(callerNameClaim, that.callerNameClaim) && Objects.equals(callerGroupsClaim, that.callerGroupsClaim);
    }

    @Override
    public int hashCode() {
        return Objects.hash(callerNameClaim, callerGroupsClaim);
    }

    @Override
    public String toString() {
        return "OpenIdClaimsDefinitionConfiguration{" +
                "callerNameClaim='" + callerNameClaim + '\'' +
                ", callerGroupsClaim='" + callerGroupsClaim + '\'' +
                '}';
    }
}
