package com.ieschabas;

/**
 * Clase que representa un alumno con nombre y nota.
 */
public class Alumno {
    // Atributos privados para almacenar el nombre y la nota
    private String nombre;
    private double nota;

    /**
     * Constructor que inicializa un alumno
     * @param nombre El nombre del alumno
     * @param nota La nota del alumno
     */
    public Alumno(String nombre, double nota) {
        this.nombre = nombre;
        this.nota = nota;
    }

    /**
     * Método que indica si el alumno ha aprobado
     * @return true si la nota es mayor o igual a 5, false en caso contrario
     */
    public boolean aprobado() {
        return nota >= 5;
    }

    /**
     * Getter para obtener el nombre
     * @return El nombre del alumno
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Getter para obtener la nota
     * @return La nota del alumno
     */
    public double getNota() {
        return nota;
    }
}
