package com.ieschabas;

/**
 * Clase que representa un coche con velocidad.
 */
public class Coche {
    // Atributo: variable que almacena la velocidad del coche
    private double velocidad; // Velocidad en km/h

    // Constructor: inicializa la velocidad al crear un objeto
    public Coche(double velocidad) {
        this.velocidad = velocidad; // Asigna la velocidad recibida al atributo
    }

    // Método para acelerar: aumenta la velocidad
    public void acelerar(double incremento) {
        if (incremento > 0) { // Verifica que el incremento sea positivo
            velocidad += incremento; // Aumenta la velocidad
            System.out.println("Acelerando. Nueva velocidad: " + velocidad + " km/h");
        } else {
            System.out.println("El incremento debe ser positivo.");
        }
    }

    // Método para frenar: reduce la velocidad
    public void frenar(double decremento) {
        if (decremento > 0 && velocidad - decremento >= 0) { // Verifica decremento válido y velocidad no negativa
            velocidad -= decremento; // Reduce la velocidad
            System.out.println("Frenando. Nueva velocidad: " + velocidad + " km/h");
        } else {
            System.out.println("El decremento es inválido o la velocidad no puede ser negativa.");
        }
    }

    // Getter para velocidad: devuelve el valor del atributo velocidad
    public double getVelocidad() {
        return velocidad;
    }

    // Setter para velocidad: permite modificar el atributo velocidad
    public void setVelocidad(double velocidad) {
        if (velocidad >= 0) { // Verifica que la velocidad no sea negativa
            this.velocidad = velocidad;
        }
    }

    // Método main: punto de entrada para probar la clase
    public static void main(String[] args) {
        // Crear un objeto Coche con velocidad inicial 50 km/h
        Coche coche = new Coche(50.0);
        // Probar el método acelerar con un incremento de 20
        coche.acelerar(20.0);
        // Probar el método frenar con un decremento de 10
        coche.frenar(10.0);
        // Mostrar la velocidad final usando el getter
        System.out.println("Velocidad final: " + coche.getVelocidad() + " km/h");
    }
}