package com.ieschabas;

/**
 * Clase que representa un rectángulo con base y altura.
 */
public class Rectangulo {
    // Atributos: variables que almacenan las dimensiones del rectángulo
    private double base;   // Base del rectángulo
    private double altura; // Altura del rectángulo

    // Constructor: inicializa base y altura al crear un objeto
    public Rectangulo(double base, double altura) {
        this.base = base;     // Asigna la base recibida al atributo
        this.altura = altura; // Asigna la altura recibida al atributo
    }

    // Método para calcular el área: multiplica base por altura
    public double calcularArea() {
        return base * altura; // Devuelve el área del rectángulo
    }

    // Getter para base: devuelve el valor del atributo base
    public double getBase() {
        return base;
    }

    // Setter para base: permite modificar el atributo base
    public void setBase(double base) {
        this.base = base;
    }

    // Getter para altura: devuelve el valor del atributo altura
    public double getAltura() {
        return altura;
    }

    // Setter para altura: permite modificar el atributo altura
    public void setAltura(double altura) {
        this.altura = altura;
    }

    // Método main: punto de entrada para probar la clase
    public static void main(String[] args) {
        // Crear un objeto Rectangulo con base 5.0 y altura 3.0
        Rectangulo rectangulo = new Rectangulo(5.0, 3.0);
        // Calcular el área y mostrar el resultado
        double area = rectangulo.calcularArea();
        System.out.println("El área del rectángulo es: " + area);
    }
}