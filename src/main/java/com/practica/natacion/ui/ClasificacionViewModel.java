package com.practica.natacion.ui;

import com.practica.natacion.dao.PruebaDao;
import com.practica.natacion.dao.TiempoDao;
import com.practica.natacion.model.Prueba;
import com.practica.natacion.model.Tiempo;
import java.util.List;
import org.zkoss.bind.annotation.Command;
import org.zkoss.bind.annotation.Init;
import org.zkoss.bind.annotation.NotifyChange;

/**
 * ViewModel (patrón MVVM de ZK) para clasificacion.zul
 */
public class ClasificacionViewModel {

    private final PruebaDao pruebaDao = new PruebaDao();
    private final TiempoDao tiempoDao = new TiempoDao();

    private List<Prueba> pruebas;
    private Prueba pruebaSeleccionada;
    private List<Tiempo> tiempos = List.of();

    @Init
    public void init() {
        pruebas = pruebaDao.listar();
    }

    @Command
    @NotifyChange("tiempos")
    public void cargarTiempos() {
        if (pruebaSeleccionada != null) {
            tiempos = tiempoDao.listarPorPrueba(pruebaSeleccionada.getId());
        }
    }

    public List<Prueba> getPruebas() { return pruebas; }

    public Prueba getPruebaSeleccionada() { return pruebaSeleccionada; }
    public void setPruebaSeleccionada(Prueba p) { this.pruebaSeleccionada = p; }

    public List<Tiempo> getTiempos() { return tiempos; }
}
