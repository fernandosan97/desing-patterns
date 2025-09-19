package com.fernando.biblioteca.pattern.strategy;

import com.fernando.biblioteca.model.Libro;
import java.util.List;

/**
 * Patrón Strategy - Interfaz para diferentes estrategias de búsqueda
 */
public interface SearchStrategy {
    List<Libro> buscar(List<Libro> libros, String criterio);
}
