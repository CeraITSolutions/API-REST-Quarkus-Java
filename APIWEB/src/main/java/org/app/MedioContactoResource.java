package org.app;

import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.app.dto.MedioContactoDTO;
import java.util.List;

@Path("/medios-contacto")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RolesAllowed("user")
public class MedioContactoResource {

    @Inject
    MedioContactoService medioContactoService;

    @POST
    public Response crearMedioContacto(MedioContactoDTO dto) {
        if (dto.valor == null || dto.valor.isBlank()) {
            return Response.status(Response.Status.BAD_REQUEST).entity("Valor requerido").build();
        }
        MedioContactoDTO creado = medioContactoService.crearMedioContacto(dto);
        return Response.status(Response.Status.CREATED).entity(creado).build();
    }

    @GET
    @Path("/{id}")
    public Response buscarPorId(@PathParam("id") Long id) {
        MedioContactoDTO dto = medioContactoService.buscarPorId(id);
        if (dto == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(dto).build();
    }

    @GET
    @Path("/contacto/{idContacto}")
    public List<MedioContactoDTO> listarPorContacto(@PathParam("idContacto") Long idContacto) {
        return medioContactoService.listarPorContacto(idContacto);
    }

    @GET
    @Path("/tipo/{idTipo}")
    public List<MedioContactoDTO> listarPorTipo(@PathParam("idTipo") Long idTipo) {
        return medioContactoService.listarPorTipo(idTipo);
    }

    @GET
    @Path("/buscar/valor/{valor}")
    public List<MedioContactoDTO> buscarPorValor(@PathParam("valor") String valor) {
        return medioContactoService.buscarPorValor(valor);
    }

    @GET
    @Path("/buscar/contacto-tipo")
    public List<MedioContactoDTO> buscarPorContactoYTipo(@QueryParam("idContacto") Long idContacto, 
                                                        @QueryParam("idTipo") Long idTipo) {
        return medioContactoService.buscarPorContactoYTipo(idContacto, idTipo);
    }

    @PUT
    @Path("/{id}")
    public Response actualizarMedioContacto(@PathParam("id") Long id, MedioContactoDTO dto) {
        MedioContactoDTO existente = medioContactoService.buscarPorId(id);
        if (existente == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        
        return Response.ok(dto).build();
    }

    @DELETE
    @Path("/{id}")
    public Response eliminarMedioContacto(@PathParam("id") Long id) {
        MedioContactoDTO existente = medioContactoService.buscarPorId(id);
        if (existente == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        
        return Response.noContent().build();
    }
} 