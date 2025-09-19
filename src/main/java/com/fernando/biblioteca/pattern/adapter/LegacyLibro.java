package com.fernando.biblioteca.pattern.adapter;

import com.fernando.biblioteca.enums.EstadoLibro;
import com.fernando.biblioteca.enums.FormatoLibro;
import com.fernando.biblioteca.enums.TipoLibro;

/**
 * Clase legacy que representa un libro con métodos incompatibles
 */
public class LegacyLibro {
    private Long id;
    private String bookTitle;
    private String bookAuthor;
    private String bookType;
    private String bookFormat;
    private boolean isAvailable;

    public LegacyLibro(Long id, String bookTitle, String bookAuthor,
                      String bookType, String bookFormat, boolean isAvailable) {
        this.id = id;
        this.bookTitle = bookTitle;
        this.bookAuthor = bookAuthor;
        this.bookType = bookType;
        this.bookFormat = bookFormat;
        this.isAvailable = isAvailable;
    }

    // Getters y setters con nombres incompatibles
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getBookTitle() { return bookTitle; }
    public void setBookTitle(String bookTitle) { this.bookTitle = bookTitle; }

    public String getBookAuthor() { return bookAuthor; }
    public void setBookAuthor(String bookAuthor) { this.bookAuthor = bookAuthor; }

    public String getBookType() { return bookType; }
    public void setBookType(String bookType) { this.bookType = bookType; }

    public String getBookFormat() { return bookFormat; }
    public void setBookFormat(String bookFormat) { this.bookFormat = bookFormat; }

    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }
}
