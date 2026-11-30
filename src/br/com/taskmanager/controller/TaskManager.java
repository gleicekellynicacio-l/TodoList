package br.com.taskmanager.controller;

import br.com.taskmanager.exceptions.OpcaoInvalidaException;
import br.com.taskmanager.model.Tarefa;

import java.util.ArrayList;
import java.util.List;

public class TaskManager {
    private List<Tarefa> tarefas;

    public TaskManager() {
        this.tarefas = new ArrayList<>();
    }

    public void adicionarTarefa(Tarefa tarefa) {
        tarefas.add(tarefa);
        System.out.println("Tarefa adicionada com sucesso!");
    }

    public void listarTarefas() {
        if (tarefas.isEmpty()) {
            System.out.println("Nenhuma tarefa cadastrada.");
            return;
        }
        System.out.println("\n--- LISTA DE TAREFAS ---");
        for (int i = 0; i < tarefas.size(); i++) {
            System.out.println((i + 1) + ". " + tarefas.get(i));
        }
    }

    public void concluirTarefa(int indice) throws OpcaoInvalidaException {
        validarIndice(indice);
        tarefas.get(indice - 1).concluir();
        System.out.println("Tarefa marcada como concluída!");
    }

    public void removerTarefa(int indice) throws OpcaoInvalidaException {
        validarIndice(indice);
        Tarefa removida = tarefas.remove(indice - 1);
        System.out.println("Tarefa '" + removida.getTitulo() + "' removida com sucesso!");
    }

    private void validarIndice(int indice) throws OpcaoInvalidaException {
        if (tarefas.isEmpty()) {
            throw new OpcaoInvalidaException("A lista de tarefas está vazia.");
        }
        if (indice < 1 || indice > tarefas.size()) {
            throw new OpcaoInvalidaException("Número de tarefa inválido!");
        }
    }

    public boolean temTarefas() {
        return !tarefas.isEmpty();
    }
}