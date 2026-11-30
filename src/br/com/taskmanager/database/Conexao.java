package br.com.taskmanager.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

    private static final String URL = "jdbc:sqlite:tasks.db";

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL);
    }
}