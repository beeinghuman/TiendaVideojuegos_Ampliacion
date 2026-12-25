/**
 * Clase encargada de la logica de negocio CRUD con los metodos que acceden a la base de datos
 * de clases que implementen el ProductRepository
 * 01/12/26
 */

package com.gamestore.service;

import com.gamestore.model.Producto;
import com.gamestore.repository.ProductRepository;

import java.math.BigDecimal;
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
     * Método que se encarga de comprobar que el producto
     * tiene nombre y que el precio y el stock no son negativos
     * @param producto producto a validar
     * @return true si los datos son validos, false si alguno no lo es
     */
    private boolean validarDatos(Producto producto) {
        if (producto.getNombre() == null || producto.getNombre().isBlank()) {
            System.out.println("El nombre es obligatorio.");
            return false;
        }
        if (producto.getPrecio() == null || producto.getPrecio().compareTo(BigDecimal.ZERO) < 0) {
            System.out.println("El precio no puede ser negativo.");
            return false;
        }
        if (producto.getStock() < 0) {
            System.out.println("El stock no puede ser negativo.");
            return false;
        }
        return true;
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

    /**
     * Método que lista el stock bajo recogido
     * del método findStockBajo
     * de la clase MySQLProductRepository
     * @param limite
     */
    public void listarStockBajo(int limite) {
        if (limite < 0) {
            System.out.println("El limite no puede ser negativo.");
            return;
        }
        List<Producto> productos = productRepository.findStockBajo(limite);
        System.out.println("Productos con stock menor que " + limite );
        if (productos.isEmpty()) {
            System.out.println("No hay ningún producto");
        } else {
            for (Producto p : productos)
                System.out.println(p);
        }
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
        System.out.println("Producto encontrado: " + producto);

        if(producto==null){
            System.out.println("No existe ningun producto con el id: " + id);
        }
        return producto;

    }


    /**
     * Método que se encarga de modificar un videojuego
     * existente.
     * @param producto con los datos modificados
     * @return true si se ha modificado, false si no existe o los datos no son validos
     */
    public boolean modificarProducto(Producto producto){
        if (producto == null) {
            System.out.println("El producto no puede ser nulo.");
            return false;
        }

        if (!ValidarId(producto.getId())) {
            System.out.println("No existe ningún producto con id " + producto.getId());
            return false;
        }

        if (!validarDatos(producto)) {
            return false;
        }

        boolean modificado = productRepository.update(producto);
        System.out.println(modificado ? "Producto modificado correctamente." : "No se pudo modificar el producto.");
        return modificado;

    }

    /**
     * Guarda un producto en la base de datos si sus datos son correctos
     * @param producto producto a guardar
     */
    public void registrarProducto(Producto producto){
        if (validarDatos(producto)){
            if (productRepository.save(producto)) System.out.println("Producto guardado correctamente");
            else System.out.println("No se pudieron guardar los datos");
        } else System.out.println("Datos del producto invalidos");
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
