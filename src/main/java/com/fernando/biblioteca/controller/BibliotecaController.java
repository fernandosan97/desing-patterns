package com.fernando.biblioteca.controller;

import com.fernando.biblioteca.dto.request.BuscarLibroRequestDto;
import com.fernando.biblioteca.dto.request.CrearLibroRequestDto;
import com.fernando.biblioteca.dto.request.PrestarLibroRequestDto;
import com.fernando.biblioteca.dto.response.ApiResponseDto;
import com.fernando.biblioteca.dto.response.LibroResponseDto;
import com.fernando.biblioteca.dto.response.ListaLibrosResponseDto;
import com.fernando.biblioteca.dto.response.PrestamoResponseDto;
import com.fernando.biblioteca.model.Libro;
import com.fernando.biblioteca.pattern.decorator.PrestamoDecorator;
import com.fernando.biblioteca.service.BibliotecaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

/**
 * Controlador REST para la API de biblioteca
 * Ahora usa DTOs para mejor estructura y validación
 */
@RestController
@RequestMapping("/api/biblioteca")
@CrossOrigin(origins = "*")
public class BibliotecaController {

    @Autowired
    private BibliotecaService bibliotecaService;

    /**
     * Endpoint para agregar un libro
     */
    @PostMapping("/libros")
    public ResponseEntity<ApiResponseDto<LibroResponseDto>> agregarLibro(
            @Valid @RequestBody CrearLibroRequestDto request) {
        try {
            Libro libro = bibliotecaService.agregarLibro(
                request.getTitulo(),
                request.getAutor(),
                request.getTipo(),
                request.getFormato()
            );

            LibroResponseDto libroDto = LibroResponseDto.fromLibro(libro);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(ApiResponseDto.success("Libro creado exitosamente", libroDto));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponseDto.error("Error al crear libro", e.getMessage()));
        }
    }

    /**
     * Endpoint para listar todos los libros
     */
    @GetMapping("/libros")
    public ResponseEntity<ApiResponseDto<ListaLibrosResponseDto>> listarLibros() {
        try {
            List<Libro> libros = bibliotecaService.listarTodosLosLibros();
            ListaLibrosResponseDto listaDto = ListaLibrosResponseDto.fromLibros(libros);
            return ResponseEntity.ok(ApiResponseDto.success(listaDto));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponseDto.error("Error al listar libros", e.getMessage()));
        }
    }

    /**
     * Endpoint para buscar libros
     */
    @GetMapping("/libros/buscar")
    public ResponseEntity<ApiResponseDto<ListaLibrosResponseDto>> buscarLibros(
            @RequestParam String criterio,
            @RequestParam String tipo) {
        try {
            List<Libro> resultados = bibliotecaService.buscarLibros(criterio, tipo);
            ListaLibrosResponseDto listaDto = ListaLibrosResponseDto.fromLibros(resultados);
            return ResponseEntity.ok(ApiResponseDto.success(
                "Búsqueda completada. " + resultados.size() + " resultados encontrados",
                listaDto));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponseDto.error("Error en la búsqueda", e.getMessage()));
        }
    }

    /**
     * Endpoint para obtener un libro por ID
     */
    @GetMapping("/libros/{id}")
    public ResponseEntity<ApiResponseDto<LibroResponseDto>> obtenerLibro(@PathVariable Long id) {
        try {
            Libro libro = bibliotecaService.obtenerLibroPorId(id);
            LibroResponseDto libroDto = LibroResponseDto.fromLibro(libro);
            return ResponseEntity.ok(ApiResponseDto.success(libroDto));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponseDto.error("Libro no encontrado", e.getMessage()));
        }
    }

    /**
     * Endpoint para prestar un libro
     */
    @PostMapping("/libros/{id}/prestar")
    public ResponseEntity<ApiResponseDto<PrestamoResponseDto>> prestarLibro(
            @PathVariable Long id,
            @Valid @RequestBody PrestarLibroRequestDto request) {
        try {
            PrestamoDecorator prestamo = bibliotecaService.prestarLibro(id, request.getUsuario());
            PrestamoResponseDto prestamoDto = PrestamoResponseDto.fromPrestamo(prestamo);
            return ResponseEntity.ok(ApiResponseDto.success(
                "Libro prestado exitosamente a " + request.getUsuario(),
                prestamoDto));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponseDto.error("Error al prestar libro", e.getMessage()));
        }
    }

    /**
     * Endpoint para devolver un libro
     */
    @PostMapping("/libros/{id}/devolver")
    public ResponseEntity<ApiResponseDto<String>> devolverLibro(@PathVariable Long id) {
        try {
            bibliotecaService.devolverLibro(id);
            return ResponseEntity.ok(ApiResponseDto.success("Libro devuelto exitosamente"));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponseDto.error("Error al devolver libro", e.getMessage()));
        }
    }

    /**
     * Endpoint para listar libros disponibles
     */
    @GetMapping("/libros/disponibles")
    public ResponseEntity<ApiResponseDto<ListaLibrosResponseDto>> listarLibrosDisponibles() {
        try {
            List<Libro> libros = bibliotecaService.listarLibrosDisponibles();
            ListaLibrosResponseDto listaDto = ListaLibrosResponseDto.fromLibros(libros);
            return ResponseEntity.ok(ApiResponseDto.success(
                "Libros disponibles obtenidos. Total: " + libros.size(),
                listaDto));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponseDto.error("Error al listar libros disponibles", e.getMessage()));
        }
    }
}
