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
import java.sql.*;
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

    /**
     * Método que carga todos los datos de la tabla
     * en una lista de tipo Producto
     * @return productos si se ha realizado correctamente y
     * null en caso de que no exista
     */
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
        String sqlBuscar= "SELECT id, nombre, precio, stock, categoria_id FROM productos WHERE id = ?";

        try (PreparedStatement ps = con.prepareStatement(sqlBuscar)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                     return new Producto(
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getBigDecimal("precio"),
                            rs.getInt("stock"),
                            rs.getInt("categoria_id"));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar el producto con id: " + id);
        }
        return null;
    }

    /**
     * Método que se encarga de buscar los productos con stock bajo
     * a partir de un procedimiento
     * @param limite
     * @return
     */
    @Override
    public List<Producto> findStockBajo(int limite) {
        List<Producto> productos = new ArrayList<>();
        try (CallableStatement cs = con.prepareCall("{call productos_stock_bajo(?)}")) {
            cs.setInt(1, limite);
            try (ResultSet rs = cs.executeQuery()) {
                while (rs.next()) {
                    productos.add(new Producto(
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getBigDecimal("precio"),
                            rs.getInt("stock"),
                            rs.getInt("categoria_id")));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al ejecutar productos_stock_bajo: " + e.getMessage());
        }
        return productos;
    }

    /**
     * Busca una una serie de productos por una misma categoria
     * @param categoriaId id de la categoria a buscar
     * @return lista de videojuegos por id de categoria, null en caso de error con la base de datos
     */
    @Override
    public List<Producto> findByCategoria(int categoriaId) {

        try {
            PreparedStatement ps = con.prepareStatement("SELECT id, nombre, precio, stock, categoria_id FROM productos WHERE categoria_id = ?");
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
            System.err.println("Error con la conexion en la base de datos: " + e.getMessage());
        }
        return null;
    }

    /**
     * Método que actualiza el producto deseado
     * Busca la fila por el id del producto y sobreescribe, precio
     * stock y categoría
     * @param producto nuevo con el id a modificar y los nuevos valores
     * @return true si se ha actualizado, false si no existe o da error
     */
    @Override
    public boolean update(Producto producto) {
        try(PreparedStatement ps = con.prepareStatement("UPDATE productos SET nombre = ?, precio= ?, stock= ?, categoria_id=? WHERE id = ?")){
            ps.setString(1, producto.getNombre());
            ps.setBigDecimal(2, producto.getPrecio());
            ps.setInt(3, producto.getStock());
            ps.setInt(4, producto.getCategoriaId());
            ps.setInt(5, producto.getId());

            int filas = ps.executeUpdate();
            return filas >0;
        }catch(SQLException e){
            System.err.println("Error al actualizar el producto: " + e.getMessage());
            return false;
        }

    }

    /**
     * El metodo guarda un Producto en una base de datos
     * @param producto
     * @return boolean dependiendo de si fue existoso o no el guardado
     */
    @Override
    public boolean save(Producto producto){

        try (PreparedStatement ps = con.prepareStatement("INSERT INTO productos (id, nombre, precio, stock, categoria_id) VALUES (?, ?, ?, ?, ?)")){
           ps.setInt(1, producto.getId());
            ps.setString(2, producto.getNombre());
            ps.setBigDecimal(3, producto.getPrecio());
            ps.setInt(4, producto.getStock());
            ps.setInt(5, producto.getCategoriaId());

            return ps.executeUpdate() > 0;
        } catch (SQLException e){
            System.out.println("Error en la insercion del elemento: " + e.getMessage());
        }
        return false;
    }

    @Override
    public boolean saveTwoProd(Producto producto1, Producto producto2) throws SQLException{
        try{
            con.setAutoCommit(false);
            Boolean save1 = save(producto1);
            Boolean save2 = save(producto2);

            if(save1 == false || save2 == false){
                con.rollback();
                return false;
            }
            con.commit();
            return true;
        } catch (SQLException e){
            System.out.println("Error en la insercion del elemento: " + e.getMessage());
            System.out.println("Ha llegado!!");
            con.rollback();
        }finally{
            con.setAutoCommit(true);
        }
        return false;
    }

    /**
     * Elimina un producto de la base de datos a partir de su identificador.
     * Ejecuta una sentencia DELETE sobre la tabla productos y comprueba
     * cuántas filas se han visto afectadas.
     * @param id identificador del producto a eliminar
     * @return true si se eliminó el producto, false si no existe o hubo un error con la base de datos
     */
    @Override
    public boolean delete(int id) {
        String sqlEliminar = "DELETE FROM productos WHERE id= ? ";
        boolean eliminar =false;

        try(PreparedStatement  ps =con.prepareStatement(sqlEliminar)){
            ps.setInt(1, id);
            eliminar=ps.executeUpdate() > 0;
        }catch(SQLException e){
            System.err.println("Error al eliminar el producto con id " + id + e.getMessage());
            return false;
        }
        return eliminar;
    }

    public Connection getCon() {
        return con;
    }

    public void setCon(Connection con) {
        this.con = con;
    }
}
