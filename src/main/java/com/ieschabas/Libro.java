package com.ieschabas;

/**
 * Clase que representa un libro con título, autor y número de páginas.
 */
public class Libro {
    // Atributos
    private String titulo;  // Título del libro
    private String autor;   // Autor del libro
    private int paginas;    // Número de páginas del libro

    // Constructor
    public Libro(String titulo, String autor, int paginas) {
        this.titulo = titulo;   // Asigna el título recibido al atributo
        this.autor = autor;     // Asigna el autor recibido al atributo
        this.paginas = paginas; // Asigna las páginas recibidas al atributo
    }

    // Método para mostrar la información del libro
    public void mostrarInformacion() {
        System.out.println("Título: " + titulo);   // Imprime el título
        System.out.println("Autor: " + autor);     // Imprime el autor
        System.out.println("Páginas: " + paginas); // Imprime el número de páginas
    }

    // Getter para título que devuelve el valor del atributo título
    public String getTitulo() {
        return titulo;
    }

    // Setter para título: permite modificar el atributo título
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    // Getter para autor: devuelve el valor del atributo autor
    public String getAutor() {
        return autor;
    }

    // Setter para autor: permite modificar el atributo autor
    public void setAutor(String autor) {
        this.autor = autor;
    }

    // Getter para páginas: devuelve el valor del atributo páginas
    public int getPaginas() {
        return paginas;
    }

    // Setter para páginas: permite modificar el atributo páginas
    public void setPaginas(int paginas) {
        this.paginas = paginas;
    }

    // Método main: punto de entrada para probar la clase
    public static void main(String[] args) {
        // Crear un objeto Libro con datos específicos
        Libro libro = new Libro("Cien años de soledad", "Gabriel García Márquez", 417);
        // Llamar al método para mostrar la información
        libro.mostrarInformacion();
    }
}