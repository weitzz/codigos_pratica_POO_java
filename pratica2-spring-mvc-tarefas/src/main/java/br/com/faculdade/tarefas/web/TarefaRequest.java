package br.com.faculdade.tarefas.web;

import br.com.faculdade.tarefas.model.StatusTarefa;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** Dados aceitos para criar ou atualizar uma tarefa. */
@Schema(name = "TarefaRequest", description = "Dados de entrada de uma tarefa")
public record TarefaRequest(
        @Schema(description = "Descrição não vazia, com até 240 caracteres", example = "Estudar OpenAPI")
        @NotBlank(message = "A descrição é obrigatória")
        @Size(max = 240, message = "A descrição deve ter no máximo 240 caracteres")
        String descricao,
        @Schema(description = "Situação da tarefa; se omitida na criação, será PENDENTE",
                allowableValues = {"PENDENTE", "CONCLUIDA"}, example = "PENDENTE")
        StatusTarefa status
) { }

