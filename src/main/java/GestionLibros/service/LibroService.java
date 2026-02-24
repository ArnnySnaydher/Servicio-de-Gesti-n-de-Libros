package GestionLibros.service;

import GestionLibros.entidad.Libro;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface LibroService {

    Libro crearLibro(Libro libro);

    List<Libro> listarLibro();

    Optional<Libro> obtenerLibro(UUID id);

    Libro actualizarLibro(UUID id, Libro libro);

}
