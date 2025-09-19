package com.fernando.biblioteca.dto.response;

import com.fernando.biblioteca.enums.EstadoLibro;
import com.fernando.biblioteca.enums.FormatoLibro;
import com.fernando.biblioteca.enums.TipoLibro;
import com.fernando.biblioteca.model.Libro;

/**
 * DTO para respuesta de información de libro
 */
public class LibroResponseDto {

    private Long id;
    private String titulo;
    private String autor;
    private TipoLibro tipo;
    private FormatoLibro formato;
    private EstadoLibro estado;

    // Constructores
    public LibroResponseDto() {}

    public LibroResponseDto(Long id, String titulo, String autor, TipoLibro tipo,
                           FormatoLibro formato, EstadoLibro estado) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.tipo = tipo;
        this.formato = formato;
        this.estado = estado;
    }

    /**
     * Constructor que convierte un Libro en LibroResponseDto
     */
    public static LibroResponseDto fromLibro(Libro libro) {
        return new LibroResponseDto(
            libro.getId(),
            libro.getTitulo(),
            libro.getAutor(),
            libro.getTipo(),
            libro.getFormato(),
            libro.getEstado()
        );
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public TipoLibro getTipo() {
        return tipo;
    }

    public void setTipo(TipoLibro tipo) {
        this.tipo = tipo;
    }

    public FormatoLibro getFormato() {
        return formato;
    }

    public void setFormato(FormatoLibro formato) {
        this.formato = formato;
    }

    public EstadoLibro getEstado() {
        return estado;
    }

    public void setEstado(EstadoLibro estado) {
        this.estado = estado;
    }
}
