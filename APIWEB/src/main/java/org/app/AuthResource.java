package org.app;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.app.dto.AuthResponseDTO;
import org.app.dto.LoginDTO;
import org.app.dto.UsuarioDTO;

@Path("/auth")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AuthResource {

    @Inject
    AuthService authService;

    @Inject
    UsuarioService usuarioService;

    @POST
    @Path("/login")
    public Response login(LoginDTO loginDTO) {
        try {
            AuthResponseDTO response = authService.login(loginDTO);
            
            if (response.message != null) {
                return Response.status(Response.Status.UNAUTHORIZED)
                    .entity(response)
                    .build();
            }
            
            return Response.ok(response).build();
            
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity(new AuthResponseDTO("Error interno del servidor"))
                .build();
        }
    }

    @POST
    @Path("/register")
    public Response register(UsuarioDTO usuarioDTO, @QueryParam("password") String password) {
        try {
            if (password == null || password.trim().isEmpty()) {
                return Response.status(Response.Status.BAD_REQUEST)
                    .entity(new AuthResponseDTO("La contraseña es requerida"))
                    .build();
            }
            
            AuthResponseDTO response = authService.register(usuarioDTO, password);
            
            if (response.message != null && !response.message.contains("Error")) {
                return Response.status(Response.Status.BAD_REQUEST)
                    .entity(response)
                    .build();
            }
            
            return Response.status(Response.Status.CREATED)
                .entity(response)
                .build();
            
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity(new AuthResponseDTO("Error interno del servidor"))
                .build();
        }
    }

    @POST
    @Path("/recuperar-password")
    public Response recuperarPassword(@QueryParam("login") String login, @QueryParam("nuevaPassword") String nuevaPassword) {
        if (login == null || login.isBlank() || nuevaPassword == null || nuevaPassword.isBlank()) {
            return Response.status(Response.Status.BAD_REQUEST).entity(new AuthResponseDTO("Login y nueva contraseña requeridos")).build();
        }
        boolean actualizado = usuarioService.actualizarPasswordPorLogin(login, nuevaPassword);
        if (!actualizado) {
            return Response.status(Response.Status.NOT_FOUND).entity(new AuthResponseDTO("Usuario no encontrado")).build();
        }
        return Response.ok(new AuthResponseDTO("Contraseña actualizada correctamente")).build();
    }

    @GET
    @Path("/health")
    public Response health() {
        return Response.ok("Auth service is running").build();
    }
} 