package com.practica.natacion.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDate;

/** Tiempo de un nadador en una prueba, en milisegundos. */
@Entity
@Table(name = "tiempo")
public class Tiempo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private long milisegundos;

    @Column(nullable = false)
    private LocalDate fecha;

    @ManyToOne(optional = false)
    @JoinColumn(name= "prueba_id")
    private Prueba prueba;
    
    @ManyToOne(optional = false)
    @JoinColumn(name= "nadador_id")
    private Nadador nadador;
    
    private Integer calle;
    
    public Tiempo() {
        // Constructor vacío: lo necesitan Hibernate, JAXB (SOAP) y Jackson (REST)
    }

    public Tiempo(Nadador nadador, Prueba prueba, long milisegundos, LocalDate fecha) {
        this.nadador = nadador;
        this.prueba = prueba;
        this.milisegundos = milisegundos;
        this.fecha = fecha;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public long getMilisegundos() {
        return milisegundos;
    }

    public void setMilisegundos(long milisegundos) {
        this.milisegundos = milisegundos;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public Prueba getPrueba() {
        return prueba;
    }

    public void setPrueba(Prueba prueba) {
        this.prueba = prueba;
    }    

    public Nadador getNadador() {
        return nadador;
    }

    public void setNadador(Nadador nadador) {
        this.nadador = nadador;
    }

    public Integer getCalle() {
        return calle;
    }

    public void setCalle(Integer calle) {
        this.calle = calle;
    }   
}
