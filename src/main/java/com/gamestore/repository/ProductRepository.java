package com.gamestore.repository;

import com.gamestore.model.Producto;

import java.util.List;

public interface ProductRepository {
    List<Producto> findAll();
    Producto findById(int id);
    List<Producto> findByCategoria(int categoriaId);
    boolean save(Producto producto);
    boolean update(Producto producto);
    boolean delete(int id);

}
