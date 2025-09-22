package com.ieschabas;

/**
 * Clase que representa un libro con título, autor y número de páginas.
 */
public class Libro {
    // Atributos privados para almacenar título, autor y páginas
    private String titulo;
    private String autor;
    private int paginas;

    /**
     * Constructor que inicializa un libro
     * @param titulo El título del libro
     * @param autor El autor del libro
     * @param paginas El número de páginas del libro
     */
    public Libro(String titulo, String autor, int paginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.paginas = paginas;
    }

    /**
     * Método que muestra la información del libro
     */
    public void mostrarInformacion() {
        System.out.println("Título: " + titulo + ", Autor: " + autor + ", Páginas: " + paginas);
    }
}
