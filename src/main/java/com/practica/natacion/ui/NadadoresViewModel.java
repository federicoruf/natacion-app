package com.practica.natacion.ui;

import com.practica.natacion.dao.NadadorDao;
import com.practica.natacion.model.Nadador;
import java.util.List;
import org.zkoss.bind.annotation.Command;
import org.zkoss.bind.annotation.Init;
import org.zkoss.bind.annotation.NotifyChange;

/** ViewModel (patrón MVVM de ZK) para index.zul */
public class NadadoresViewModel {

    private final NadadorDao dao = new NadadorDao();

    private List<Nadador> nadadores;
    private String nombre;
    private String apellido;
    private Integer anioNacimiento;
    private String club;

    @Init
    public void init() {
        nadadores = dao.listar();
    }

    @Command
    @NotifyChange({"nadadores", "nombre", "apellido", "anioNacimiento", "club"})
    public void agregar() {
        if (nombre == null || nombre.isBlank() || apellido == null || apellido.isBlank()) {
            return; // EJERCICIO (Paso 4): muestra un mensaje con Clients.showNotification(...)
        }
        int anio = anioNacimiento == null ? 0 : anioNacimiento;
        dao.guardar(new Nadador(nombre, apellido, anio, club));
        nadadores = dao.listar();
        nombre = null;
        apellido = null;
        anioNacimiento = null;
        club = null;
    }

    public List<Nadador> getNadadores() { return nadadores; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public Integer getAnioNacimiento() { return anioNacimiento; }
    public void setAnioNacimiento(Integer anioNacimiento) { this.anioNacimiento = anioNacimiento; }

    public String getClub() { return club; }
    public void setClub(String club) { this.club = club; }
}
