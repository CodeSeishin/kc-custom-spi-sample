package com.connector;

import org.jboss.logging.Logger;
import org.keycloak.models.KeycloakSession;
import org.keycloak.services.clientregistration.oidc.OIDCClientRegistrationProvider;
import org.keycloak.services.clientregistration.oidc.OIDCClientRegistrationProviderFactory;

public class CustomOIDCClientRegistrationProviderFactory extends OIDCClientRegistrationProviderFactory {
    @Override
    public String getId() {
        return "openid-connect";
    }

    @Override
    public int order() {
        return 100;
    }

    @Override
    public OIDCClientRegistrationProvider create(KeycloakSession session) {
        return new CustomOIDCClientRegistrationProvider(session);
    }
}
