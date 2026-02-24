package GestionLibros.service;

import GestionLibros.entidad.Libro;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class LibroServiceTest {

    private LibroService libroService;

    @BeforeEach
    void setUp() {
        libroService = new LibroServiceImpl();
    }

    @Test
    void crearLibro_DebeAnadirLibro() {
        Libro libro = Libro.builder()
                .titulo("Cien años de soledad")
                .autor("Gabriel")
                .anio(2025)
                .genero("Realismo")
                .build();

        Libro creado = libroService.crearLibro(libro);

        assertNotNull(creado.getId());
        assertEquals("Cien años de soledad", creado.getTitulo());
        assertEquals(1, libroService.listarLibro().size());
    }

    @Test
    void obtenerLibro_DebeRetornarLibro_CuandoExiste() {
        Libro libro = Libro.builder()
                .titulo("19xx")
                .autor("FRancis")
                .anio(2025)
                .build();
        Libro guardado = libroService.crearLibro(libro);

        Optional<Libro> encontrado = libroService.obtenerLibro(guardado.getId());

        assertTrue(encontrado.isPresent());
        assertEquals("19xx", encontrado.get().getTitulo());
    }

    @Test
    void obtenerLibro_DebeRetornarVacio_CuandoNoExiste() {
        UUID idAzar = UUID.randomUUID();
        assertTrue(libroService.obtenerLibro(idAzar).isEmpty());
    }

    @Test
    void listarLibros_DebeRetornarTodosLosLibros() {
        libroService.crearLibro(Libro.builder().titulo("L1").autor("A1").build());
        libroService.crearLibro(Libro.builder().titulo("L2").autor("A2").build());

        List<Libro> lista = libroService.listarLibro();

        assertEquals(2, lista.size());
    }

    @Test
    void actualizarLibro_DebeModificarLibroExistente() {
        Libro libro = libroService.crearLibro(Libro.builder().titulo("Original").autor("A").build());

        Libro datosNuevos = Libro.builder()
                .titulo("Actualizado")
                .autor("A")
                .anio(2024)
                .build();

        Libro actualizado = libroService.actualizarLibro(libro.getId(), datosNuevos);

        assertEquals("Actualizado", actualizado.getTitulo());
        assertEquals(2024, actualizado.getAnio());
    }
}
