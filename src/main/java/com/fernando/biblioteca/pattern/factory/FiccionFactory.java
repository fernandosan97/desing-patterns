package com.fernando.biblioteca.pattern.factory;

import com.fernando.biblioteca.enums.FormatoLibro;
import com.fernando.biblioteca.enums.TipoLibro;
import com.fernando.biblioteca.model.Libro;
import com.fernando.biblioteca.pattern.builder.LibroBuilder;

/**
 * Factory concreto para crear libros de ficción
 */
public class FiccionFactory extends LibroFactory {

    @Override
    public Libro crearLibro(String titulo, String autor, FormatoLibro formato) {
        return LibroBuilder.nuevoLibro()
                .titulo(titulo)
                .autor(autor)
                .tipo(TipoLibro.FICCION)
                .formato(formato)
                .build();
    }
}
