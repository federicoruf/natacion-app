package com.practica.natacion.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Entidad de ejemplo ya terminada.
 * EJERCICIO (Paso 2): crea Prueba y Tiempo y relaciónalas con Nadador
 * (@OneToMany / @ManyToOne).
 */
@Entity
@Table(name = "nadador")
public class Nadador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 60, message = "El nombre no puede superar 60 caracteres")
    @Column(nullable = false, length = 60)
    private String nombre;

    @Column(nullable = false, length = 80)
    private String apellido;

    private int anioNacimiento;

    @Column(length = 80)
    private String club;

    public Nadador() {
        // Constructor vacío: lo necesitan Hibernate, JAXB (SOAP) y Jackson (REST)
    }

    public Nadador(String nombre, String apellido, int anioNacimiento, String club) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.anioNacimiento = anioNacimiento;
        this.club = club;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public int getAnioNacimiento() { return anioNacimiento; }
    public void setAnioNacimiento(int anioNacimiento) { this.anioNacimiento = anioNacimiento; }

    public String getClub() { return club; }
    public void setClub(String club) { this.club = club; }

    @Override
    public String toString() {
        return nombre + " " + apellido + " (" + club + ")";
    }
}
