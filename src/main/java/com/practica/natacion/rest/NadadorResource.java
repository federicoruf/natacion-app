package com.practica.natacion.rest;

import com.practica.natacion.dao.NadadorDao;
import com.practica.natacion.model.Nadador;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

/**
 * API REST (JAX-RS con Apache CXF).
 * URL base: http://localhost:8080/services/rest/nadadores
 */
@Path("/nadadores")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class NadadorResource {

    private final NadadorDao dao = new NadadorDao();

    @GET
    public List<Nadador> listar() {
        return dao.listar();
    }

    @GET
    @Path("/{id}")
    public Response buscar(@PathParam("id") Long id) {
        Nadador n = dao.buscarPorId(id);
        if (n == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(n).build();
    }

    @POST
    public Response crear(Nadador nadador) {
        Nadador guardado = dao.guardar(nadador);
        return Response.status(Response.Status.CREATED).entity(guardado).build();
    }

    // EJERCICIO (Paso 3): añade @PUT y @DELETE.
}
