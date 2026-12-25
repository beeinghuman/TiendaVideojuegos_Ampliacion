package com.gamestore;

import com.gamestore.connection.ConexionSQLLite;
import com.gamestore.model.Producto;
import com.gamestore.repository.impl.SQLiteProductRepository;

import java.io.File;
import java.sql.Connection;
import java.sql.SQLException;

public class MainSQLite {
    public static void main(String[] args) {

        try (Connection conexion = ConexionSQLLite.obtenerConexion()) {

            File db = new File("gamestore.db");
            System.out.println("Archivo: " + db.getAbsolutePath() + " existe=" + db.exists());
            System.out.println("Servidor: " + conexion.getMetaData().getDatabaseProductName()
                    + " " + conexion.getMetaData().getDatabaseProductVersion());


            SQLiteProductRepository repository = new SQLiteProductRepository(conexion);

            System.out.println("Productos:");
            for (Producto p : repository.findAll()) System.out.println(p);


        } catch (SQLException e) {

            System.out.println("Error al conectar con SQLite:");
            System.out.println(e.getMessage());
        }
    }
}

