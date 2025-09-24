package com.ieschabas;

/**
 * Clase que representa una calculadora con operaciones básicas.
 */
public class Calculadora {
    /**
     * Método para sumar dos números
     * @param a Primer número
     * @param b Segundo número
     * @return La suma de los dos números
     */
    // Método para sumar dos números
        public double suma(double a, double b) {
            return a + b; // Devuelve la suma de a y b
        }

        // Método para restar dos números
        public double resta(double a, double b) {
            return a - b; // Devuelve la resta de a menos b
        }

        // Método para multiplicar dos números
        public double multiplicacion(double a, double b) {
            return a * b; // Devuelve el producto de a por b
        }

        // Método para dividir dos números
        public double division(double a, double b) {
            if (b != 0) { // Verifica que el divisor no sea cero
                return a / b; // Devuelve el cociente de a dividido por b
            } else {
                System.out.println("Error: No se puede dividir por cero.");
                return 0; // Devuelve 0 en caso de error
            }
        }

        // Método main: punto de entrada para probar la clase
        public static void main(String[] args) {
            // Crear un objeto Calculadora
            Calculadora calc = new Calculadora();
            // Definir dos números para las operaciones
            double num1 = 10.0;
            double num2 = 5.0;

            // Mostrar el resultado de la suma
            System.out.println("Suma: " + calc.suma(num1, num2));
            // Mostrar el resultado de la resta
            System.out.println("Resta: " + calc.resta(num1, num2));
            // Mostrar el resultado de la multiplicación
            System.out.println("Multiplicación: " + calc.multiplicacion(num1, num2));
            // Mostrar el resultado de la división
            System.out.println("División: " + calc.division(num1, num2));
        }
    }
