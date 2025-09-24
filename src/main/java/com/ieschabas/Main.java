package com.ieschabas;

// Programa principal que prueba todas las clases
public class Main {
    // Método main: punto de entrada del programa
    public static void main(String[] args) {
        // Separador para la actividad 1
        System.out.println("\n=== Actividad 1: Persona ===");
        // Crear un objeto Persona con nombre "Deni" y edad 19
        Persona persona = new Persona("Deni", 19);
        // Mostrar la información de la persona
        persona.mostrarInformacion();

        // Separador para la actividad 2
        System.out.println("\n=== Actividad 2: Rectangulo ===");
        // Crear un objeto Rectangulo con base 5.0 y altura 3.0
        Rectangulo rectangulo = new Rectangulo(5.0, 3.0);
        // Calcular y mostrar el área
        System.out.println("El área del rectángulo es: " + rectangulo.calcularArea());

        // Separador para la actividad 3
        System.out.println("\n=== Actividad 3: CuentaBancaria ===");
        // Crear un objeto CuentaBancaria con titular "Deni" y saldo inicial 1000
        CuentaBancaria cuenta = new CuentaBancaria("Deni", 1000.0);
        // Probar el método ingresar con 500
        cuenta.ingresar(500.0);
        // Probar el método retirar con 200
        cuenta.retirar(200.0);
        // Mostrar titular y saldo final
        System.out.println("Titular: " + cuenta.getTitular() + ", Saldo: " + cuenta.getSaldo());

        // Separador para la actividad 4
        System.out.println("\n=== Actividad 4: Coche ===");
        // Crear un objeto Coche con velocidad inicial 50
        Coche coche = new Coche(50.0);
        // Probar el método acelerar con incremento 20
        coche.acelerar(20.0);
        // Probar el método frenar con decremento 10
        coche.frenar(10.0);
        // Mostrar la velocidad final
        System.out.println("Velocidad final: " + coche.getVelocidad() + " km/h");

        // Separador para la actividad 5
        System.out.println("\n=== Actividad 5: MathOperaciones ===");
        // Llamar al método estático para realizar cálculos matemáticos
        MathOperaciones.realizarCalculos();

        // Separador para la actividad 6
        System.out.println("\n=== Actividad 6: Libro ===");
        // Crear un objeto Libro con datos específicos
        Libro libro = new Libro("Cien años de soledad", "Gabriel García Márquez", 417);
        // Mostrar la información del libro
        libro.mostrarInformacion();

        // Separador para la actividad 7
        System.out.println("\n=== Actividad 7: Alumno ===");
        // Crear un objeto Alumno con nombre "Deni" y nota 8.5
        Alumno alumno = new Alumno("Deni", 8.5);
        // Mostrar nombre, nota y si aprobó
        System.out.println("Nombre: " + alumno.getNombre());
        System.out.println("Nota: " + alumno.getNota());
        System.out.println("¿Aprobado? " + (alumno.aprobado() ? "Sí" : "No"));

        // Separador para la actividad 9
        System.out.println("\n=== Actividad 9: Circulo ===");
        // Crear un objeto Circulo con radio 5.0
        Circulo circulo = new Circulo(5.0);
        // Mostrar el radio y el área
        System.out.println("Radio: " + circulo.getRadio());
        System.out.println("Área: " + circulo.calcularArea());

        // Separador para la actividad 10
        System.out.println("\n=== Actividad 10: Calculadora ===");
        // Crear un objeto Calculadora
        Calculadora calc = new Calculadora();
        // Definir dos números para las operaciones
        double num1 = 10.0;
        double num2 = 5.0;
        // Mostrar los resultados de las operaciones
        System.out.println("Suma: " + calc.suma(num1, num2));
        System.out.println("Resta: " + calc.resta(num1, num2));
        System.out.println("Multiplicación: " + calc.multiplicacion(num1, num2));
        System.out.println("División: " + calc.division(num1, num2));
    }
}