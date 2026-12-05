/**
 * Clase encargada de la logica de negocio CRUD con los metodos que acceden a la base de datos
 * de clases que implementen el ProductRepository
 * 01/12/26
 */

package com.gamestore.service;

import com.gamestore.model.Producto;
import com.gamestore.repository.ProductRepository;

import java.util.List;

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
     * Método que llama al método findAll
     * de la clase MySQLProductRepository
     * e imprime los datos de los productos
     */
    public void listarProductos(){
        List<Producto> productos = productRepository.findAll();
        if(productos == null){
            System.out.println("No hay productos");
        }else{
            for(Producto p : productos){
                System.out.println(p);
        }
        }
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
