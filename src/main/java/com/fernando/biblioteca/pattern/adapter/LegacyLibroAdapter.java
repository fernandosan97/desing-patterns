package com.fernando.biblioteca.pattern.adapter;

import com.fernando.biblioteca.enums.EstadoLibro;
import com.fernando.biblioteca.enums.FormatoLibro;
import com.fernando.biblioteca.enums.TipoLibro;
import com.fernando.biblioteca.model.ILibro;

/**
 * Patrón Adapter - Adapta la clase LegacyLibro para que implemente ILibro
 */
public class LegacyLibroAdapter implements ILibro {

    private final LegacyLibro legacyLibro;

    public LegacyLibroAdapter(LegacyLibro legacyLibro) {
        this.legacyLibro = legacyLibro;
    }

    @Override
    public Long getId() {
        return legacyLibro.getId();
    }

    @Override
    public String getTitulo() {
        return legacyLibro.getBookTitle();
    }

    @Override
    public String getAutor() {
        return legacyLibro.getBookAuthor();
    }

    @Override
    public TipoLibro getTipo() {
        return "Fiction".equalsIgnoreCase(legacyLibro.getBookType())
            ? TipoLibro.FICCION
            : TipoLibro.NO_FICCION;
    }

    @Override
    public FormatoLibro getFormato() {
        return "Physical".equalsIgnoreCase(legacyLibro.getBookFormat())
            ? FormatoLibro.FISICO
            : FormatoLibro.DIGITAL;
    }

    @Override
    public EstadoLibro getEstado() {
        return legacyLibro.isAvailable()
            ? EstadoLibro.DISPONIBLE
            : EstadoLibro.PRESTADO;
    }

    @Override
    public void setEstado(EstadoLibro estado) {
        legacyLibro.setAvailable(estado == EstadoLibro.DISPONIBLE);
    }

    @Override
    public String getInformacion() {
        return String.format("LegacyLibro[ID=%d, Título='%s', Autor='%s', Tipo=%s, Formato=%s, Estado=%s]",
                getId(), getTitulo(), getAutor(), getTipo().getDescripcion(),
                getFormato().getDescripcion(), getEstado().getDescripcion());
    }
}
