package com.fernando.biblioteca.pattern.chainofresponsibility;

/**
 * Validador concreto para verificar que el título no esté vacío
 */
public class ValidadorTitulo extends Validador {

    @Override
    public void validar(String titulo, String autor) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("El título del libro no puede estar vacío");
        }

        if (titulo.length() > 200) {
            throw new IllegalArgumentException("El título del libro no puede exceder 200 caracteres");
        }

        siguienteValidacion(titulo, autor);
    }
}
