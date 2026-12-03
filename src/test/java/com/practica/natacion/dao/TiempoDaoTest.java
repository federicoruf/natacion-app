/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.practica.natacion.dao;

import com.practica.natacion.model.Estilo;
import com.practica.natacion.model.Nadador;
import com.practica.natacion.model.Prueba;
import com.practica.natacion.model.Tiempo;
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author federico
 */
public class TiempoDaoTest {

    private final NadadorDao nadadorDao = new NadadorDao();
    private final PruebaDao pruebaDao = new PruebaDao();
    private final TiempoDao tiempoDao = new TiempoDao();

    private Nadador nadador;
    private Prueba prueba;

    public TiempoDaoTest() {
    }

    @BeforeEach
    public void setUp() {
        nadador = nadadorDao.guardar(new Nadador("Ana", "López", 2008, "CN Almería"));
        prueba = pruebaDao.guardar(new Prueba(Estilo.BRAZA, 100, "Master"));
    }

    @Test
    public void listaLosTiemposDeUnaPrueba() {
        tiempoDao.guardar(new Tiempo(nadador, prueba, 10000, LocalDate.of(2026, 1, 2)));
        tiempoDao.guardar(new Tiempo(nadador, prueba, 12000, LocalDate.of(2026, 1, 2)));
        List<Tiempo> tiempos = tiempoDao.listarPorPrueba(prueba.getId());
        assertEquals(2, tiempos.size());
        assertEquals(10000, tiempos.get(0).getMilisegundos());   // el más rápido primero
    }

    @Test
    void noIncluyeTiemposDeOtraPrueba() {
        Prueba otra = pruebaDao.guardar(new Prueba(Estilo.LIBRE, 50, "Master"));
        tiempoDao.guardar(new Tiempo(nadador, prueba, 10000, LocalDate.of(2026, 2, 1)));
        tiempoDao.guardar(new Tiempo(nadador, otra, 9000, LocalDate.of(2026, 2, 1)));

        assertEquals(1, tiempoDao.listarPorPrueba(prueba.getId()).size());
    }
}
