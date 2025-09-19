package com.fernando.biblioteca.model;

import com.fernando.biblioteca.enums.EstadoLibro;
import com.fernando.biblioteca.enums.FormatoLibro;
import com.fernando.biblioteca.enums.TipoLibro;

/**
 * Interfaz que define el contrato para todos los libros
 */
public interface ILibro {
    Long getId();
    String getTitulo();
    String getAutor();
    TipoLibro getTipo();
    FormatoLibro getFormato();
    EstadoLibro getEstado();
    void setEstado(EstadoLibro estado);
    String getInformacion();
}
