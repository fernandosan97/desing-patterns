package com.fernando.biblioteca.pattern.decorator;

import com.fernando.biblioteca.enums.EstadoLibro;
import com.fernando.biblioteca.model.ILibro;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Decorador concreto que añade funcionalidad de préstamo a los libros
 */
public class PrestamoDecorator extends LibroDecorator {

    private String usuarioPrestamo;
    private LocalDateTime fechaPrestamo;
    private LocalDateTime fechaDevolucion;

    public PrestamoDecorator(ILibro libro) {
        super(libro);
    }

    public void prestar(String usuario) {
        if (getEstado() == EstadoLibro.DISPONIBLE) {
            this.usuarioPrestamo = usuario;
            this.fechaPrestamo = LocalDateTime.now();
            this.fechaDevolucion = fechaPrestamo.plusDays(14); // 14 días de préstamo
            setEstado(EstadoLibro.PRESTADO);
        } else {
            throw new IllegalStateException("El libro no está disponible para préstamo");
        }
    }

    public void devolver() {
        if (getEstado() == EstadoLibro.PRESTADO) {
            this.usuarioPrestamo = null;
            this.fechaPrestamo = null;
            this.fechaDevolucion = null;
            setEstado(EstadoLibro.DISPONIBLE);
        } else {
            throw new IllegalStateException("El libro no está prestado");
        }
    }

    @Override
    public String getInformacion() {
        String info = super.getInformacion();
        if (getEstado() == EstadoLibro.PRESTADO && usuarioPrestamo != null) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
            info += String.format(" - Prestado a: %s, Fecha: %s, Devolución: %s",
                    usuarioPrestamo,
                    fechaPrestamo.format(formatter),
                    fechaDevolucion.format(formatter));
        }
        return info;
    }

    // Getters
    public String getUsuarioPrestamo() {
        return usuarioPrestamo;
    }

    public LocalDateTime getFechaPrestamo() {
        return fechaPrestamo;
    }

    public LocalDateTime getFechaDevolucion() {
        return fechaDevolucion;
    }
}
