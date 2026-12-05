/**
 * Clase encargada de la logica de negocio CRUD con los metodos que acceden a la base de datos
 * de clases que implementen el ProductRepository
 * 01/12/26
 */

package com.gamestore.service;

import com.gamestore.model.Producto;
import com.gamestore.repository.ProductRepository;

public class ProductoService {
    private ProductRepository productRepository;

    /**
     * Recibe una instancia de objeto tipo ProductRepository
     * @param productRepository Objeto de tipo productRepository
     */
    public ProductoService(ProductRepository productRepository){
        this.productRepository = productRepository;
    }

    /**
     * Método que se encarga de mostrar todos los
     * datos de la tabla
     */
    public void listarProductos(){


    }

    public void buscarPorCategoria(){

    }

    public Producto buscarProducto(){
        return null; // modificar
    }

    public void modificarProducto(){

    }

    public void registrarProducto(){

    }

    public void eliminarJuego(){

    }
}
