
package br.com.taskmanager.app;

import br.com.taskmanager.dao.TarefaDAO;
import br.com.taskmanager.model.Tarefa;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.beans.property.ReadOnlyStringWrapper;

import java.util.List;

public class TaskManagerController {

    private final TarefaDAO tarefaDAO = new TarefaDAO();

    @FXML
    private TextField campoTarefa;

    @FXML
    private TextArea campoDescricao;

    @FXML
    private ListView<Tarefa> listaTarefas;

    @FXML
    private TableView<Tarefa> tabelaTarefas;

    @FXML
    private CheckBox mostrarConcluidas;

    private final ObservableList<Tarefa> todasTarefas =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        try {
            tarefaDAO.criarTabela();

            configurarLista();
            configurarTabela();
            carregarTarefas();

        } catch (Exception e) {
            e.printStackTrace();
            mostrarAlerta("Erro", "Não foi possível carregar as tarefas.");
        }
    }

    private void configurarLista() {
        listaTarefas.setCellFactory(param -> new ListCell<>() {
            @Override
            protected void updateItem(Tarefa tarefa, boolean vazio) {
                super.updateItem(tarefa, vazio);

                if (vazio || tarefa == null) {
                    setText(null);
                } else {
                    setText(tarefa.toString());
                }
            }
        });
    }

    private void configurarTabela() {
        TableColumn<Tarefa, String> colunaTitulo =
                new TableColumn<>("Título");

        colunaTitulo.setCellValueFactory(data ->
                new ReadOnlyStringWrapper(data.getValue().getTitulo()));

        TableColumn<Tarefa, String> colunaDescricao =
                new TableColumn<>("Descrição");

        colunaDescricao.setCellValueFactory(data ->
                new ReadOnlyStringWrapper(data.getValue().getDescricao()));

        TableColumn<Tarefa, String> colunaStatus =
                new TableColumn<>("Status");

        colunaStatus.setCellValueFactory(data ->
                new ReadOnlyStringWrapper(
                        data.getValue().isConcluida()
                                ? "Concluída"
                                : "Pendente"
                ));

        tabelaTarefas.getColumns().addAll(
                colunaTitulo,
                colunaDescricao,
                colunaStatus
        );

        tabelaTarefas.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY
        );
    }

    private void carregarTarefas() {
        todasTarefas.setAll(tarefaDAO.listarTarefas());
        atualizarExibicao();
    }

    private void atualizarExibicao() {
        List<Tarefa> tarefasFiltradas;

        if (mostrarConcluidas != null && mostrarConcluidas.isSelected()) {
            tarefasFiltradas = todasTarefas.stream()
                    .filter(Tarefa::isConcluida)
                    .toList();
        } else {
            tarefasFiltradas = todasTarefas.stream()
                    .filter(tarefa -> !tarefa.isConcluida())
                    .toList();
        }

        listaTarefas.getItems().setAll(tarefasFiltradas);
        tabelaTarefas.getItems().setAll(tarefasFiltradas);
    }

    @FXML
    public void adicionarTarefa() {
        String titulo = campoTarefa.getText().trim();
        String descricao = campoDescricao.getText().trim();

        if (titulo.isEmpty()) {
            mostrarAlerta("Validação", "Digite o título da tarefa.");
            return;
        }

        int id = tarefaDAO.inserir(titulo, descricao);

        if (id != -1) {
            Tarefa novaTarefa = new Tarefa(
                    id,
                    titulo,
                    descricao,
                    false
            );

            todasTarefas.add(novaTarefa);
            atualizarExibicao();

            campoTarefa.clear();
            campoDescricao.clear();
        }
    }

    @FXML
    public void concluirTarefa() {
        Tarefa tarefaSelecionada =
                listaTarefas.getSelectionModel().getSelectedItem();

        if (tarefaSelecionada == null) {
            mostrarAlerta("Seleção", "Selecione uma tarefa.");
            return;
        }

        if (!tarefaSelecionada.isConcluida()) {
            tarefaSelecionada.concluir();

            tarefaDAO.concluir(tarefaSelecionada.getId());

            atualizarExibicao();
        }
    }

    @FXML
    public void excluirTarefa() {
        Tarefa tarefaSelecionada =
                listaTarefas.getSelectionModel().getSelectedItem();

        if (tarefaSelecionada == null) {
            mostrarAlerta("Seleção", "Selecione uma tarefa.");
            return;
        }

        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);

        alerta.setTitle("Confirmar exclusão");
        alerta.setHeaderText("Excluir tarefa");
        alerta.setContentText("Deseja realmente excluir esta tarefa?");

        ButtonType resultado = alerta.showAndWait().orElse(
                ButtonType.CANCEL
        );

        if (resultado == ButtonType.OK) {
            tarefaDAO.excluir(tarefaSelecionada.getId());

            todasTarefas.remove(tarefaSelecionada);
            atualizarExibicao();
        }
    }

    @FXML
    public void editarTarefa() {
        Tarefa tarefaSelecionada =
                listaTarefas.getSelectionModel().getSelectedItem();

        if (tarefaSelecionada == null) {
            mostrarAlerta("Seleção", "Selecione uma tarefa.");
            return;
        }

        TextInputDialog dialogTitulo = new TextInputDialog(
                tarefaSelecionada.getTitulo()
        );

        dialogTitulo.setTitle("Editar tarefa");
        dialogTitulo.setHeaderText("Alterar título");
        dialogTitulo.setContentText("Novo título:");

        dialogTitulo.showAndWait().ifPresent(novoTitulo -> {

            String titulo = novoTitulo.trim();

            if (titulo.isEmpty()) {
                mostrarAlerta("Validação", "O título não pode ficar vazio.");
                return;
            }

            TextInputDialog dialogDescricao = new TextInputDialog(
                    tarefaSelecionada.getDescricao()
            );

            dialogDescricao.setTitle("Editar tarefa");
            dialogDescricao.setHeaderText("Alterar descrição");
            dialogDescricao.setContentText("Nova descrição:");

            dialogDescricao.showAndWait().ifPresent(novaDescricao -> {

                String descricao = novaDescricao.trim();

                tarefaDAO.atualizar(
                        tarefaSelecionada.getId(),
                        titulo,
                        descricao
                );

                Tarefa tarefaAtualizada = new Tarefa(
                        tarefaSelecionada.getId(),
                        titulo,
                        descricao,
                        tarefaSelecionada.isConcluida()
                );

                int indice = todasTarefas.indexOf(tarefaSelecionada);

                if (indice >= 0) {
                    todasTarefas.set(indice, tarefaAtualizada);
                }

                atualizarExibicao();
            });
        });
    }

    @FXML
    public void filtrarTarefas() {
        atualizarExibicao();
    }

    private void mostrarAlerta(String titulo, String mensagem) {
        Alert alerta = new Alert(Alert.AlertType.WARNING);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensagem);
        alerta.showAndWait();
    }
}
