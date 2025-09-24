package com.ieschabas;

// Clase para calcular la raíz cuadrada y el cuadrado de un número
public class MathOperaciones {
    // Método estático para realizar cálculos matemáticos con un número fijo
    public static void realizarCalculos() {
        // Defino un número fijo para los cálculos
        double numero = 16.0; // Número fijo para evitar usar Scanner
        // Muestro el número usado
        System.out.println("Número usado: " + numero);

        // Calculo la raíz cuadrada usando Math.sqrt
        double raizCuadrada = Math.sqrt(numero);
        // Mostrar el resultado de la raíz cuadrada
        System.out.println("Raíz cuadrada de " + numero + " es: " + raizCuadrada);

        // Usé Math.pow para caclular la potencia
        double potencia = Math.pow(numero, 2);
        // Mostrar el resultado de la potencia
        System.out.println(numero + " elevado al cuadrado es: " + potencia);
    }
}

