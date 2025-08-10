package org.app;

import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.app.dto.ContactoDTO;
import java.util.List;

@Path("/contactos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RolesAllowed("user")
public class ContactoResource {

    @Inject
    ContactoService contactoService;

    @POST
    public Response crearContacto(ContactoDTO dto) {
        if (dto.nombre == null || dto.nombre.isBlank()) {
            return Response.status(Response.Status.BAD_REQUEST).entity("Nombre requerido").build();
        }
        ContactoDTO creado = contactoService.crearContacto(dto);
        return Response.status(Response.Status.CREATED).entity(creado).build();
    }

    @GET
    @Path("/{id}")
    public Response buscarPorId(@PathParam("id") Long id) {
        ContactoDTO dto = contactoService.buscarPorId(id);
        if (dto == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(dto).build();
    }

    @GET
    public List<ContactoDTO> listarTodos() {
        return contactoService.listarTodos();
    }

    @GET
    @Path("/usuario/{idUsuario}")
    public List<ContactoDTO> listarPorUsuario(@PathParam("idUsuario") Long idUsuario) {
        return contactoService.listarPorUsuario(idUsuario);
    }

    @GET
    @Path("/buscar/nombre/{nombre}")
    public List<ContactoDTO> buscarPorNombre(@PathParam("nombre") String nombre) {
        return contactoService.buscarPorNombre(nombre);
    }

    @GET
    @Path("/buscar/apellidos")
    public List<ContactoDTO> buscarPorApellidos(@QueryParam("primerApellido") String primerApellido, 
                                               @QueryParam("segundoApellido") String segundoApellido) {
        return contactoService.buscarPorApellidos(primerApellido, segundoApellido);
    }

    @GET
    @Path("/buscar/apodo/{apodo}")
    public List<ContactoDTO> buscarPorApodo(@PathParam("apodo") String apodo) {
        return contactoService.buscarPorApodo(apodo);
    }

    @PUT
    @Path("/{id}")
    public Response actualizarContacto(@PathParam("id") Long id, ContactoDTO dto) {
        ContactoDTO existente = contactoService.buscarPorId(id);
        if (existente == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        
        return Response.ok(dto).build();
    }

    @DELETE
    @Path("/{id}")
    public Response eliminarContacto(@PathParam("id") Long id) {
        ContactoDTO existente = contactoService.buscarPorId(id);
        if (existente == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        
        return Response.noContent().build();
    }
} 