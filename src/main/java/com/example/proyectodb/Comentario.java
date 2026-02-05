package com.example.proyectodb;

public class Comentario {

    private int id;
    private String nombre;
    private String texto;

    public Comentario(int id, String nombre, String texto) {
        this.id = id;
        this.nombre = nombre;
        this.texto = texto;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTexto() {
        return texto;
    }

    @Override
    public String toString() {
        return nombre; // Lo que se mostrará en el Spinner
    }
}
