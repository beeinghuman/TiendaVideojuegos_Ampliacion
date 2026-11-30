package com.gamestore;

import com.gamestore.connection.ConexionBD;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {

        System.out.println("Iniciando prueba de conexión...");


        try (
                Connection conexion = ConexionBD.obtenerConexion()) {

            System.out.println("¡Conexión establecida correctamente!");
            DatabaseMetaData datos = conexion.getMetaData();

            System.out.println("Servidor: " + datos.getDatabaseProductName());
            System.out.println("Versión: " + datos.getDatabaseProductVersion());
            System.out.println("Base de datos: " + conexion.getCatalog());

        } catch (
                SQLException e) {

            System.out.println("Error al conectar con MySQL:");
            System.out.println(e.getMessage());

        } catch (IllegalStateException e) {

            System.out.println("Error de configuración:");
            System.out.println(e.getMessage());
        }
    }
}

