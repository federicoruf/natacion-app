package com.practica.natacion.resource;

import com.practica.natacion.dao.NadadorDao;
import com.practica.natacion.model.Nadador;
import com.practica.natacion.rest.NadadorResource;

import org.junit.jupiter.api.Test;
import jakarta.ws.rs.core.Response;
import static org.junit.jupiter.api.Assertions.assertEquals;

class NadadorResourceTest {

    private final NadadorResource resource = new NadadorResource();
    private final NadadorDao dao = new NadadorDao();

    @Test
    void actualizarDevuelve404SiNoExiste() {
        Nadador datos = new Nadador("Juan", "Ruiz", 2009, "CN Almeria");
        Response r = resource.actualizar(999999L, datos);
        assertEquals(404, r.getStatus());
    }

    @Test
    void actualizarDevuelve200SiExiste() {
        Nadador datos = new Nadador("Juan", "Ruiz", 2009, "CN Almeria");
        Nadador guardado = dao.guardar(datos);
        guardado.setNombre("Pedro");
        Response r = resource.actualizar(guardado.getId(), guardado);
        assertEquals(200, r.getStatus());
        assertEquals("Pedro", ((Nadador) r.getEntity()).getNombre());
    }

    @Test
    void elimiarNadador200SiExiste() {
        Nadador datos = new Nadador("Juan", "Ruiz", 2009, "CN Almeria");
        Nadador guardado = dao.guardar(datos);
        Response r = resource.eliminar(guardado.getId());
        assertEquals(204, r.getStatus());

    }

    @Test
    void elimiarNadador404SiNoExiste() {
        Response r = resource.eliminar(999999L);
        assertEquals(404, r.getStatus());
    }
}
