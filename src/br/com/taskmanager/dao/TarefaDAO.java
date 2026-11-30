package br.com.taskmanager.dao;

import br.com.taskmanager.database.Conexao;
import br.com.taskmanager.model.Tarefa;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TarefaDAO {

    private final ConnectionProvider connectionProvider;

    public TarefaDAO() {
        this(Conexao::conectar);
    }

    public TarefaDAO(ConnectionProvider connectionProvider) {
        this.connectionProvider = connectionProvider;
    }

    // Criar tabela
    public void criarTabela() {
        String sql = """
                CREATE TABLE IF NOT EXISTS tarefas (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    titulo TEXT NOT NULL,
                    descricao TEXT NOT NULL,
                    concluida INTEGER DEFAULT 0
                )
                """;

        try (Connection conexao = connectionProvider.conectar();
             PreparedStatement prepared = conexao.prepareStatement(sql)) {

            prepared.execute();
            System.out.println("Tabela verificada com sucesso.");

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao criar tabela.", e);
        }
    }

    // Inserir tarefa
    public int inserir(String titulo, String descricao) {
        String sql = """
                INSERT INTO tarefas (titulo, descricao, concluida)
                VALUES (?, ?, 0)
                """;

        try (Connection conexao = connectionProvider.conectar();
             PreparedStatement prepared = conexao.prepareStatement(
                     sql,
                     java.sql.Statement.RETURN_GENERATED_KEYS
             )) {

            prepared.setString(1, titulo);
            prepared.setString(2, descricao);

            prepared.executeUpdate();

            try (ResultSet resultado = prepared.getGeneratedKeys()) {
                if (resultado.next()) {
                    return resultado.getInt(1);
                }
            }

            return -1;

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir tarefa.", e);
        }
    }

    // Listar tarefas
    public List<Tarefa> listarTarefas() {
        List<Tarefa> tarefas = new ArrayList<>();

        String sql = "SELECT * FROM tarefas ORDER BY id";

        try (Connection conexao = connectionProvider.conectar();
             PreparedStatement prepared = conexao.prepareStatement(sql);
             ResultSet resultado = prepared.executeQuery()) {

            while (resultado.next()) {
                Tarefa tarefa = new Tarefa(
                        resultado.getInt("id"),
                        resultado.getString("titulo"),
                        resultado.getString("descricao"),
                        resultado.getInt("concluida") == 1
                );

                tarefas.add(tarefa);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar tarefas.", e);
        }

        return tarefas;
    }

    // Concluir tarefa
    public void concluir(int id) {
        String sql = "UPDATE tarefas SET concluida = 1 WHERE id = ?";

        try (Connection conexao = connectionProvider.conectar();
             PreparedStatement prepared = conexao.prepareStatement(sql)) {

            prepared.setInt(1, id);
            prepared.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao concluir tarefa.", e);
        }
    }

    // Atualizar tarefa
    public void atualizar(int id, String titulo, String descricao) {
        String sql = """
                UPDATE tarefas
                SET titulo = ?, descricao = ?
                WHERE id = ?
                """;

        try (Connection conexao = connectionProvider.conectar();
             PreparedStatement prepared = conexao.prepareStatement(sql)) {

            prepared.setString(1, titulo);
            prepared.setString(2, descricao);
            prepared.setInt(3, id);

            prepared.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar tarefa.", e);
        }
    }

    // Excluir tarefa
    public void excluir(int id) {
        String sql = "DELETE FROM tarefas WHERE id = ?";

        try (Connection conexao = connectionProvider.conectar();
             PreparedStatement prepared = conexao.prepareStatement(sql)) {

            prepared.setInt(1, id);
            prepared.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao excluir tarefa.", e);
        }
    }

    // Inserir várias tarefas usando transação
    public void inserirEmLote(List<Tarefa> tarefas) throws SQLException {
        String sql = """
                INSERT INTO tarefas (titulo, descricao, concluida)
                VALUES (?, ?, 0)
                """;

        try (Connection conexao = connectionProvider.conectar()) {

            conexao.setAutoCommit(false);

            try (PreparedStatement prepared = conexao.prepareStatement(sql)) {

                for (Tarefa tarefa : tarefas) {
                    prepared.setString(1, tarefa.getTitulo());
                    prepared.setString(2, tarefa.getDescricao());
                    prepared.addBatch();
                }

                prepared.executeBatch();
                conexao.commit();

            } catch (SQLException e) {
                conexao.rollback();
                throw e;
            }
        }
    }

    // Interface para permitir conexão personalizada nos testes
    @FunctionalInterface
    public interface ConnectionProvider {
        Connection conectar() throws SQLException;
    }
}