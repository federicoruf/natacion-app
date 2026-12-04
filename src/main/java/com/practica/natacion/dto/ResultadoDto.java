/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.practica.natacion.dto;

/**
 *
 * @author federico
 */
public class ResultadoDto {

    private String nombre;
    private String apellido;
    private String club;
    private long milisegundos;
    
    public ResultadoDto() {
    }

    public ResultadoDto(String nombre, String apellido, String club, long milisegundos) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.club = club;
        this.milisegundos = milisegundos;
    }
    

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getClub() {
        return club;
    }

    public void setClub(String club) {
        this.club = club;
    }

    public long getMilisegundos() {
        return milisegundos;
    }

    public void setMilisegundos(long milisegundos) {
        this.milisegundos = milisegundos;
    }
    
    

}
