package org.example;

public class Apartamento {
    private String nombre;
    private boolean disponible;
    private int capacidadMaxima;

    public Apartamento(String nombre, boolean disponible, int capacidadMaxima) {
        this.nombre = nombre;
        this.disponible = disponible;
        this.capacidadMaxima = capacidadMaxima;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public boolean getDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }

    public void setCapacidadMaxima(int capacidadMaxima) {
        this.capacidadMaxima = capacidadMaxima;
    }
}
