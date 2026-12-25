package com.gamestore.connection;

import io.github.cdimascio.dotenv.Dotenv;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionMySQLLocal {
    private static final Dotenv dotenv = Dotenv.configure() // .directory("/ruta/a/tu/carpeta") // Opcional: si no está en la raíz
            .ignoreIfMissing() // Especifica el nombre exacto del archivo
            .filename(".env")
            .load();

    private static final String URL = dotenv.get("DB_URL_LOCAL");
    // ejemplo de la variable environment: DB_URL=jdbc:mysql://HOST:PUERTO/railway?sslMode=REQUIRED
    private static final String USER = dotenv.get("DB_USER_LOCAL");
    private static final String PASSWORD = dotenv.get("DB_PASSWORD_LOCAL");

    // Constructor privado: esta es una clase de utilidad estática
    private ConexionMySQLLocal() {
    }

    public static Connection obtenerConexion() throws SQLException {
        if (URL == null || USER == null || PASSWORD == null) {
            throw new IllegalStateException(
                    "Faltan variables de configuración de la base de datos en el archivo .env"
            );
        }

        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
