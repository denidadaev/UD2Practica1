package com.ieschabas;
import java.util.Scanner;

/**
 * Clase que define Potencia y Raiz
 * @author Deni
 * @version 1.0
 */

public class MathOperaciones {
    private int numero;

    //Constructor por defecto
    public MathOperaciones(){
    }

    /**
     * Constructor sobrecargado
     * @param numero
     */
    public MathOperaciones(int numero){
        this.numero = numero;
    }

    /**
     * Metodo que establece numero
     * @param numero
     */
    public void setNumero(int numero){
        this.numero = numero;
    }

    /**
     * Metodo que devuelve numero
     * @return numero
     */
    public int getNumero() {
        return numero;
    }

    //Pedimos que el usuario introduzca un numero
    public void usuario(){
        Scanner scan = new Scanner(System.in); //Importamos scanner para poder utilizar
        System.out.println("Introduce un numero"); //Pedimos al usuario que introduce numero
        int numero = scan.nextInt(); //Escaneamos un numero
        setNumero(numero);
    }

    /**
     * Calculamos raiz cuadrada
     * @return
     */
    public double calcularRaizCuadrada(){
        return Math.sqrt(this.numero);
    }

    /**
     * Calculamos potencia
     * @param potencia
     * @return
     */
    public double calcularPotencia(int potencia){
        return Math.pow(this.numero, potencia);
    }
}
