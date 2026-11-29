package br.com.faculdade.tarefas.repository;

import br.com.faculdade.tarefas.model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> { }

