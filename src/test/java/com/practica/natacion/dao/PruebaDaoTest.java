package com.practica.natacion.dao;

import com.practica.natacion.model.Estilo;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNull;

import com.practica.natacion.model.Nadador;
import com.practica.natacion.model.Prueba;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PruebaDaoTest {

    private final PruebaDao pruebaDao = new PruebaDao();
    private final NadadorDao nadadorDao = new NadadorDao();

    private Prueba prueba1;
    private Prueba prueba2;

    @BeforeEach
    public void setUp() {
        nadadorDao.guardar(new Nadador("Ana", "López", 2008, "CN Almería"));
        nadadorDao.guardar(new Nadador("Juan", "López", 2018, "CN Almería"));
        prueba1 = pruebaDao.guardar(new Prueba(Estilo.BRAZA, 100, "Master"));
        prueba2 = pruebaDao.guardar(new Prueba(Estilo.MARIPOSA, 100, "Master"));
    }

    @Test
    void buscarlaPorId() {
        Prueba encontrada = pruebaDao.buscarPorId(prueba1.getId());
        assertEquals(prueba1.getEstilo(), encontrada.getEstilo());
    }

    @Test
    void listaTodasLasPruebas() {
        List<Long> ids = pruebaDao.listar().stream().map(Prueba::getId).toList();
        assertTrue(ids.contains(prueba1.getId()));
        assertTrue(ids.contains(prueba2.getId()));
    }

    @Test
    void buscarIdInexistente() {
        assertNull((pruebaDao.buscarPorId(999999L)));
    }
}
