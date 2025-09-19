package com.fernando.biblioteca.pattern.observer;

import com.fernando.biblioteca.model.Libro;
import org.springframework.stereotype.Component;

/**
 * Observador concreto para notificar cambios en préstamos de libros
 */
@Component
public class PrestamoObserver implements Observer {

    @Override
    public void notificar(Libro libro, String evento) {
        System.out.println(String.format("🔔 NOTIFICACIÓN: %s - %s (ID: %d)",
                evento, libro.getTitulo(), libro.getId()));

        switch (evento) {
            case "PRESTADO" ->
                System.out.println("✅ El libro ha sido prestado exitosamente");
            case "DEVUELTO" ->
                System.out.println("📚 El libro ha sido devuelto y está disponible");
            case "AGREGADO" ->
                System.out.println("➕ Nuevo libro agregado a la biblioteca");
        }
    }
}
