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


    /**
     * Busca un producto por su id.
     * @param id identificador del producto
     * @return el Producto encontrado, o null si no existe o el id no es válido
     */
    public Producto buscarProducto(int id) {
        if (id <= 0) {
            System.out.println("El id debe ser un numero positivo");
            return null;
        }
        Producto producto = productRepository.findById(id);

        if(producto==null){
            System.out.println("No existe ningun producto con el id: " + id);
        }
        return producto;

    }
    public void modificarProducto(){

    }

    public void registrarProducto(){

    }

    public void eliminarJuego(){

    }
}
