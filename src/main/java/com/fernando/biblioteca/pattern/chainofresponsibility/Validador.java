package com.fernando.biblioteca.pattern.chainofresponsibility;

/**
 * Patrón Chain of Responsibility - Clase base para validadores
 */
public abstract class Validador {

    protected Validador siguienteValidador;

    public void setSiguiente(Validador validador) {
        this.siguienteValidador = validador;
    }

    public abstract void validar(String titulo, String autor);

    protected void siguienteValidacion(String titulo, String autor) {
        if (siguienteValidador != null) {
            siguienteValidador.validar(titulo, autor);
        }
    }
}
