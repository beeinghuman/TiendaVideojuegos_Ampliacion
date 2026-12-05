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
     * Validación común del id para buscar, modificar y eliminar.
     */
    private boolean ValidarId(int id) {
        if (id <= 0) {
            System.err.println("Error: El id debe ser un numero positivo");
            return false;
        }
        return true;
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
        if (!ValidarId(id)) {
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

    /**
     * Elimina un videojuego a partir de su id.
     * @param id identificador del producto a eliminar
     * @return true si se eliminó, false en caso contrario
     */
    public boolean eliminarJuego(int id){

        if (!ValidarId(id)) {
            return false;
        }

        if(productRepository.findById(id)==null){
            System.out.println("No existe ningun producto con el id: " + id);
            return false;
        }
         boolean eliminarProducto= productRepository.delete(id);

        if(eliminarProducto){
            System.out.println("El producto con el id: " + id + " se ha eliminado correctamente");
        }else{
            System.err.println("No se puedo eliminar el producto con id: " + id);
        }

        return eliminarProducto;

    }
}
