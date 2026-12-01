package com.gamestore.model;

public class Categoria {
    int categoriaId;
    String nombreCategoria;

    public Categoria(int categoriaId, String nombreCategoria){
        this.categoriaId=categoriaId;
        setNombreCategoria(nombreCategoria);
    }

    /**
     * Devuelve el id de la categoria
     * @return
     */
    public int getCategoriaId(){ return categoriaId; }

    /**
     * Devuelve el nombre de la categoria
     * @return
     */
    public String getNombreCategoria(){return nombreCategoria;}

    /**
     * Cambia el nombre de la categoria
     * @param nombreCategoria
     */
    public void setNombreCategoria(String nombreCategoria){this.nombreCategoria = nombreCategoria;}

    @Override
    public String toString() {
        return "Categoria{" +
                "categoriaId=" + categoriaId +
                ", nombreCategoria='" + nombreCategoria + '\'' +
                '}';
    }
}

