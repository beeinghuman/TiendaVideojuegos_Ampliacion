package com.gamestore.repository;

import com.gamestore.model.Producto;

import java.sql.SQLException;
import java.util.List;

public interface ProductRepository {
    List<Producto> findAll();
    Producto findById(int id);
    List<Producto> findByCategoria(int categoriaId);
    boolean save(Producto producto);
    boolean update(Producto producto);
    boolean delete(int id);
    boolean saveTwoProd(Producto produto1, Producto producto2) throws SQLException;
    List<Producto> findStockBajo(int limite);
}
