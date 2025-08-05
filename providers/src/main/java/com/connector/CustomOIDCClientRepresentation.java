package com.connector;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.keycloak.representations.oidc.OIDCClientRepresentation;

@JsonIgnoreProperties(ignoreUnknown = true)
public class CustomOIDCClientRepresentation extends OIDCClientRepresentation {

    @JsonProperty("webhook_uris")
    private String webhook_uris;

    public String getWebhook_uris() {
        return webhook_uris;
    }

    public CustomOIDCClientRepresentation setWebhook_uris(String webhook_uris) {
        this.webhook_uris = webhook_uris;
        return this;
    }
}

