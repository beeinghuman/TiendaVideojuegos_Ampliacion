/**
 * La clase se encarga de hacer las operaciones basicas de CRUD accediendo a los datos
 * de una base de datos, que recibe los datos de una base de datos
 */

package com.gamestore.repository.impl;

import com.gamestore.connection.ConexionBD;
import com.gamestore.model.Producto;
import com.gamestore.repository.ProductRepository;

import javax.xml.transform.Source;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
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

    /**
     * Busca un videojuego en la base de datos a partir de su identificador.
     *
     * Ejecuta una consulta SELECT sobre la tabla productos y, si encuentra
     * una fila con ese id, la convierte en un objeto Producto.
     *
     * @param id identificador del videojuego
     * @return el Producto encontrado, o null si no existe
     */
    @Override
    public Producto findById(int id) {
        String sqlBuscar= "SELECT id,nombre,precio,stock,categoria_id FROM productos WHERE id = ?";

        try(Connection con= ConexionBD.obtenerConexion()){
            PreparedStatement ps=con.prepareStatement(sqlBuscar);

            ps.setInt(1, id);

            try(ResultSet rs=ps.executeQuery()){
                 if(rs.next()){
                     System.out.println("Se ha encontrado el id: " + id);
                    return new Producto(
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getBigDecimal("precio"),
                            rs.getInt("stock"),
                            rs.getInt("categoria_id"));
                }
            }catch (SQLException e){
                System.err.println("Error al buscar el producto con id: " + id );
            }
        }catch (SQLException e){
            System.err.println("Error al buscar el producto con id: " + id );
        }
        System.out.println("No existe ningún videojuego con el id: " + id);
        return null;
    }

    @Override
    public List<Producto> findByCategoria(int categoriaId)  {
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
