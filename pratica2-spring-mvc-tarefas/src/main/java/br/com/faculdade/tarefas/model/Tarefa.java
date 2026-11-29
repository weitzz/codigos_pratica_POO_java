package br.com.faculdade.tarefas.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tarefas")
public class Tarefa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 240)
    private String descricao;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private StatusTarefa status;

    protected Tarefa() { }

    public Tarefa(String descricao, StatusTarefa status) {
        this.descricao = descricao;
        this.status = status;
    }

    public Long getId() { return id; }
    public String getDescricao() { return descricao; }
    public StatusTarefa getStatus() { return status; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public void setStatus(StatusTarefa status) { this.status = status; }
}

