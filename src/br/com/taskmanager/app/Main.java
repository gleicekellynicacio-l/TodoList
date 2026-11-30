package br.com.taskmanager.app;

import br.com.taskmanager.controller.TaskManager;
import br.com.taskmanager.exceptions.OpcaoInvalidaException;
import br.com.taskmanager.model.Tarefa;
import br.com.taskmanager.model.TarefaPrioritaria;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TaskManager taskManager = new TaskManager();
        boolean executando = true;

        while (executando) {
            System.out.println("\n===== GERENCIADOR DE TAREFAS =====");
            System.out.println("1. Criar nova tarefa");
            System.out.println("2. Listar tarefas");
            System.out.println("3. Marcar tarefa como concluída");
            System.out.println("4. Remover tarefa");
            System.out.println("5. Sair");
            System.out.print("Escolha uma opção: ");

            try {
                int opcao = Integer.parseInt(scanner.nextLine());

                switch (opcao) {
                    case 1:
                        System.out.print("Título da tarefa: ");
                        String titulo = scanner.nextLine();
                        System.out.print("Descrição da tarefa: ");
                        String descricao = scanner.nextLine();

                        System.out.print("É uma tarefa prioritária? (S/N): ");
                        String ehPrioritaria = scanner.nextLine();

                        if (ehPrioritaria.equalsIgnoreCase("S")) {
                            System.out.print("Digite o nível de prioridade (Alta/Média/Baixa): ");
                            String prioridade = scanner.nextLine();
                            taskManager.adicionarTarefa(new TarefaPrioritaria(titulo, descricao, prioridade));
                        } else {
                            taskManager.adicionarTarefa(new Tarefa(titulo, descricao));
                        }
                        break;

                    case 2:
                        taskManager.listarTarefas();
                        break;

                    case 3:
                        taskManager.listarTarefas();
                        if (taskManager.temTarefas()) {
                            System.out.print("Digite o número da tarefa a concluir: ");
                            int numConcluir = Integer.parseInt(scanner.nextLine());
                            taskManager.concluirTarefa(numConcluir);
                        }
                        break;

                    case 4:
                        taskManager.listarTarefas();
                        if (taskManager.temTarefas()) {
                            System.out.print("Digite o número da tarefa a remover: ");
                            int numRemover = Integer.parseInt(scanner.nextLine());
                            taskManager.removerTarefa(numRemover);
                        }
                        break;

                    case 5:
                        executando = false;
                        System.out.println("Encerrando o programa...");
                        break;

                    default:
                        throw new OpcaoInvalidaException("Opção inválida! Escolha um valor entre 1 e 5.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Erro: Por favor, digite apenas números inteiros.");
            } catch (OpcaoInvalidaException e) {
                System.out.println("Erro de validação: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Ocorreu um erro inesperado: " + e.getMessage());
            }
        }

        scanner.close();
    }
}