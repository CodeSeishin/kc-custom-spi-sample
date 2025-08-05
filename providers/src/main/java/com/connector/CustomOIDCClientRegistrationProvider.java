package com.connector;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.keycloak.models.KeycloakSession;
import org.keycloak.services.clientregistration.oidc.OIDCClientRegistrationProvider;

public class CustomOIDCClientRegistrationProvider extends OIDCClientRegistrationProvider {

    public CustomOIDCClientRegistrationProvider(KeycloakSession session) {
        super(session);
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response createCustomOIDC(CustomOIDCClientRepresentation customOIDCClientRepresentation) {
        return Response.ok().entity(customOIDCClientRepresentation).build();
    }
}
