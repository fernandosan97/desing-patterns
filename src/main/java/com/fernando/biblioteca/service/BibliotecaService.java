package com.fernando.biblioteca.service;

import com.fernando.biblioteca.enums.EstadoLibro;
import com.fernando.biblioteca.enums.FormatoLibro;
import com.fernando.biblioteca.enums.TipoLibro;
import com.fernando.biblioteca.model.Libro;
import com.fernando.biblioteca.pattern.abstractfactory.AbstractLibroFactory;
import com.fernando.biblioteca.pattern.abstractfactory.LibroDigitalFactory;
import com.fernando.biblioteca.pattern.abstractfactory.LibroFisicoFactory;
import com.fernando.biblioteca.pattern.chainofresponsibility.Validador;
import com.fernando.biblioteca.pattern.chainofresponsibility.ValidadorAutor;
import com.fernando.biblioteca.pattern.chainofresponsibility.ValidadorTitulo;
import com.fernando.biblioteca.pattern.decorator.PrestamoDecorator;
import com.fernando.biblioteca.pattern.observer.Observer;
import com.fernando.biblioteca.pattern.strategy.SearchByAuthorStrategy;
import com.fernando.biblioteca.pattern.strategy.SearchByTitleStrategy;
import com.fernando.biblioteca.pattern.strategy.SearchStrategy;
import com.fernando.biblioteca.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Servicio principal que integra todos los patrones de diseño
 */
@Service
public class BibliotecaService {

    private final LibroRepository libroRepository;
    private final List<Observer> observers;
    private final Validador validadorChain;

    @Autowired
    public BibliotecaService(LibroRepository libroRepository) {
        this.libroRepository = libroRepository;
        this.observers = new ArrayList<>();
        this.validadorChain = configurarCadenaValidacion();
    }

    /**
     * Configura la cadena de validadores (Chain of Responsibility)
     */
    private Validador configurarCadenaValidacion() {
        ValidadorTitulo validadorTitulo = new ValidadorTitulo();
        ValidadorAutor validadorAutor = new ValidadorAutor();

        validadorTitulo.setSiguiente(validadorAutor);

        return validadorTitulo;
    }

    /**
     * Agrega un observador al sistema
     */
    public void agregarObserver(Observer observer) {
        observers.add(observer);
    }

    /**
     * Notifica a todos los observadores
     */
    private void notificarObservers(Libro libro, String evento) {
        observers.forEach(observer -> observer.notificar(libro, evento));
    }

    /**
     * Agregar un libro usando Abstract Factory y validaciones
     */
    public Libro agregarLibro(String titulo, String autor, TipoLibro tipo, FormatoLibro formato) {
        // Aplicar validaciones usando Chain of Responsibility
        validadorChain.validar(titulo, autor);

        // Usar Abstract Factory para crear el libro
        AbstractLibroFactory factory = formato == FormatoLibro.FISICO
            ? new LibroFisicoFactory()
            : new LibroDigitalFactory();

        Libro libro = factory.crearLibro(titulo, autor, tipo);

        // Guardar en la base de datos
        libro = libroRepository.save(libro);

        // Notificar a observadores
        notificarObservers(libro, "AGREGADO");

        return libro;
    }

    /**
     * Buscar libros usando Strategy Pattern
     */
    public List<Libro> buscarLibros(String criterio, String tipoBusqueda) {
        List<Libro> todosLosLibros = libroRepository.findAll();

        SearchStrategy strategy = switch (tipoBusqueda.toLowerCase()) {
            case "titulo" -> new SearchByTitleStrategy();
            case "autor" -> new SearchByAuthorStrategy();
            default -> throw new IllegalArgumentException("Tipo de búsqueda no válido: " + tipoBusqueda);
        };

        return strategy.buscar(todosLosLibros, criterio);
    }

    /**
     * Listar todos los libros
     */
    public List<Libro> listarTodosLosLibros() {
        return libroRepository.findAll();
    }

    /**
     * Listar libros disponibles
     */
    public List<Libro> listarLibrosDisponibles() {
        return libroRepository.findByEstado(EstadoLibro.DISPONIBLE);
    }

    /**
     * Prestar un libro usando Decorator Pattern
     */
    public PrestamoDecorator prestarLibro(Long libroId, String usuario) {
        Libro libro = libroRepository.findById(libroId)
            .orElseThrow(() -> new IllegalArgumentException("Libro no encontrado con ID: " + libroId));

        if (libro.getEstado() != EstadoLibro.DISPONIBLE) {
            throw new IllegalStateException("El libro no está disponible para préstamo");
        }

        // Usar Decorator para añadir funcionalidad de préstamo
        PrestamoDecorator prestamoDecorator = new PrestamoDecorator(libro);
        prestamoDecorator.prestar(usuario);

        // Actualizar estado en base de datos
        libro.setEstado(EstadoLibro.PRESTADO);
        libroRepository.save(libro);

        // Notificar a observadores
        notificarObservers(libro, "PRESTADO");

        return prestamoDecorator;
    }

    /**
     * Devolver un libro
     */
    public void devolverLibro(Long libroId) {
        Libro libro = libroRepository.findById(libroId)
            .orElseThrow(() -> new IllegalArgumentException("Libro no encontrado con ID: " + libroId));

        if (libro.getEstado() != EstadoLibro.PRESTADO) {
            throw new IllegalStateException("El libro no está prestado");
        }

        // Actualizar estado en base de datos
        libro.setEstado(EstadoLibro.DISPONIBLE);
        libroRepository.save(libro);

        // Notificar a observadores
        notificarObservers(libro, "DEVUELTO");
    }

    /**
     * Obtener un libro por ID
     */
    public Libro obtenerLibroPorId(Long id) {
        return libroRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Libro no encontrado con ID: " + id));
    }
}
