package br.com.faculdade.tarefas.web;

import br.com.faculdade.tarefas.model.StatusTarefa;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TarefaRequest(
        @NotBlank(message = "A descrição é obrigatória")
        @Size(max = 240, message = "A descrição deve ter no máximo 240 caracteres")
        String descricao,
        StatusTarefa status
) { }

