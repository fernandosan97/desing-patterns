package com.fernando.biblioteca.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * DTO para buscar libros
 */
public class BuscarLibroRequestDto {

    @NotBlank(message = "El criterio de búsqueda es obligatorio")
    @Size(max = 200, message = "El criterio de búsqueda no puede exceder 200 caracteres")
    private String criterio;

    @NotBlank(message = "El tipo de búsqueda es obligatorio")
    @Pattern(regexp = "^(titulo|autor)$", message = "El tipo de búsqueda debe ser 'titulo' o 'autor'")
    private String tipo;

    // Constructores
    public BuscarLibroRequestDto() {}

    public BuscarLibroRequestDto(String criterio, String tipo) {
        this.criterio = criterio;
        this.tipo = tipo;
    }

    // Getters y Setters
    public String getCriterio() {
        return criterio;
    }

    public void setCriterio(String criterio) {
        this.criterio = criterio;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
}
