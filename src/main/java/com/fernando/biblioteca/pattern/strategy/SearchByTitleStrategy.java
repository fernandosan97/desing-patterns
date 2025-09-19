package com.fernando.biblioteca.pattern.strategy;

import com.fernando.biblioteca.model.Libro;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Estrategia concreta para buscar libros por título
 */
public class SearchByTitleStrategy implements SearchStrategy {

    @Override
    public List<Libro> buscar(List<Libro> libros, String criterio) {
        return libros.stream()
                .filter(libro -> libro.getTitulo().toLowerCase()
                        .contains(criterio.toLowerCase()))
                .collect(Collectors.toList());
    }
}
