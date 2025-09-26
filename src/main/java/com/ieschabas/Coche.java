package com.ieschabas;

/**
 * Clase que define coche
 * @author Deni
 * @version 1.0
 */

public class Coche {
    private double velocidad;

    //Constructor por defecto de clase Coche
    public Coche(){
    }

    /**
     * Constuctor sobrecargado de la clase Coche
     * @param velocidad
     */
    public Coche(double velocidad){
        this.velocidad = velocidad;
    }

    //Setters

    /**
     * Metodo que establece velocidad
     * @param velocidad
     */
    public void setVelocidad(double velocidad){
        this.velocidad = velocidad;
    }

    //Getters

    /**
     * Metodo que devuelve velocidad
     * @return velocidad
     */
    public double getVelocidad(){
        return this.velocidad;
    }

    //Metodo de accelerar el coche
    public void accelerar(double velocidad){
        System.out.println("La velocidad actual es: " + (this.velocidad += velocidad) + " km/h");
    }

    //Metodo de frenar el coche
    public void frenar(double velocidad){
        System.out.println("La velocidad actual es: " + (this.velocidad -= velocidad) + " km/h");
    }
}
