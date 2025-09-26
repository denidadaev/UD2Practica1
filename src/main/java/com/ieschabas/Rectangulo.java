package com.ieschabas;

/**
 * Clase que define un rectangulo
 * @author Deni
 * @version 1.0
 */

public class Rectangulo {
    private double base;
    private double altura;

    //Constructor por defecto de la clase Rectangulo
    public Rectangulo(){
    }

    /**
     * Constructor sobrecargado de la clase Rectangulo
     * @param base
     * @param altura
     */
    public Rectangulo(double base, double altura){
        this.base = base;
        this.altura = altura;
    }

    //Setters

    /**
     * Metodo que establece la base del rectangulo
     * @param base
     */
    public void setBase(double base){
        this.base = base;
    }

    /**
     * Metodo que establece la altura del rectangulo
     * @param altura
     */
    public void setAltura(double altura){
        this.altura = altura;
    }

    //Getters

    /**
     * Metodo que devuelve la base del rectangulo
     * @return base
     */
    public double getBase(){
        return this.base;
    }

    /**
     * Metodo que devuelve la altura del rectangulo
     * @return altura
     */
    public double getAltura(){
        return this.altura;
    }

    /**
     * Metodo que calcula la area del rectangulo
     * @return area
     */
    public double calcularArea(){
        return this.base*this.altura;
    }
}


