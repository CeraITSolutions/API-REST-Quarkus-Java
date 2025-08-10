package org.app;

import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.app.dto.UsuarioDTO;
import java.util.List;

@Path("/usuarios")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RolesAllowed("user")
public class UsuarioResource {

    @Inject
    UsuarioService usuarioService;

    @POST
    public Response crearUsuario(UsuarioDTO dto) {
        if (dto.login == null || dto.login.isBlank()) {
            return Response.status(Response.Status.BAD_REQUEST).entity("Login requerido").build();
        }
        UsuarioDTO creado = usuarioService.crearUsuario(dto, dto.login);
        return Response.status(Response.Status.CREATED).entity(creado).build();
    }

    @GET
    @Path("/{id}")
    public Response buscarPorId(@PathParam("id") Long id) {
        UsuarioDTO dto = usuarioService.buscarPorId(id);
        if (dto == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(dto).build();
    }

    @GET
    public List<UsuarioDTO> listarTodos() {
        return usuarioService.listarTodos();
    }

    @PUT
    @Path("/{id}")
    public Response actualizarUsuario(@PathParam("id") Long id, UsuarioDTO dto) {
        UsuarioDTO existente = usuarioService.buscarPorId(id);
        if (existente == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        Usuario usuario = usuarioService.buscarEntidadPorId(id);
        usuarioService.actualizarDesdeDTO(usuario, dto);
        return Response.ok(usuarioService.toDTO(usuario)).build();
    }

    @PUT
    @Path("/{id}/cambiar-password")
    public Response cambiarPassword(@PathParam("id") Long id, @QueryParam("nuevaPassword") String nuevaPassword, @QueryParam("passwordActual") String passwordActual, @Context jakarta.ws.rs.core.SecurityContext securityContext) {
        if (nuevaPassword == null || nuevaPassword.isBlank()) {
            return Response.status(Response.Status.BAD_REQUEST).entity("La nueva contraseña es requerida").build();
        }
        Usuario usuario = usuarioService.buscarEntidadPorId(id);
        if (usuario == null) {
            return Response.status(Response.Status.NOT_FOUND).entity("Usuario no encontrado").build();
        }
        
        String loginAutenticado = securityContext.getUserPrincipal().getName();
        if (!usuario.login.equals(loginAutenticado)) {
            return Response.status(Response.Status.FORBIDDEN).entity("No puedes cambiar la contraseña de otro usuario").build();
        }
        
        if (passwordActual == null || !usuario.password.equals(passwordActual)) {
            return Response.status(Response.Status.UNAUTHORIZED).entity("La contraseña actual es incorrecta").build();
        }
        usuarioService.actualizarPassword(id, nuevaPassword);
        return Response.ok("Contraseña actualizada correctamente").build();
    }

    @DELETE
    @Path("/{id}")
    public Response eliminarUsuario(@PathParam("id") Long id) {
        Usuario usuario = usuarioService.usuarioRepository.findById(id);
        if (usuario == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        usuarioService.usuarioRepository.delete(usuario);
        return Response.noContent().build();
    }
} 