package br.com.faculdade.tarefas.service;

import br.com.faculdade.tarefas.model.StatusTarefa;
import br.com.faculdade.tarefas.model.Tarefa;
import br.com.faculdade.tarefas.repository.TarefaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TarefaServiceTest {
    @Mock TarefaRepository repository;
    @InjectMocks TarefaService service;

    @Test
    void criaTarefaComStatusPadrao() {
        when(repository.save(any(Tarefa.class))).thenAnswer(invocation -> invocation.getArgument(0));
        Tarefa criada = service.criar("Estudar Spring", null);
        assertEquals("Estudar Spring", criada.getDescricao());
        assertEquals(StatusTarefa.PENDENTE, criada.getStatus());
    }

    @Test
    void listaTarefasDoRepositorio() {
        when(repository.findAll()).thenReturn(List.of(new Tarefa("Ler", StatusTarefa.PENDENTE)));
        assertEquals(1, service.listar().size());
    }

    @Test
    void atualizaTarefaExistente() {
        Tarefa existente = new Tarefa("Rascunho", StatusTarefa.PENDENTE);
        when(repository.findById(8L)).thenReturn(Optional.of(existente));
        when(repository.save(existente)).thenReturn(existente);
        Tarefa atualizada = service.atualizar(8L, "Entrega", StatusTarefa.CONCLUIDA);
        assertEquals("Entrega", atualizada.getDescricao());
        assertEquals(StatusTarefa.CONCLUIDA, atualizada.getStatus());
    }

    @Test
    void rejeitaAtualizacaoDeIdInexistente() {
        when(repository.findById(9L)).thenReturn(Optional.empty());
        assertThrows(TarefaNaoEncontradaException.class,
                () -> service.atualizar(9L, "Entrega", StatusTarefa.PENDENTE));
    }

    @Test
    void excluiTarefaExistente() {
        when(repository.existsById(3L)).thenReturn(true);
        service.excluir(3L);
        verify(repository).deleteById(3L);
    }
}

