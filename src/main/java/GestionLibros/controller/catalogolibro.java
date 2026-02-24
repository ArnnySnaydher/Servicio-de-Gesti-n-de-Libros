package GestionLibros.controller;

import GestionLibros.entidad.Libro;
import GestionLibros.service.LibroService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/v1")
public class catalogolibro {

    private final LibroService libroService;

    public catalogolibro(LibroService libroService) {
        this.libroService = libroService;
    }

    @PostMapping(value = "/crear")
    public ResponseEntity<Libro> crearLibro(@Valid @RequestBody Libro libro) {
        return new ResponseEntity<>(libroService.crearLibro(libro), HttpStatus.CREATED);
    }

    @GetMapping(value = "/lista")
    public ResponseEntity<List<Libro>> listaLibro() {
        return new ResponseEntity<>(libroService.listarLibro(), org.springframework.http.HttpStatus.OK);
    }

    @GetMapping(value = "/obtener/{id}")
    public ResponseEntity<Libro> obtenerLibro(@PathVariable UUID id) {
        return libroService.obtenerLibro(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping(value = "/actualizar/{id}")
    public ResponseEntity<Libro> updateLibro(@PathVariable UUID id, @Valid @RequestBody Libro libro) {
        Libro actualizado = libroService.actualizarLibro(id, libro);
        return actualizado != null ? ResponseEntity.ok(actualizado) : ResponseEntity.notFound().build();
    }
}
