package br.com.faculdade.tarefas.web;

import br.com.faculdade.tarefas.model.Tarefa;
import br.com.faculdade.tarefas.repository.TarefaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class TarefaControllerIntegrationTest {
    @Autowired MockMvc mvc;
    @Autowired TarefaRepository repository;

    @BeforeEach
    void limparBanco() { repository.deleteAll(); }

    @Test
    void executaCicloCrudPorHttp() throws Exception {
        mvc.perform(post("/tarefas").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"descricao\":\"Preparar relatório\",\"status\":\"PENDENTE\"}"))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"))
                .andExpect(jsonPath("$.descricao").value("Preparar relatório"));

        mvc.perform(get("/tarefas")).andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)));

        Tarefa criada = repository.findAll().get(0);
        mvc.perform(put("/tarefas/" + criada.getId()).contentType(MediaType.APPLICATION_JSON)
                        .content("{\"descricao\":\"Relatório enviado\",\"status\":\"CONCLUIDA\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("CONCLUIDA"));

        mvc.perform(delete("/tarefas/" + criada.getId())).andExpect(status().isNoContent());
        mvc.perform(get("/tarefas")).andExpect(status().isOk()).andExpect(jsonPath("$", hasSize(0)));
    }

    @Test
    void retornaErroParaDescricaoEmBranco() throws Exception {
        mvc.perform(post("/tarefas").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"descricao\":\"   \"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.erro").exists());
    }

    @Test
    void retorna404ParaTarefaInexistente() throws Exception {
        mvc.perform(put("/tarefas/999").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"descricao\":\"Nada\",\"status\":\"PENDENTE\"}"))
                .andExpect(status().isNotFound());
    }
}

