package com.fernando.biblioteca.enums;

/**
 * Enumeración que define los estados de un libro
 */
public enum EstadoLibro {
    DISPONIBLE("Disponible"),
    PRESTADO("Prestado");

    private final String descripcion;

    EstadoLibro(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
