package com.ieschabas;

/**
 * Clase que representa un círculo con un radio.
 */
public class Circulo {
    // Atributo: variable que almacena el radio del círculo
    private double radio; // Radio del círculo

    // Constructor: inicializa el radio al crear un objeto
    public Circulo(double radio) {
        this.radio = radio; // Asigna el radio recibido al atributo
    }

    // Método para calcular el área: usa la fórmula π * radio^2
    public double calcularArea() {
        return Math.PI * radio * radio; // Devuelve el área del círculo
    }

    // Getter para radio: devuelve el valor del atributo radio
    public double getRadio() {
        return radio;
    }

    // Setter para radio: permite modificar el atributo radio
    public void setRadio(double radio) {
        if (radio >= 0) { // Verifica que el radio no sea negativo
            this.radio = radio;
        }
    }

    // Método main: punto de entrada para probar la clase
    public static void main(String[] args) {
        // Crear un objeto Circulo con radio 5.0
        Circulo circulo = new Circulo(5.0);
        // Mostrar el radio usando el getter
        System.out.println("Radio: " + circulo.getRadio());
        // Mostrar el área calculada
        System.out.println("Área: " + circulo.calcularArea());
    }
}
