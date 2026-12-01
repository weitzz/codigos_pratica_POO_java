package br.com.faculdade.tarefas.web;

import br.com.faculdade.tarefas.model.StatusTarefa;
import br.com.faculdade.tarefas.model.Tarefa;
import br.com.faculdade.tarefas.service.TarefaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

/** Endpoints REST do catálogo de tarefas. */
@RestController
@RequestMapping("/tarefas")
@Tag(name = "Tarefas", description = "Operações de cadastro e manutenção de tarefas")
public class TarefaController {
    private final TarefaService service;

    public TarefaController(TarefaService service) {
        this.service = service;
    }

    /** Cria uma tarefa e informa sua URI no cabeçalho Location. */
    @PostMapping
    @Operation(summary = "Criar tarefa", description = "Cadastra tarefa; status omitido assume PENDENTE.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Tarefa criada"),
            @ApiResponse(responseCode = "400", description = "Descrição inválida")
    })
    public ResponseEntity<Tarefa> criar(@Valid @RequestBody TarefaRequest request) {
        Tarefa criada = service.criar(request.descricao(), request.status());
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(criada.getId()).toUri();
        return ResponseEntity.created(location).body(criada);
    }

    /** Retorna todas as tarefas cadastradas. */
    @GetMapping
    @Operation(summary = "Listar tarefas")
    @ApiResponse(responseCode = "200", description = "Lista de tarefas")
    public List<Tarefa> listar() {
        return service.listar();
    }

    /** Substitui a descrição e o status da tarefa identificada. */
    @PutMapping("/{id}")
    @Operation(summary = "Atualizar tarefa")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Tarefa atualizada"),
            @ApiResponse(responseCode = "400", description = "Descrição inválida"),
            @ApiResponse(responseCode = "404", description = "Tarefa não encontrada")
    })
    public Tarefa atualizar(@Parameter(description = "Identificador da tarefa", example = "1")
                            @PathVariable Long id, @Valid @RequestBody TarefaRequest request) {
        StatusTarefa status = request.status() == null ? StatusTarefa.PENDENTE : request.status();
        return service.atualizar(id, request.descricao(), status);
    }

    /** Exclui a tarefa informada, sem corpo na resposta. */
    @DeleteMapping("/{id}")
    @Operation(summary = "Excluir tarefa")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Tarefa excluída"),
            @ApiResponse(responseCode = "404", description = "Tarefa não encontrada")
    })
    public ResponseEntity<Void> excluir(
            @Parameter(description = "Identificador da tarefa", example = "1") @PathVariable Long id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }
}

