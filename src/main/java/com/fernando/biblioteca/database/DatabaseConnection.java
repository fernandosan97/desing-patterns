package com.fernando.biblioteca.database;

import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

/**
 * Patrón Singleton para gestionar la conexión a la base de datos H2
 * Asegura una única instancia de conexión
 */
@Component
public class DatabaseConnection {

    private static DatabaseConnection instance;
    private final DataSource dataSource;

    public DatabaseConnection(DataSource dataSource) {
        this.dataSource = dataSource;
        instance = this;
    }

    public static DatabaseConnection getInstance() {
        if (instance == null) {
            throw new IllegalStateException("DatabaseConnection no ha sido inicializado");
        }
        return instance;
    }

    public Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }
}
