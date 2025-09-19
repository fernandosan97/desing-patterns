package com.fernando.biblioteca;

import com.fernando.biblioteca.enums.EstadoLibro;
import com.fernando.biblioteca.enums.FormatoLibro;
import com.fernando.biblioteca.enums.TipoLibro;
import com.fernando.biblioteca.model.Libro;
import com.fernando.biblioteca.pattern.adapter.LegacyLibro;
import com.fernando.biblioteca.pattern.adapter.LegacyLibroAdapter;
import com.fernando.biblioteca.pattern.builder.LibroBuilder;
import com.fernando.biblioteca.pattern.decorator.PrestamoDecorator;
import com.fernando.biblioteca.pattern.observer.PrestamoObserver;
import com.fernando.biblioteca.service.BibliotecaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class BibliotecaApplication implements CommandLineRunner {

	@Autowired
	private BibliotecaService bibliotecaService;

	@Autowired
	private PrestamoObserver prestamoObserver;

	public static void main(String[] args) {
		SpringApplication.run(BibliotecaApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		System.out.println("🏛️  SISTEMA DE GESTIÓN DE BIBLIOTECA 🏛️");
		System.out.println("Demostrando todos los patrones de diseño implementados\n");

		// Agregar el observador al servicio
		bibliotecaService.agregarObserver(prestamoObserver);

		demonstrarPatrones();
	}

	private void demonstrarPatrones() {
		try {
			System.out.println("=== 1. PATRÓN FACTORY METHOD & ABSTRACT FACTORY ===");
			Libro libro1 = bibliotecaService.agregarLibro("El Quijote", "Miguel de Cervantes", TipoLibro.FICCION, FormatoLibro.FISICO);
			Libro libro2 = bibliotecaService.agregarLibro("1984", "George Orwell", TipoLibro.FICCION, FormatoLibro.DIGITAL);
			Libro libro3 = bibliotecaService.agregarLibro("Historia del Mundo", "H.G. Wells", TipoLibro.NO_FICCION, FormatoLibro.FISICO);

			System.out.println("=== 2. PATRÓN BUILDER (Personalizado y Lombok) ===");

			// Builder personalizado con métodos fluidos
			Libro libroBuilderPersonalizado = LibroBuilder.nuevoLibro()
					.titulo("Clean Code")
					.autor("Robert C. Martin")
					.noFiccion()
					.digital()
					.disponible()
					.build();
			System.out.println("Libro creado con Builder personalizado: " + libroBuilderPersonalizado.getInformacion());

			// Otro ejemplo del Builder personalizado con diferente sintaxis
			Libro libroBuilderAlternativo = LibroBuilder.nuevoLibro()
					.titulo("Design Patterns")
					.autor("Gang of Four")
					.tipo(TipoLibro.NO_FICCION)
					.formato(FormatoLibro.FISICO)
					.estado(EstadoLibro.DISPONIBLE)
					.build();
			System.out.println("Libro creado con Builder personalizado (sintaxis alternativa): " + libroBuilderAlternativo.getInformacion());

			System.out.println("\n=== 3. PATRÓN STRATEGY - BÚSQUEDA ===");
			List<Libro> resultadosTitulo = bibliotecaService.buscarLibros("Quijote", "titulo");
			System.out.println("Búsqueda por título 'Quijote': " + resultadosTitulo.size() + " resultados");

			List<Libro> resultadosAutor = bibliotecaService.buscarLibros("Orwell", "autor");
			System.out.println("Búsqueda por autor 'Orwell': " + resultadosAutor.size() + " resultados");

			System.out.println("\n=== 4. PATRÓN DECORATOR - PRÉSTAMO ===");
			PrestamoDecorator prestamo = bibliotecaService.prestarLibro(libro1.getId(), "Juan Pérez");
			System.out.println("Información del préstamo: " + prestamo.getInformacion());

			System.out.println("\n=== 5. PATRÓN ADAPTER - SISTEMA LEGACY ===");
			LegacyLibro legacyLibro = new LegacyLibro(99L, "Old Book", "Old Author", "Fiction", "Physical", true);
			LegacyLibroAdapter adapter = new LegacyLibroAdapter(legacyLibro);
			System.out.println("Libro legacy adaptado: " + adapter.getInformacion());

			System.out.println("\n=== 6. LISTADO DE TODOS LOS LIBROS ===");
			List<Libro> todosLosLibros = bibliotecaService.listarTodosLosLibros();
			todosLosLibros.forEach(libro -> System.out.println("📚 " + libro.getInformacion()));

			System.out.println("\n=== 7. DEVOLUCIÓN DE LIBRO ===");
			bibliotecaService.devolverLibro(libro1.getId());

			System.out.println("\n=== 8. PATRÓN CHAIN OF RESPONSIBILITY - VALIDACIÓN ===");
			try {
				bibliotecaService.agregarLibro("", "Autor Válido", TipoLibro.FICCION, FormatoLibro.FISICO);
			} catch (IllegalArgumentException e) {
				System.out.println("❌ Validación falló correctamente: " + e.getMessage());
			}

			System.out.println("\n🎉 Demostración completada exitosamente!");
			System.out.println("Todos los patrones de diseño han sido implementados y funcionan correctamente.");

		} catch (Exception e) {
			System.err.println("❌ Error durante la demostraci��n: " + e.getMessage());
			e.printStackTrace();
		}
	}
}
