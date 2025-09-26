package com.ieschabas;
import java.util.Scanner;
/**
 * Clase que define Calculadora
 * @author Deni
 * @version 1.0
 */

public class Calculadora {
    private double numero1;
    private double numero2;
    Scanner scan = new Scanner(System.in); //Importamos scanner para poder usarlo

    //Constructor por defecto
    public Calculadora(){}

    /**
     * Constructor sobrecargado
     * @param numero1
     * @param numero2
     */
    public Calculadora(double numero1, double numero2){
        this.numero1 = numero1;
        this.numero2 = numero2;
    }

    //Setters

    /**
     * Establece numero1
     * @param numero1
     */
    public void setNumero1(double numero1) {
        this.numero1 = numero1;
    }

    /**
     * Establece numero2
     * @param numero2
     */
    public void setNumero2(double numero2) {
        this.numero2 = numero2;
    }

    /**
     * Devuelve numero1
     * @return numero1
     */
    public double getNumero1() {
        return numero1;
    }

    /**
     * Devuelve numero2
     * @return numero2
     */
    public double getNumero2() {
        return numero2;
    }

    /**
     * Metodo que permite al usuario elegir accion
     */
    public void usuario(){
        //Pedimos al usuario que introduce numero
        System.out.println("Introduce primer numero: ");
        setNumero1(scan.nextInt());
        System.out.println("Introduce segundo numero: ");
        setNumero2(scan.nextInt());

        //Esperamos la accion que quiere hacer
        System.out.println("Que quiere hacer?: \n1.Sumar \n2.Restar \n3.Multiplicar \n4.Dividir");
        switch (scan.nextInt()){
            case 1:
                System.out.println("La suma es: " + (numero1+numero2));
                break;
            case 2:
                System.out.println("La resta es: " + (numero1-numero2));
                break;
            case 3:
                System.out.println("La multiplicacion es: " + (numero1*numero2));
                break;
            case 4:
                System.out.println("La division es: " + (numero1/numero2));
                break;
        }
        scan.close();
    }
}
