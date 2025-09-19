package com.fernando.biblioteca.pattern.observer;

import com.fernando.biblioteca.model.Libro;

/**
 * Patrón Observer - Interfaz para observadores de cambios en libros
 */
public interface Observer {
    void notificar(Libro libro, String evento);
}
