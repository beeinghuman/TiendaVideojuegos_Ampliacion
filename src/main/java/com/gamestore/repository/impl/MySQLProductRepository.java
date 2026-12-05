/**
 * La clase se encarga de hacer las operaciones basicas de CRUD accediendo a los datos
 * de una base de datos, que recibe los datos de una base de datos
 */

package com.gamestore.repository.impl;

import com.gamestore.model.Producto;
import com.gamestore.repository.ProductRepository;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MySQLProductRepository implements ProductRepository {

    private Connection con;

    /**
     * Recibe la conexion de la base de datos
     * @param connection
     */
    public MySQLProductRepository (Connection connection){
        setCon(connection);
    }

    @Override
    public List<Producto> findAll() {
        return null;
    }

    @Override
    public Producto findById(int id) {
        return null;
    }

    /**
     * Busca una una serie de productos por una misma categoria
     * @param categoriaId id de la categoria a buscar
     * @return lista de videojuegos por id de categoria, null en caso de error con la base de datos
     */
    @Override
    public List<Producto> findByCategoria(int categoriaId) {

        try {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM producto WHERE categoria = ?");
            ps.setInt(1, categoriaId);

            List<Producto> videojuegos = new ArrayList<>();

            try (ResultSet resultado = ps.executeQuery()) {

                while(resultado.next()){

                    int productoID = resultado.getInt("id");
                    String nombre = resultado.getString("nombre");
                    BigDecimal precio = resultado.getBigDecimal("precio");
                    int stock = resultado.getInt("stock");
                    int categoriaID = resultado.getInt("categoria_id");
                    videojuegos.add(new Producto(productoID, nombre, precio, stock, categoriaID));
                }

                return videojuegos;
            }
        } catch (SQLException e) {
            System.out.println("Error con la conexion en la base de datos: " + e.getMessage());
        }
        return null;
    }

    @Override
    public boolean save(Producto producto) {
        return false;
    }

    @Override
    public boolean update(Producto producto) {
        return false;
    }

    @Override
    public boolean delete(int id) {
        return false;
    }

    public Connection getCon() {
        return con;
    }

    public void setCon(Connection con) {
        this.con = con;
    }
}
