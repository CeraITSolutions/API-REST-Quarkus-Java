package org.app;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/public")
@Produces(MediaType.APPLICATION_JSON)
public class PublicResource {

    @GET
    @Path("/health")
    public String health() {
        return "API is running - Public endpoint";
    }

    @GET
    @Path("/info")
    public String info() {
        return "APIWEB - Sistema de Gestión de Contactos";
    }
} 