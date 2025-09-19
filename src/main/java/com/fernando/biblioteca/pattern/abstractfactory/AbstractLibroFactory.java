package com.fernando.biblioteca.pattern.abstractfactory;

import com.fernando.biblioteca.enums.TipoLibro;
import com.fernando.biblioteca.model.Libro;

/**
 * Patrón Abstract Factory - Interfaz para crear familias de libros por formato
 */
public abstract class AbstractLibroFactory {

    public abstract Libro crearLibroFiccion(String titulo, String autor);
    public abstract Libro crearLibroNoFiccion(String titulo, String autor);

    public Libro crearLibro(String titulo, String autor, TipoLibro tipo) {
        return switch (tipo) {
            case FICCION -> crearLibroFiccion(titulo, autor);
            case NO_FICCION -> crearLibroNoFiccion(titulo, autor);
        };
    }
}
