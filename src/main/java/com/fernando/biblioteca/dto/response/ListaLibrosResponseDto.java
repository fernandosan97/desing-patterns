package com.fernando.biblioteca.dto.response;

import com.fernando.biblioteca.model.Libro;

import java.util.List;
import java.util.stream.Collectors;

/**
 * DTO para respuesta de lista de libros
 */
public class ListaLibrosResponseDto {

    private List<LibroResponseDto> libros;
    private int total;

    // Constructores
    public ListaLibrosResponseDto() {}

    public ListaLibrosResponseDto(List<LibroResponseDto> libros) {
        this.libros = libros;
        this.total = libros != null ? libros.size() : 0;
    }

    /**
     * Constructor que convierte una lista de Libro en ListaLibrosResponseDto
     */
    public static ListaLibrosResponseDto fromLibros(List<Libro> libros) {
        List<LibroResponseDto> librosDto = libros.stream()
                .map(LibroResponseDto::fromLibro)
                .collect(Collectors.toList());
        return new ListaLibrosResponseDto(librosDto);
    }

    // Getters y Setters
    public List<LibroResponseDto> getLibros() {
        return libros;
    }

    public void setLibros(List<LibroResponseDto> libros) {
        this.libros = libros;
        this.total = libros != null ? libros.size() : 0;
    }

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }
}
