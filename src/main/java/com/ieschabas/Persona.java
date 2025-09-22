package com.ieschabas;

/**
 * Clase que representa una persona con nombre y edad.
 */
public class Persona {
    // Atributos privados para almacenar el nombre y la edad
    private String nombre;
    private int edad;

    /**
     * Constructor que inicializa una persona con nombre y edad
     * @param nombre El nombre de la persona
     * @param edad La edad de la persona
     */
    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    /**
     * Getter para obtener el nombre
     * @return El nombre de la persona
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Getter para obtener la edad
     * @return La edad de la persona
     */
    public int getEdad() {
        return edad;
    }
}
