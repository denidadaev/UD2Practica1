package com.ieschabas;

/**
 * Clase que representa un coche con velocidad.
 */
public class Coche {
    // Atributo privado para almacenar la velocidad
    private double velocidad;

    /**
     * Constructor que inicializa un coche con velocidad inicial
     * @param velocidad La velocidad inicial del coche
     */
    public Coche(double velocidad) {
        this.velocidad = velocidad;
    }

    /**
     * Método para acelerar el coche
     * @param incremento La cantidad a incrementar en la velocidad
     */
    public void acelerar(double incremento) {
        if (incremento > 0) {
            velocidad += incremento; // Aumenta la velocidad
        }
    }

    /**
     * Método para frenar el coche
     * @param decremento La cantidad a reducir en la velocidad
     */
    public void frenar(double decremento) {
        if (decremento > 0 && velocidad >= decremento) {
            velocidad -= decremento; // Reduce la velocidad
        } else {
            velocidad = 0; // La velocidad no puede ser negativa
        }
    }

    /**
     * Getter para obtener la velocidad
     * @return La velocidad actual
     */
    public double getVelocidad() {
        return velocidad;
    }
}