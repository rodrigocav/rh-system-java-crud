package br.com.empresa.factory;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {
    private static final String URL = "jdbc:mysql://localhost:3306/empresa";
    private static final String USER = "seu_usuario";
    private static final String PASS = "sua_senha!";

    public static Connection createConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}