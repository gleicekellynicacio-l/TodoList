
package br.com.taskmanager.app;

import br.com.taskmanager.dao.TarefaDAO;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class TaskManagerApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        new TarefaDAO().criarTabela();

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/TaskManager.fxml")
        );

        Parent root = loader.load();

        Scene scene = new Scene(root);
        scene.getStylesheets().add(
                getClass().getResource("/style.css").toExternalForm()
        );

        stage.setTitle("TaskManager - Gerenciador de Tarefas");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
