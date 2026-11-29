package br.com.faculdade.tarefas.service;

import br.com.faculdade.tarefas.model.StatusTarefa;
import br.com.faculdade.tarefas.model.Tarefa;
import br.com.faculdade.tarefas.repository.TarefaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class TarefaService {
    private final TarefaRepository repository;

    public TarefaService(TarefaRepository repository) {
        this.repository = repository;
    }

    public Tarefa criar(String descricao, StatusTarefa status) {
        return repository.save(new Tarefa(descricao, status == null ? StatusTarefa.PENDENTE : status));
    }

    @Transactional(readOnly = true)
    public List<Tarefa> listar() {
        return repository.findAll();
    }

    public Tarefa atualizar(Long id, String descricao, StatusTarefa status) {
        Tarefa tarefa = repository.findById(id).orElseThrow(() -> new TarefaNaoEncontradaException(id));
        tarefa.setDescricao(descricao);
        tarefa.setStatus(status);
        return repository.save(tarefa);
    }

    public void excluir(Long id) {
        if (!repository.existsById(id)) throw new TarefaNaoEncontradaException(id);
        repository.deleteById(id);
    }
}

