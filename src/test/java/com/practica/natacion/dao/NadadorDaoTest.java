package com.practica.natacion.dao;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.practica.natacion.model.Nadador;
import jakarta.validation.ConstraintViolationException;
import java.util.List;
import org.junit.jupiter.api.Test;

class NadadorDaoTest {

    private final NadadorDao dao = new NadadorDao();

    @Test
    void guardaYBuscaPorClub() {
        Nadador guardado = dao.guardar(new Nadador("Ana", "López", 2008, "CN Almería"));
        assertNotNull(guardado.getId(), "Hibernate debe asignar un id");

        List<Nadador> delClub = dao.buscarPorClub("CN Almería");
        assertTrue(delClub.stream().anyMatch(n -> n.getId().equals(guardado.getId())));

        Nadador leido = dao.buscarPorId(guardado.getId());
        assertEquals("López", leido.getApellido());
    }

    @Test
    void rechazaNadadorSinNombre() {
        Nadador sinNombre = new Nadador("", "Ruiz", 2009, "CN Almeria");
        assertThrows(ConstraintViolationException.class, () -> dao.guardar(sinNombre));
    }

    // EJERCICIO (Paso 6): añade tests para actualizar y eliminar.
}
