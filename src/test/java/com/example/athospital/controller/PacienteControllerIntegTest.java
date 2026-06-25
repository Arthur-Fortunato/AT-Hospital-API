package com.example.athospital.controller;

import com.example.athospital.dto.response.PacienteResponseDTO;
import com.example.athospital.repository.PacienteRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import static org.hamcrest.Matchers.hasSize;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;

@SpringBootTest
@AutoConfigureMockMvc
class PacienteControllerIntegTest {
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private PacienteRepository pacienteRepository;
    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void limparBanco() {
        pacienteRepository.deleteAll();
    }

    @Test
    void deveCadastrarPacienteUsandoAPI() throws Exception {
        String json = """
                {
                    "nome": "Arthur",
                    "cpf": "12345678901",
                    "dataNascimento": "2004-02-02",
                    "telefone": "21912345678"
                }
                """;

        mockMvc.perform(post("/pacientes").with(httpBasic("admin", "123456789")).contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.nome").value("Arthur"))
                .andExpect(jsonPath("$.cpf").value("12345678901"))
                .andExpect(jsonPath("$.dataNascimento").value("2004-02-02"))
                .andExpect(jsonPath("$.telefone").value("21912345678"));
        assertEquals(1, pacienteRepository.count());
    }

    @Test
    void deveBuscarPacienteCadastradoPorId() throws Exception {
        String json = """
                {
                    "nome": "Arthur",
                    "cpf": "12345678901",
                    "dataNascimento": "2004-02-02",
                    "telefone": "21912345678"
                }
                """;

        PacienteResponseDTO response = objectMapper.readValue(mockMvc.perform(post("/pacientes").with(httpBasic("admin", "123456789")).contentType(MediaType.APPLICATION_JSON).content(json))
                .andReturn()
                .getResponse()
                .getContentAsString(),
                PacienteResponseDTO.class
        );
        Long id = response.getId();

        mockMvc.perform(get("/pacientes/" + id).with(httpBasic("admin", "123456789")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id))
                .andExpect(jsonPath("$.nome").value("Arthur"))
                .andExpect(jsonPath("$.cpf").value("12345678901"));
    }

    @Test
    void deveListarTodosOsPacientes() throws Exception {
        String json = """
                {
                    "nome": "Arthur",
                    "cpf": "12345678901",
                    "dataNascimento": "2004-02-02",
                    "telefone": "21912345678"
                }
                """;

        String json2 = """
                {
                    "nome": "Luiza",
                    "cpf": "10987654321",
                    "dataNascimento": "2000-01-10",
                    "telefone": "21987654321"
                }
                """;

        mockMvc.perform(post("/pacientes").with(httpBasic("admin", "123456789")).contentType(MediaType.APPLICATION_JSON).content(json));
        mockMvc.perform(post("/pacientes").with(httpBasic("admin", "123456789")).contentType(MediaType.APPLICATION_JSON).content(json2));
        mockMvc.perform(get("/pacientes").with(httpBasic("admin", "123456789")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].id").exists())
                .andExpect(jsonPath("$[0].nome").exists())
                .andExpect(jsonPath("$[0].cpf").exists())
                .andExpect(jsonPath("$[0].dataNascimento").exists())
                .andExpect(jsonPath("$[0].telefone").exists());
    }

    @Test
    void deveExcluirPacientePorId() throws Exception {
        String json = """
                {
                    "nome": "Arthur",
                    "cpf": "12345678901",
                    "dataNascimento": "2004-02-02",
                    "telefone": "21912345678"
                }
                """;

        PacienteResponseDTO response = objectMapper.readValue(mockMvc.perform(post("/pacientes").with(httpBasic("admin", "123456789")).contentType(MediaType.APPLICATION_JSON).content(json))
                .andReturn()
                .getResponse()
                .getContentAsString(),
                PacienteResponseDTO.class
        );
        Long id = response.getId();

        mockMvc.perform(delete("/pacientes/" + id).with(httpBasic("admin", "123456789"))).andExpect(status().isNoContent());
        assertEquals(0, pacienteRepository.count());
    }

    @Test
    void deveBloquearAcessoSemEstarAutenticado() throws Exception {
        mockMvc.perform(get("/pacientes")).andExpect(status().isUnauthorized());
    }
}