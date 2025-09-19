package com.fernando.biblioteca.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * DTO para prestar un libro
 */
public class PrestarLibroRequestDto {

    @NotBlank(message = "El usuario es obligatorio")
    @Size(max = 100, message = "El nombre del usuario no puede exceder 100 caracteres")
    private String usuario;

    // Constructores
    public PrestarLibroRequestDto() {}

    public PrestarLibroRequestDto(String usuario) {
        this.usuario = usuario;
    }

    // Getters y Setters
    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }
}
