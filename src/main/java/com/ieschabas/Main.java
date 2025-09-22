package com.ieschabas;
import java.util.Random;
import java.util.Scanner;

/**
 * Clase principal para probar todas las clases creadas.
 */
public class Main {
    public static void main(String[] args) {
        // Crear un objeto Scanner para entrada de usuario
        Scanner scanner = new Scanner(System.in);

        // 1. Persona: Crear e instanciar un objeto Persona
        System.out.println("=== Prueba de Persona ===");
        Persona persona = new Persona("Deni", 19);
        System.out.println("Nombre: " + persona.getNombre() + ", Edad: " + persona.getEdad());

        // 2. Rectangulo: Crear e instanciar un rectángulo
        System.out.println("\n=== Prueba de Rectangulo ===");
        Rectangulo rectangulo = new Rectangulo(5.0, 3.0);
        System.out.println("Área del rectángulo: " + rectangulo.calcularArea());

        // 3. CuentaBancaria: Crear e instanciar una cuenta bancaria
        System.out.println("\n=== Prueba de CuentaBancaria ===");
        CuentaBancaria cuenta = new CuentaBancaria("Ana", 1000.0);
        cuenta.ingresarDinero(521.0);
        System.out.println("Saldo tras ingresar 500 euros: " + cuenta.getSaldo());
        boolean retiradaExitosa = cuenta.retirarDinero(200.0);
        System.out.println("Retirada de 200: " + (retiradaExitosa ? "Exitosa" : "Fallida"));
        System.out.println("Saldo final: " + cuenta.getSaldo());

        // 4. Coche: Crear e instanciar un coche
        System.out.println("\n=== Prueba de Coche ===");
        Coche coche = new Coche(50.0);
        coche.acelerar(20.0);
        System.out.println("Velocidad tras acelerar: " + coche.getVelocidad());
        coche.frenar(30.0);
        System.out.println("Velocidad tras frenar: " + coche.getVelocidad());

        // 5. Math: Calcular raíz cuadrada y potencia de un número introducido por el usuario
        System.out.println("\n=== Prueba de Math ===");
        System.out.print("Introduce un número para calcular su raíz cuadrada y potencia: ");
        double numero = scanner.nextDouble();
        System.out.println("Raíz cuadrada de " + numero + ": " + Math.sqrt(numero));
        System.out.println("Cuadrado de " + numero + ": " + Math.pow(numero, 2));

        // 6. Libro: Crear e instanciar un libro
        System.out.println("\n=== Prueba de Libro ===");
        Libro libro = new Libro("El Quijote", "Miguel de Cervantes", 863);
        libro.mostrarInformacion();

        // 7. Alumno: Crear e instanciar un alumno
        System.out.println("\n=== Prueba de Alumno ===");
        Alumno alumno = new Alumno("María", 7.5);
        System.out.println("Alumno: " + alumno.getNombre() + ", Nota: " + alumno.getNota());
        System.out.println("¿Aprobado? " + (alumno.aprobado() ? "Sí" : "No"));

        // 8. Random: Generar 10 números aleatorios
        System.out.println("\n=== Prueba de Random ===");
        Random random = new Random();
        System.out.println("10 números aleatorios (0-100):");
        for (int i = 0; i < 10; i++) {
            System.out.print(random.nextInt(101) + " "); // Números entre 0 y 100
        }
        System.out.println();

        // 9. Circulo: Crear e instanciar un círculo
        System.out.println("\n=== Prueba de Circulo ===");
        Circulo circulo = new Circulo(4.0);
        System.out.println("Área del círculo: " + circulo.calcularArea());

        // 10. Calculadora: Crear e instanciar una calculadora
        System.out.println("\n=== Prueba de Calculadora ===");
        Calculadora calc = new Calculadora();
        System.out.println("Suma (5 + 3): " + calc.suma(5, 3));
        System.out.println("Resta (5 - 3): " + calc.resta(5, 3));
        System.out.println("Multiplicación (5 * 3): " + calc.multiplicacion(5, 3));
        System.out.println("División (6 / 2): " + calc.division(6, 2));

        // Cerrar el scanner
        scanner.close();
    }
}