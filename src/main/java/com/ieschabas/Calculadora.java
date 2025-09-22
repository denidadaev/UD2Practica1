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
    public double suma(double a, double b) {
        return a + b;
    }

    /**
     * Método para restar dos números
     * @param a Primer número
     * @param b Segundo número
     * @return La resta de los dos números
     */
    public double resta(double a, double b) {
        return a - b;
    }

    /**
     * Método para multiplicar dos números
     * @param a Primer número
     * @param b Segundo número
     * @return El producto de los dos números
     */
    public double multiplicacion(double a, double b) {
        return a * b;
    }

    /**
     * Método para dividir dos números
     * @param a Primer número
     * @param b Segundo número
     * @return El cociente de los dos números, o lanza excepción si b es 0
     */
    public double division(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("División por cero no permitida");
        }
        return a / b;
    }
}
