package com.gamestore;

import com.gamestore.connection.ConexionBD;
import com.gamestore.model.Producto;
import com.gamestore.repository.ProductRepository;
import com.gamestore.repository.impl.MySQLProductRepository;
import com.gamestore.service.ProductoService;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {

        try (Connection conexion = ConexionBD.obtenerConexion()) {
            //Establecer la conexión
            System.out.println("¡Conexión establecida correctamente!");
            DatabaseMetaData datos = conexion.getMetaData();

            System.out.println("Servidor: " + datos.getDatabaseProductName());
            System.out.println("Versión: " + datos.getDatabaseProductVersion());
            System.out.println("Base de datos: " + conexion.getCatalog());


            ProductRepository repository = new MySQLProductRepository(conexion);
            ProductoService service = new ProductoService(repository);

            //Pruebas

            //service.listarProductos();

            //service.buscarPorCategoria(1);
            //service.buscarPorCategoria(7);

            //service.buscarProucto(2)
            //service.buscarProducto(9);

            //Producto terraria = new Producto(7, "Terraria", new BigDecimal(10.00), 3,2);
            //service.registrarProducto(terraria);

            //Producto Isaac = new Producto(1, "Isaac", new BigDecimal(10.00), 3,2);
            //service.registrarProducto(terraria);

            //Producto Isaac = new Producto(7, "Isaac", new BigDecimal(-10.00), 3,2);
            //service.registrarProducto(Isaac);

            //Producto Isaac = new Producto(7, "Isaac", new BigDecimal(10.00), -3,2);
            //service.registrarProducto(Isaac);

            //Producto Isaac = new Producto(7, null, new BigDecimal(10.00), -3,2);
            //service.registrarProducto(Isaac);

            //service.eliminarJuego(7);
            //service.eliminarJuego(9);

            //terraria.setNombre("Halo");
            //service.modificarProducto(terraria);

            //service.modificarProducto(new Producto(9,"Portal", new BigDecimal(20.00),3,1));


        } catch (SQLException e) {

            System.out.println("Error al conectar con MySQL:");
            System.out.println(e.getMessage());

        } catch (IllegalStateException e) {

            System.out.println("Error de configuración:");
            System.out.println(e.getMessage());
        }
    }
}

