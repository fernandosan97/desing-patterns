package com.fernando.biblioteca.pattern.abstractfactory;

import com.fernando.biblioteca.enums.FormatoLibro;
import com.fernando.biblioteca.enums.TipoLibro;
import com.fernando.biblioteca.model.Libro;
import com.fernando.biblioteca.pattern.builder.LibroBuilder;

/**
 * Factory concreto para crear libros físicos
 */
public class LibroFisicoFactory extends AbstractLibroFactory {

    @Override
    public Libro crearLibroFiccion(String titulo, String autor) {
        return LibroBuilder.nuevoLibro()
                .titulo(titulo)
                .autor(autor)
                .tipo(TipoLibro.FICCION)
                .formato(FormatoLibro.FISICO)
                .build();
    }

    @Override
    public Libro crearLibroNoFiccion(String titulo, String autor) {
        return LibroBuilder.nuevoLibro()
                .titulo(titulo)
                .autor(autor)
                .tipo(TipoLibro.NO_FICCION)
                .formato(FormatoLibro.FISICO)
                .build();
    }
}
