package com.ieschabas;

/**
 * Clase que define la actividad del libro
 * @author Deni
 * @version 1.0
 */

public class Libro {
    private String titulo;
    private String autor;
    private int paginas;

    //Constructor por defecto
    public Libro(){
    }

    /**
     * Contructor sobrecargado
     * @param titulo
     * @param autor
     * @param paginas
     */
    public Libro(String titulo, String autor, int paginas){
        this.titulo = titulo;
        this.autor = autor;
        this.paginas = paginas;
    }

    //Setters

    /**
     * Metodo que establece Titulo
     * @param titulo
     */
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    /**
     * Metodo que establece Autor
     * @param autor
     */
    public void setAutor(String autor) {
        this.autor = autor;
    }

    /**
     * Metodo que establece Paginas
     * @param paginas
     */
    public void setPaginas(int paginas) {
        this.paginas = paginas;
    }

    //Getters

    /**
     * Metodo que devuelve Titulo
     * @return titulo
     */
    public String getTitulo(){
        return this.titulo;
    }

    /**
     * Metodo que devuelve Autor
     * @return autor
     */
    public String getAutor(){
        return this.autor;
    }

    /**
     * Metodo que devuelve Paginas
     * @return
     */
    public int getPaginas(){
        return paginas;
    }

    //Metodo que muestra informacion
    public void mostrarinformacion(){
        System.out.println("El titulo: " + this.titulo + " \nDe autor: " + this.autor + "\nCon " + this.paginas + " paginas");
    }
}