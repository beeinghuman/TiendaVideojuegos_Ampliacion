package com.gamestore.model;

import java.math.BigDecimal;

public class Producto {
    int id;
    String nombre;
    BigDecimal precio;
    int stock;
    int categoriaId;

    public Producto(int id, String nombre, BigDecimal precio, int stock, int categoriaID){
        this.id = id;


    }

    /**
     * Devuelve el ID del videojuego
     * @return
     */
    public int getId(){ return id; }

    /**
     * Devuelve el nombre del producto
     * @return
     */
    public String getNombre(){ return nombre; }

    /**
     * Cambia el nombre del videojuego
     * @param nombre
     */
    public void setNombre(String nombre){this.nombre = nombre; }

    /**
     * Devuelve el precio del videojuego
     * @return
     */
    public BigDecimal getPrecio(){return precio; }

    /**
     * Cambia el precio del videojuego
     * @param precio
     */
    public void setPrecio(BigDecimal precio){ this.precio = precio; }

    /**
     * Devuelve el precio del videojuego
     * @return
     */
    public int getStock(){return stock;}


    /**
     * Cambia el stock del producto
     * @param stock
     */
    public void setStock(int stock){this.stock=stock;}

    /**
     * Devuelve el id de la categoria
     * @return
     */
    public int getCategoriaId(){ return categoriaId; }







}
