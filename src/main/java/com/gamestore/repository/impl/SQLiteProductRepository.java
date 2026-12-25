package com.gamestore.repository.impl;

import com.gamestore.model.Producto;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class SQLiteProductRepository {
    private Connection con;

    public SQLiteProductRepository(Connection con) {
        this.con = con;
    }


    public List<Producto> findAll() {
        List<Producto> productos = new ArrayList<>();
        String sql = "SELECT id, nombre, precio, stock, categoria_id FROM productos";

        try(Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql)) {

            while(rs.next()){
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                BigDecimal precio = rs.getBigDecimal("precio");
                int stock = rs.getInt("stock");
                int categoriaID = rs.getInt("categoria_id");

                productos.add(new Producto(id,nombre,precio,stock,categoriaID));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return productos;
    }

}

