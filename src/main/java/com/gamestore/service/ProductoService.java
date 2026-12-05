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
     * Método que se encarga de mostrar todos los
     * datos de la tabla
     */
    public void listarProductos(){


    }

    /**
     * Busca por id de una categoria
     * @param categoriaId id de la categoria a buscar
     */
    public void buscarPorCategoria(int categoriaId){

        if (categoriaId > 0){
            List<Producto> productosCategoria = productRepository.findByCategoria(categoriaId);

            if (productosCategoria.isEmpty()){
                System.out.println("No hay productos en la categoria");
            } else {

                System.out.println("En la categoria con id: " + categoriaId);
                System.out.println("---------------------------------------");
                for (Producto p: productosCategoria) System.out.println(p);
            }

        } else {
            System.out.println("categoria inexistente");
        }
    }


    public Producto buscarProducto(int id){
        return null;

    }

    public void modificarProducto(int idByCategoria){

    }

    public void registrarProducto(){

    }

    public void eliminarJuego(){

    }
}
