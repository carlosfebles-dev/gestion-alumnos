package com.cesur.gestionalumnos.model;

public class Alumno {
    private String nombre;
    private int edad;
    private String ciclo;

    // Constructor
    public Alumno(String nombre, int edad, String ciclo) {
        this.nombre = nombre;
        this.edad = edad;
        this.ciclo = ciclo;
    }

    public Alumno() {
    }

    // Setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public void setCiclo(String ciclo) {
        this.ciclo = ciclo;
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public String getCiclo() {
        return ciclo;
    }

    @Override
    public String toString() {
        return nombre + " - " + edad + " años" + " - " + ciclo;
    }
}
