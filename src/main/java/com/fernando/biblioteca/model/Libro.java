package com.fernando.biblioteca.model;

import com.fernando.biblioteca.enums.EstadoLibro;
import com.fernando.biblioteca.enums.FormatoLibro;
import com.fernando.biblioteca.enums.TipoLibro;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entidad JPA que representa un libro en la biblioteca
 * Implementa el patrón Builder mediante Lombok
 */
@Entity
@Table(name = "libros")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Libro implements ILibro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String titulo;

    @Column(nullable = false, length = 100)
    private String autor;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoLibro tipo;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private FormatoLibro formato;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private EstadoLibro estado = EstadoLibro.DISPONIBLE;

    // Implementación explícita de los métodos de ILibro
    @Override
    public Long getId() {
        return id;
    }

    @Override
    public String getTitulo() {
        return titulo;
    }

    @Override
    public String getAutor() {
        return autor;
    }

    @Override
    public TipoLibro getTipo() {
        return tipo;
    }

    @Override
    public FormatoLibro getFormato() {
        return formato;
    }

    @Override
    public EstadoLibro getEstado() {
        return estado;
    }

    @Override
    public void setEstado(EstadoLibro estado) {
        this.estado = estado;
    }

    @Override
    public String getInformacion() {
        return String.format("Libro[ID=%d, Título='%s', Autor='%s', Tipo=%s, Formato=%s, Estado=%s]",
                id, titulo, autor, tipo.getDescripcion(), formato.getDescripcion(), estado.getDescripcion());
    }
}
