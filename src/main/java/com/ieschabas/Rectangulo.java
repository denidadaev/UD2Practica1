package com.ieschabas;

/**
 * Clase que representa un rectángulo con base y altura.
 */
public class Rectangulo {
    // Atributos privados para almacenar la base y altura del rectángulo
    private double base;
    private double altura;

    /**
     * Constructor que inicializa un rectángulo con base y altura específicas
     * @param base La longitud de la base del rectángulo
     * @param altura La altura del rectángulo
     */
    public Rectangulo(double base, double altura) {
        this.base = base;    // Asigna el valor recibido al atributo base
        this.altura = altura; // Asigna el valor recibido al atributo altura
    }

    /**
     * Getter para obtener el valor de la base
     * @return El valor de la base
     */
    public double getBase() {
        return base;
    }

    /**
     * Setter para establecer el valor de la base
     * @param base El nuevo valor de la base
     */
    public void setBase(double base) {
        this.base = base;
    }

    /**
     * Getter para obtener el valor de la altura
     * @return El valor de la altura
     */
    public double getAltura() {
        return altura;
    }

    /**
     * Setter para establecer el valor de la altura
     * @param altura El nuevo valor de la altura
     */
    public void setAltura(double altura) {
        this.altura = altura;
    }

    /**
     * Método que calcula el área del rectángulo (base * altura)
     * @return El área del rectángulo como un valor double
     */
    public double calcularArea() {
        return base * altura; // Multiplica base por altura y retorna el resultado
    }
}
