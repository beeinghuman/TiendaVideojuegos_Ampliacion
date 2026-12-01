/**
 * La clase se encarga de hacer las operaciones basicas de CRUD accediendo a los datos
 * de una base de datos, que recibe los datos de una base de datos
 */

package com.gamestore.repository.impl;

import com.gamestore.model.Producto;
import com.gamestore.repository.ProductRepository;

import javax.xml.transform.Source;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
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
        List<Producto> productos = new ArrayList<>();
      try(Statement st = con.createStatement()){
          ResultSet rs = st.executeQuery("SELECT id, nombre, precio, stock, categoria_id FROM productos");

          while(rs.next()){
              int id = rs.getInt("id");
              String nombre = rs.getString("nombre");
              BigDecimal precio = rs.getBigDecimal("precio");
              int stock = rs.getInt("stock");
              int categoriaID = rs.getInt("categoria_id");

              productos.add(new Producto(id,nombre,precio,stock,categoriaID));

          }

          return productos;

      }catch (SQLException e){
          System.out.println(e.getMessage());

      }
        return null;
    }

    @Override
    public Producto findById(int id) {
        return null;
    }

    @Override
    public List<Producto> findByCategoria(int categoriaId) {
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
