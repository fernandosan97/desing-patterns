package com.fernando.biblioteca.pattern.chainofresponsibility;

/**
 * Validador concreto para verificar que el autor sea válido
 */
public class ValidadorAutor extends Validador {

    @Override
    public void validar(String titulo, String autor) {
        if (autor == null || autor.trim().isEmpty()) {
            throw new IllegalArgumentException("El autor del libro no puede estar vacío");
        }

        if (autor.length() > 100) {
            throw new IllegalArgumentException("El nombre del autor no puede exceder 100 caracteres");
        }

        // Validar que el autor contenga solo letras, espacios y algunos caracteres especiales
        if (!autor.matches("^[a-zA-ZÀ-ÿ\\s\\.\\-']+$")) {
            throw new IllegalArgumentException("El nombre del autor contiene caracteres no válidos");
        }

        siguienteValidacion(titulo, autor);
    }
}
