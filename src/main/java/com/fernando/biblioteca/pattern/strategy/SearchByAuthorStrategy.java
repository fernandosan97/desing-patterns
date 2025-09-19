package com.fernando.biblioteca.pattern.strategy;

import com.fernando.biblioteca.model.Libro;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Estrategia concreta para buscar libros por autor
 */
public class SearchByAuthorStrategy implements SearchStrategy {

    @Override
    public List<Libro> buscar(List<Libro> libros, String criterio) {
        return libros.stream()
                .filter(libro -> libro.getAutor().toLowerCase()
                        .contains(criterio.toLowerCase()))
                .collect(Collectors.toList());
    }
}
