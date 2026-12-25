package com.gamestore.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionSQLLite {

    private static final String URL = "jdbc:sqlite:gamestore.db";

    private ConexionSQLLite(){
    }

    public static Connection obtenerConexion() throws SQLException {
        if (URL == null) {
            throw new IllegalStateException("La URL es invalida");
        }
        return DriverManager.getConnection(URL);

    }
}
