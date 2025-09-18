package com.ces2.clase3.models;

public class Persona {
    private final String nombre;
    private final Genero genero;


    public Persona(String nombre, Genero genero) {
        this.nombre = nombre;
        this.genero = genero;
    }

    public String getNombre() {
        return nombre;
    }

    public Genero getGenero() {
        return genero;
    }

    @Override
    public String toString() {
        return nombre + ", " + genero;
    }
}
