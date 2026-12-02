package com.appcloro.operaciones;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.hamcrest.Matchers.startsWith;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class AlertaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void listarAlertasFiltradasPorGranjaYResueltaDebeRetornar200() throws Exception {
        mockMvc.perform(get("/api/alertas")
                        .param("granja", "Granja Melipilla")
                        .param("resuelta", "false"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].granja").value("Granja Melipilla"))
                .andExpect(jsonPath("$[0].resuelta").value(false));
    }

    @Test
    void obtenerAlertaInexistenteDebeRetornar404() throws Exception {
        mockMvc.perform(get("/api/alertas/ALT-NO-EXISTE"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }

    @Test
    void crearAlertaValidaDebeRetornar201() throws Exception {
        String body = """
                {
                  "puntoId": "G1-P2",
                  "granja": "Granja Melipilla",
                  "galpon": "Galpón 2",
                  "nivelPpm": 1.50,
                  "tipoDesviacion": "Bajo",
                  "nivelGravedad": "Critico"
                }
                """;

        mockMvc.perform(post("/api/alertas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id", startsWith("ALT-")))
                .andExpect(jsonPath("$.puntoId").value("G1-P2"))
                .andExpect(jsonPath("$.resuelta").value(false));
    }

    @Test
    void crearAlertaConNivelNegativoDebeRetornar400() throws Exception {
        String body = """
                {
                  "puntoId": "G1-P2",
                  "granja": "Granja Melipilla",
                  "galpon": "Galpón 2",
                  "nivelPpm": -1.0,
                  "tipoDesviacion": "Bajo",
                  "nivelGravedad": "Critico"
                }
                """;

        mockMvc.perform(post("/api/alertas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400));
    }

    @Test
    void resolverAlertaDebeCambiarResueltaATrue() throws Exception {
        mockMvc.perform(patch("/api/alertas/ALT-1/resolver"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("ALT-1"))
                .andExpect(jsonPath("$.resuelta").value(true));
    }
}