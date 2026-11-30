package br.com.taskmanager.dao;

import java.sql.Connection;
import java.sql.SQLException;

@FunctionalInterface
public interface ConnectionProvider {
    Connection conectar() throws SQLException;
}