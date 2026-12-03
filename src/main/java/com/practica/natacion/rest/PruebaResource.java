/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.practica.natacion.rest;

import com.practica.natacion.model.Prueba;
import com.practica.natacion.dao.PruebaDao;
import com.practica.natacion.model.Nadador;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

/**
 * API REST (JAX-RS con Apache CXF). URL base:
 * http://localhost:8080/services/rest/pruebas
 */
@Path("/pruebas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PruebaResource {

    private final PruebaDao dao = new PruebaDao();

    @GET
    public List<Prueba> listar() {
        return dao.listar();
    }

    @GET
    @Path("/{id}")
    public Response buscar(@PathParam("id") Long id) {
        Prueba prueba = dao.buscarPorId(id);
        if (prueba == null) {
            return Response.status(Response.Status.NOT_FOUND).build();   // 404
        }
        return Response.ok(prueba).build();                              // 200
    }

    @POST
    public Response guardar(Prueba prueba) {
        Prueba nueva = dao.guardar(prueba);
        return Response.status(Response.Status.CREATED).entity(nueva).build();
    }

}
