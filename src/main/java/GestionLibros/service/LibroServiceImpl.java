package GestionLibros.service;

import GestionLibros.entidad.Libro;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class LibroServiceImpl implements LibroService {

    private final List<Libro> catalog = new ArrayList<>();

    @Override
    public Libro crearLibro(Libro libro) {
        if (libro.getId() == null) {
            libro.setId(UUID.randomUUID());
        }
        catalog.add(libro);
        return libro;
    }

    @Override
    public List<Libro> listarLibro() {
        return new ArrayList<>(catalog);
    }

    @Override
    public Optional<Libro> obtenerLibro(UUID id) {
        return catalog.stream()
                .filter(libro -> libro.getId().equals(id))
                .findFirst();
    }

    @Override
    public Libro actualizarLibro(UUID id, Libro libroActualizado) {
        return obtenerLibro(id).map(libroExistente -> {
            libroExistente.setTitulo(libroActualizado.getTitulo());
            libroExistente.setAutor(libroActualizado.getAutor());
            libroExistente.setAnio(libroActualizado.getAnio());
            libroExistente.setGenero(libroActualizado.getGenero());
            return libroExistente;
        }).orElse(null);
    }
}
