/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.practica.natacion.rest;

import com.practica.natacion.dao.TiempoDao;
import com.practica.natacion.model.Prueba;
import com.practica.natacion.model.Tiempo;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

/**
 * API REST (JAX-RS con Apache CXF). URL base:
 * http://localhost:8080/services/rest/tiempos
 */
@Path("/tiempos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class TiempoResource {

    private final TiempoDao dao = new TiempoDao();

    @GET
    public Response listarPorPrueba(@QueryParam("pruebaId") Long pruebaId) {
        if (pruebaId == null) {
            return Response.status(Response.Status.BAD_REQUEST) // 400
                    .entity("{\"error\":\"Falta el parámetro pruebaId\"}")
                    .build();
        }
        List<Tiempo> tiempos = dao.listarPorPrueba(pruebaId);
        return Response.ok(tiempos).build();                       // 200
    }

    @POST
    public Response registrar(Tiempo tiempo) {
        Tiempo guardado = dao.guardar(tiempo);
        return Response.status(Response.Status.CREATED).entity(guardado).build();
    }
}
