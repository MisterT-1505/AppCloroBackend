package com.appcloro.operaciones;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.transaction.annotation.Transactional;

import static org.hamcrest.Matchers.startsWith;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class AccionCorrectivaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void flujoCompletoCrudYValidacionSupervisor() throws Exception {
        String crearBody = """
                {
                  "alertaId": "ALT-1",
                  "puntoId": "G1-P1",
                  "descripcion": "Ajuste de bomba dosificadora",
                  "responsable": "Carlos Operario",
                  "nuevoNivelPpm": 3.8
                }
                """;

        MvcResult creado = mockMvc.perform(post("/api/acciones")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(crearBody))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id", startsWith("ACC-")))
                .andExpect(jsonPath("$.validadaPorSupervisor").value(false))
                .andReturn();

        JsonNode json = objectMapper.readTree(creado.getResponse().getContentAsString());
        String id = json.get("id").asText();

        mockMvc.perform(get("/api/acciones")
                        .param("puntoId", "G1-P1")
                        .param("alertaId", "ALT-1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(id));

        mockMvc.perform(get("/api/acciones/" + id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id));

        String actualizarBody = """
                {
                  "alertaId": "ALT-1",
                  "puntoId": "G1-P1",
                  "descripcion": "Limpieza de filtro y recalibracion",
                  "responsable": "Carlos Operario",
                  "nuevoNivelPpm": 4.2
                }
                """;

        mockMvc.perform(put("/api/acciones/" + id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(actualizarBody))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nuevoNivelPpm").value(4.2))
                .andExpect(jsonPath("$.descripcion").value("Limpieza de filtro y recalibracion"));

        mockMvc.perform(patch("/api/acciones/" + id + "/validar"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.validadaPorSupervisor").value(true));

        mockMvc.perform(delete("/api/acciones/" + id))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/acciones/" + id))
                .andExpect(status().isNotFound());
    }

    @Test
    void crearAccionConCamposVaciosDebeRetornar400() throws Exception {
        mockMvc.perform(post("/api/acciones")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400));
    }

    @Test
    void eliminarAccionInexistenteDebeRetornar404() throws Exception {
        mockMvc.perform(delete("/api/acciones/ACC-NO-EXISTE"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }
}