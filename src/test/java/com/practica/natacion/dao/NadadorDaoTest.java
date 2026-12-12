package com.practica.natacion.dao;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.practica.natacion.model.Nadador;
import jakarta.validation.ConstraintViolationException;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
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

    @Test
    void rechazaNadadorConNombreMayorA60Caracteres() {
        Nadador nombreMayor60 = new Nadador("loremloremloremloremloremloremloremloremloremloremloremlorem12", "Ruiz", 2009, "CN Almeria");
        assertThrows(ConstraintViolationException.class, () -> dao.guardar(nombreMayor60));
    }

    @Test
    void actualizarNadador() {
        Nadador nadador = new Nadador("Juan", "Ruiz", 2009, "CN Almeria");
        Nadador guardado = dao.guardar(nadador);
        nadador.setNombre("Pedro");
        Nadador actualizado = dao.actualizar(guardado.getId(), nadador);
        assertEquals("Pedro", actualizado.getNombre());
    }

    @Test
    void borrarNadador() {
        Nadador nadador = new Nadador("Juan", "Ruiz", 2009, "CN Almeria");
        Nadador guardado = dao.guardar(nadador);
        boolean borrado = dao.eliminar(guardado.getId());
        assertTrue(borrado);
        assertNull(dao.buscarPorId(guardado.getId()));
    }

    @Test
    void noEncuentraNadadorABorrar() {
        assertFalse(dao.eliminar(9999L));
    }

    // EJERCICIO (Paso 6): añade tests para actualizar y eliminar.
}
