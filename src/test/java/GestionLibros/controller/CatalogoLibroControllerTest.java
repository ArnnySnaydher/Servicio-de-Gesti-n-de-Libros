package GestionLibros.controller;

import GestionLibros.entidad.Libro;
import GestionLibros.service.LibroService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;
import java.util.Arrays;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(catalogolibro.class)
class CatalogoLibroControllerTest {

        @Autowired
        private MockMvc mockMvc;

        @MockitoBean
        private LibroService libroService;

        @Autowired
        private ObjectMapper objectMapper;

        @Test
        void crearLibro_DebeRetornarCreated() throws Exception {
                Libro libro = Libro.builder()
                                .titulo("Test")
                                .autor("Author")
                                .anio(2021)
                                .build();

                when(libroService.crearLibro(any(Libro.class))).thenReturn(libro);

                mockMvc.perform(post("/v1/crear")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(libro)))
                                .andExpect(status().isCreated())
                                .andExpect(jsonPath("$.titulo").value("Test"));
        }

        @Test
        void crearLibro_DebeRetornarBadRequest_CuandoFaltanDatos() throws Exception {
                Libro libroInvalido = Libro.builder()
                                .titulo("") // Titulo vacio
                                .autor("")
                                .build();

                mockMvc.perform(post("/v1/crear")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(libroInvalido)))
                                .andExpect(status().isBadRequest());
        }

        @Test
        void listaLibro_DebeRetornarLista() throws Exception {
                Libro l1 = Libro.builder().titulo("L1").build();
                when(libroService.listarLibro()).thenReturn(Arrays.asList(l1));

                mockMvc.perform(get("/v1/lista"))
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$[0].titulo").value("L1"));
        }

        @Test
        void obtenerLibro_DebeRetornarLibro() throws Exception {
                UUID id = UUID.randomUUID();
                Libro libro = Libro.builder().id(id).titulo("Encontrado").build();
                when(libroService.obtenerLibro(id)).thenReturn(Optional.of(libro));

                mockMvc.perform(get("/v1/obtener/{id}", id))
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$.titulo").value("Encontrado"));
        }
}
