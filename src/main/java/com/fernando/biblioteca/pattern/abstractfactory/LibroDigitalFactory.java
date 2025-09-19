package com.fernando.biblioteca.pattern.abstractfactory;

import com.fernando.biblioteca.enums.FormatoLibro;
import com.fernando.biblioteca.enums.TipoLibro;
import com.fernando.biblioteca.model.Libro;
import com.fernando.biblioteca.pattern.builder.LibroBuilder;

/**
 * Factory concreto para crear libros digitales
 */
public class LibroDigitalFactory extends AbstractLibroFactory {

    @Override
    public Libro crearLibroFiccion(String titulo, String autor) {
        return LibroBuilder.nuevoLibro()
                .titulo(titulo)
                .autor(autor)
                .tipo(TipoLibro.FICCION)
                .formato(FormatoLibro.DIGITAL)
                .build();
    }

    @Override
    public Libro crearLibroNoFiccion(String titulo, String autor) {
        return LibroBuilder.nuevoLibro()
                .titulo(titulo)
                .autor(autor)
                .tipo(TipoLibro.NO_FICCION)
                .formato(FormatoLibro.DIGITAL)
                .build();
    }
}
