package com.fernando.biblioteca.dto.response;

import com.fernando.biblioteca.enums.EstadoLibro;
import com.fernando.biblioteca.enums.FormatoLibro;
import com.fernando.biblioteca.enums.TipoLibro;
import com.fernando.biblioteca.pattern.decorator.PrestamoDecorator;

import java.time.LocalDateTime;

/**
 * DTO para respuesta de información de préstamo
 */
public class PrestamoResponseDto {

    private Long libroId;
    private String titulo;
    private String autor;
    private TipoLibro tipo;
    private FormatoLibro formato;
    private EstadoLibro estado;
    private String usuarioPrestamo;
    private LocalDateTime fechaPrestamo;
    private LocalDateTime fechaDevolucion;

    // Constructores
    public PrestamoResponseDto() {}

    public PrestamoResponseDto(Long libroId, String titulo, String autor, TipoLibro tipo,
                              FormatoLibro formato, EstadoLibro estado, String usuarioPrestamo,
                              LocalDateTime fechaPrestamo, LocalDateTime fechaDevolucion) {
        this.libroId = libroId;
        this.titulo = titulo;
        this.autor = autor;
        this.tipo = tipo;
        this.formato = formato;
        this.estado = estado;
        this.usuarioPrestamo = usuarioPrestamo;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucion = fechaDevolucion;
    }

    /**
     * Constructor que convierte un PrestamoDecorator en PrestamoResponseDto
     */
    public static PrestamoResponseDto fromPrestamo(PrestamoDecorator prestamo) {
        return new PrestamoResponseDto(
            prestamo.getId(),
            prestamo.getTitulo(),
            prestamo.getAutor(),
            prestamo.getTipo(),
            prestamo.getFormato(),
            prestamo.getEstado(),
            prestamo.getUsuarioPrestamo(),
            prestamo.getFechaPrestamo(),
            prestamo.getFechaDevolucion()
        );
    }

    // Getters y Setters
    public Long getLibroId() {
        return libroId;
    }

    public void setLibroId(Long libroId) {
        this.libroId = libroId;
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

    public String getUsuarioPrestamo() {
        return usuarioPrestamo;
    }

    public void setUsuarioPrestamo(String usuarioPrestamo) {
        this.usuarioPrestamo = usuarioPrestamo;
    }

    public LocalDateTime getFechaPrestamo() {
        return fechaPrestamo;
    }

    public void setFechaPrestamo(LocalDateTime fechaPrestamo) {
        this.fechaPrestamo = fechaPrestamo;
    }

    public LocalDateTime getFechaDevolucion() {
        return fechaDevolucion;
    }

    public void setFechaDevolucion(LocalDateTime fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }
}
