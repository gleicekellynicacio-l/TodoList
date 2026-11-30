package br.com.taskmanager.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TarefaTest {

    @Test
    void deveCriarTarefaComoNaoConcluida() {
        Tarefa tarefa = new Tarefa("Estudar", "Estudar Java");

        assertEquals("Estudar", tarefa.getTitulo());
        assertEquals("Estudar Java", tarefa.getDescricao());
        assertFalse(tarefa.isConcluida());
    }

    @Test
    void deveConcluirTarefa() {
        Tarefa tarefa = new Tarefa("Estudar", "Estudar Java");

        tarefa.concluir();

        assertTrue(tarefa.isConcluida());
    }
}