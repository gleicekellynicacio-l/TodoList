package br.com.taskmanager.dao;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

import br.com.taskmanager.model.Tarefa;

class TarefaDAOTest {

    private Connection conexao;
    private TarefaDAO tarefaDAO;

    @BeforeEach
    void configurar() throws SQLException {
        conexao = DriverManager.getConnection(
                "jdbc:sqlite:file:tasktest?mode=memory&cache=shared"
        );

        tarefaDAO = new TarefaDAO(() ->
                DriverManager.getConnection(
                        "jdbc:sqlite:file:tasktest?mode=memory&cache=shared"
                )
        );
    }

    @AfterEach
    void finalizar() throws SQLException {
        conexao.close();
    }

    @Test
    void deveInserirTarefa() {
        tarefaDAO.criarTabela();

        int id = tarefaDAO.inserir("Estudar Java", "Revisar JDBC");

        assertTrue(id > 0);

        var tarefas = tarefaDAO.listarTarefas();

        assertEquals(1, tarefas.size());
        assertEquals("Estudar Java", tarefas.get(0).getTitulo());
        assertEquals("Revisar JDBC", tarefas.get(0).getDescricao());
        assertFalse(tarefas.get(0).isConcluida());
    }

    @Test
    void deveConcluirTarefa() {
        tarefaDAO.criarTabela();

        int id = tarefaDAO.inserir("Estudar Java", "Revisar JDBC");

        tarefaDAO.concluir(id);

        var tarefas = tarefaDAO.listarTarefas();

        assertEquals(1, tarefas.size());
        assertTrue(tarefas.get(0).isConcluida());
    }

    @Test
    void deveAtualizarTarefa() {
        tarefaDAO.criarTabela();

        int id = tarefaDAO.inserir("Estudar Java", "Revisar JDBC");

        tarefaDAO.atualizar(id, "Estudar SQL", "Revisar consultas");

        var tarefas = tarefaDAO.listarTarefas();

        assertEquals(1, tarefas.size());
        assertEquals("Estudar SQL", tarefas.get(0).getTitulo());
        assertEquals("Revisar consultas", tarefas.get(0).getDescricao());
    }

    @Test
    void deveExcluirTarefa() {
        tarefaDAO.criarTabela();

        int id = tarefaDAO.inserir("Estudar Java", "Revisar JDBC");

        tarefaDAO.excluir(id);

        var tarefas = tarefaDAO.listarTarefas();

        assertTrue(tarefas.isEmpty());
    }

    @Test
    void deveInserirTarefasEmLoteComCommit() throws SQLException {
        tarefaDAO.criarTabela();

        List<Tarefa> tarefasParaInserir = List.of(
                new Tarefa("Estudar Java", "POO"),
                new Tarefa("Estudar SQL", "Consultas")
        );

        tarefaDAO.inserirEmLote(tarefasParaInserir);

        var tarefas = tarefaDAO.listarTarefas();

        assertEquals(2, tarefas.size());
    }

    @Test
    void deveDesfazerLoteQuandoInsercaoFalha() {
        tarefaDAO.criarTabela();

        List<Tarefa> tarefasParaInserir = List.of(
                new Tarefa("Tarefa válida", "Descrição"),
                new Tarefa(null, "Tarefa inválida")
        );

        assertThrows(SQLException.class, () ->
                tarefaDAO.inserirEmLote(tarefasParaInserir)
        );

        assertTrue(tarefaDAO.listarTarefas().isEmpty());
    }
}