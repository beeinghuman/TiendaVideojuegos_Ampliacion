package com.gamestore;

import com.gamestore.connection.ConexionBD;
import com.gamestore.connection.ConexionMySQLLocal;
import com.gamestore.model.Producto;
import com.gamestore.repository.ProductRepository;
import com.gamestore.repository.impl.MySQLProductRepository;
import com.gamestore.service.ProductoService;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.SQLException;

public class MainMySQLLocal {
    public static void main(String[] args) {

        try (Connection conexion = ConexionMySQLLocal.obtenerConexion()) {
            //Establecer la conexión
            System.out.println("¡Conexión establecida correctamente!");
            DatabaseMetaData datos = conexion.getMetaData();

            System.out.println("Servidor: " + datos.getDatabaseProductName());
            System.out.println("Versión: " + datos.getDatabaseProductVersion());
            System.out.println("Base de datos: " + conexion.getCatalog());


            ProductRepository repository = new MySQLProductRepository(conexion);
            ProductoService service = new ProductoService(repository);

            //Pruebas
            /*
            service.eliminarJuego(9);

            service.listarProductos();
            Producto hollow =new Producto(9, "Hollow Knight", new BigDecimal(20.00), 50,2);
            Producto isaac = new Producto(8, "Isaac", new BigDecimal(10.00), 3,2);
            repository.saveTwoProd(hollow, isaac);
            service.listarProductos();

            service.listarProductos();
            service.listarStockBajo(10);
            service.listarStockBajo(0);

*/
        } catch (SQLException e) {

            System.out.println("Error al conectar con MySQL:");
            System.out.println(e.getMessage());

        } catch (IllegalStateException e) {

            System.out.println("Error de configuración:");
            System.out.println(e.getMessage());
        }
    }
}

