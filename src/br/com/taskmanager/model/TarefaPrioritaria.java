package br.com.taskmanager.model;

public class TarefaPrioritaria extends Tarefa {
    private String nivelPrioridade;

    public TarefaPrioritaria(String titulo, String descricao, String nivelPrioridade) {
        super(titulo, descricao);
        this.nivelPrioridade = nivelPrioridade;
    }

    public String getNivelPrioridade() {
        return nivelPrioridade;
    }

    @Override
    public String toString() {
        return super.toString() + " [PRIORIDADE: " + nivelPrioridade.toUpperCase() + "]";
    }
}