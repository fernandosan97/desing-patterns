package com.fernando.biblioteca.pattern.decorator;

import com.fernando.biblioteca.enums.EstadoLibro;
import com.fernando.biblioteca.enums.FormatoLibro;
import com.fernando.biblioteca.enums.TipoLibro;
import com.fernando.biblioteca.model.ILibro;

/**
 * Patrón Decorator - Decorador base para libros
 */
public abstract class LibroDecorator implements ILibro {

    protected ILibro libro;

    public LibroDecorator(ILibro libro) {
        this.libro = libro;
    }

    @Override
    public Long getId() {
        return libro.getId();
    }

    @Override
    public String getTitulo() {
        return libro.getTitulo();
    }

    @Override
    public String getAutor() {
        return libro.getAutor();
    }

    @Override
    public TipoLibro getTipo() {
        return libro.getTipo();
    }

    @Override
    public FormatoLibro getFormato() {
        return libro.getFormato();
    }

    @Override
    public EstadoLibro getEstado() {
        return libro.getEstado();
    }

    @Override
    public void setEstado(EstadoLibro estado) {
        libro.setEstado(estado);
    }

    @Override
    public String getInformacion() {
        return libro.getInformacion();
    }
}
