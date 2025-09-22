package com.ieschabas;

/**
 * Clase que representa un círculo con un radio.
 */
public class Circulo {
    // Atributo privado para almacenar el radio
    private double radio;

    /**
     * Constructor que inicializa un círculo
     * @param radio El radio del círculo
     */
    public Circulo(double radio) {
        this.radio = radio;
    }

    /**
     * Método que calcula el área del círculo (pi * radio^2)
     * @return El área del círculo
     */
    public double calcularArea() {
        return Math.PI * radio * radio; // Usa Math.PI para calcular el área
    }

    /**
     * Getter para obtener el radio
     * @return El radio del círculo
     */
    public double getRadio() {
        return radio;
    }

    /**
     * Setter para establecer el radio
     * @param radio El nuevo valor del radio
     */
    public void setRadio(double radio) {
        this.radio = radio;
    }
}
