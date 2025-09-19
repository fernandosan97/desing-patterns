package com.fernando.biblioteca.pattern.factory;

import com.fernando.biblioteca.enums.FormatoLibro;
import com.fernando.biblioteca.enums.TipoLibro;
import com.fernando.biblioteca.model.Libro;

/**
 * Patrón Factory Method - Interfaz base para crear libros
 */
public abstract class LibroFactory {

    public abstract Libro crearLibro(String titulo, String autor, FormatoLibro formato);

    public static LibroFactory getFactory(TipoLibro tipo) {
        return switch (tipo) {
            case FICCION -> new FiccionFactory();
            case NO_FICCION -> new NoFiccionFactory();
        };
    }
}
