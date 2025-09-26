package com.ieschabas;

/**
 * Clase que define Circulo
 * @author Deni
 * @version 1.0
 */

public class Circulo {
    private int radio;

    //Constructor por defecto
    public Circulo(){}

    /**
     * Constructor sobrecargado
     * @param radio
     */
    public Circulo(int radio){
        this.radio = radio;
    }

    //Setters
    public void setRadio(int radio) {
        this.radio = radio;
    }

    //Getters
    public int getRadio() {
        return radio;
    }


    /**
     * Calculamos area
     * @return
     */
    public double calcularArea(){
        return (calcularArea() * Math.PI);
    }
}
