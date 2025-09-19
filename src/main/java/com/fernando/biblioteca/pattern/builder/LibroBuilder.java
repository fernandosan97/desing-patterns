package com.fernando.biblioteca.pattern.builder;

import com.fernando.biblioteca.enums.EstadoLibro;
import com.fernando.biblioteca.enums.FormatoLibro;
import com.fernando.biblioteca.enums.TipoLibro;
import com.fernando.biblioteca.model.Libro;

/**
 * Patrón Builder - Constructor flexible para objetos Libro
 * Permite construir objetos Libro de manera legible y step-by-step
 */
public class LibroBuilder {

    private Long id;
    private String titulo;
    private String autor;
    private TipoLibro tipo;
    private FormatoLibro formato;
    private EstadoLibro estado = EstadoLibro.DISPONIBLE; // Valor por defecto

    public LibroBuilder() {
        // Constructor vacío para inicializar el builder
    }

    public LibroBuilder id(Long id) {
        this.id = id;
        return this;
    }

    public LibroBuilder titulo(String titulo) {
        this.titulo = titulo;
        return this;
    }

    public LibroBuilder autor(String autor) {
        this.autor = autor;
        return this;
    }

    public LibroBuilder tipo(TipoLibro tipo) {
        this.tipo = tipo;
        return this;
    }

    public LibroBuilder formato(FormatoLibro formato) {
        this.formato = formato;
        return this;
    }

    public LibroBuilder estado(EstadoLibro estado) {
        this.estado = estado;
        return this;
    }

    public LibroBuilder ficcion() {
        this.tipo = TipoLibro.FICCION;
        return this;
    }

    public LibroBuilder noFiccion() {
        this.tipo = TipoLibro.NO_FICCION;
        return this;
    }

    public LibroBuilder fisico() {
        this.formato = FormatoLibro.FISICO;
        return this;
    }

    public LibroBuilder digital() {
        this.formato = FormatoLibro.DIGITAL;
        return this;
    }

    public LibroBuilder disponible() {
        this.estado = EstadoLibro.DISPONIBLE;
        return this;
    }

    public LibroBuilder prestado() {
        this.estado = EstadoLibro.PRESTADO;
        return this;
    }

    /**
     * Valida que todos los campos requeridos estén presentes
     */
    private void validar() {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalStateException("El título es requerido para construir un libro");
        }
        if (autor == null || autor.trim().isEmpty()) {
            throw new IllegalStateException("El autor es requerido para construir un libro");
        }
        if (tipo == null) {
            throw new IllegalStateException("El tipo es requerido para construir un libro");
        }
        if (formato == null) {
            throw new IllegalStateException("El formato es requerido para construir un libro");
        }
    }

    /**
     * Construye el objeto Libro final
     * @return Libro construido con los parámetros especificados
     */
    public Libro build() {
        validar();

        // Crear el libro de la forma más simple posible
        Libro libro = new Libro();

        // Usar el método setEstado que sabemos que existe por la interfaz ILibro
        libro.setEstado(this.estado);

        // Para los demás campos, usar reflection de forma muy simple
        try {
            setField(libro, "titulo", this.titulo);
            setField(libro, "autor", this.autor);
            setField(libro, "tipo", this.tipo);
            setField(libro, "formato", this.formato);
        } catch (Exception e) {
            throw new RuntimeException("Error construyendo libro: " + e.getMessage());
        }

        return libro;
    }

    private void setField(Libro libro, String fieldName, Object value) throws Exception {
        java.lang.reflect.Field field = Libro.class.getDeclaredField(fieldName);
        field.setAccessible(true);
        field.set(libro, value);
    }

    /**
     * Método estático para crear un nuevo builder
     * @return Nueva instancia de LibroBuilder
     */
    public static LibroBuilder nuevoLibro() {
        return new LibroBuilder();
    }

    /**
     * Método estático para crear un builder basado en un libro existente
     * @param libro Libro base para copiar propiedades
     * @return LibroBuilder con las propiedades del libro copiadas
     */
    public static LibroBuilder desde(Libro libro) {
        return new LibroBuilder()
                .id(libro.getId())
                .titulo(libro.getTitulo())
                .autor(libro.getAutor())
                .tipo(libro.getTipo())
                .formato(libro.getFormato())
                .estado(libro.getEstado());
    }
}
