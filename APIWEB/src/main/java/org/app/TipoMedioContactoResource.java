package org.app;

import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.app.dto.TipoMedioContactoDTO;
import java.util.List;

@Path("/tipos-medio-contacto")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RolesAllowed("user")
public class TipoMedioContactoResource {

    @Inject
    TipoMedioContactoService tipoMedioContactoService;

    @POST
    public Response crearTipoMedioContacto(TipoMedioContactoDTO dto) {
        if (dto.nombre == null || dto.nombre.isBlank()) {
            return Response.status(Response.Status.BAD_REQUEST).entity("Nombre requerido").build();
        }
        TipoMedioContactoDTO creado = tipoMedioContactoService.crearTipoMedioContacto(dto);
        return Response.status(Response.Status.CREATED).entity(creado).build();
    }

    @GET
    @Path("/{id}")
    public Response buscarPorId(@PathParam("id") Long id) {
        TipoMedioContactoDTO dto = tipoMedioContactoService.buscarPorId(id);
        if (dto == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(dto).build();
    }

    @GET
    @Path("/nombre/{nombre}")
    public Response buscarPorNombre(@PathParam("nombre") String nombre) {
        TipoMedioContactoDTO dto = tipoMedioContactoService.buscarPorNombre(nombre);
        if (dto == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(dto).build();
    }

    @GET
    @Path("/buscar/nombre/{nombre}")
    public List<TipoMedioContactoDTO> buscarPorNombreContaining(@PathParam("nombre") String nombre) {
        return tipoMedioContactoService.buscarPorNombreContaining(nombre);
    }

    @GET
    @Path("/buscar/descripcion/{descripcion}")
    public List<TipoMedioContactoDTO> buscarPorDescripcion(@PathParam("descripcion") String descripcion) {
        return tipoMedioContactoService.buscarPorDescripcion(descripcion);
    }

    @GET
    public List<TipoMedioContactoDTO> listarTodos() {
        return tipoMedioContactoService.listarTodos();
    }

    @PUT
    @Path("/{id}")
    public Response actualizarTipoMedioContacto(@PathParam("id") Long id, TipoMedioContactoDTO dto) {
        TipoMedioContactoDTO existente = tipoMedioContactoService.buscarPorId(id);
        if (existente == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        
        return Response.ok(dto).build();
    }

    @DELETE
    @Path("/{id}")
    public Response eliminarTipoMedioContacto(@PathParam("id") Long id) {
        TipoMedioContactoDTO existente = tipoMedioContactoService.buscarPorId(id);
        if (existente == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        
        return Response.noContent().build();
    }
} 