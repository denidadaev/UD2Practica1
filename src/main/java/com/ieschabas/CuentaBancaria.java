package com.ieschabas;

/**
 * Clase que define Cuenta bancaria
 * @author Deni
 * @version 1.0
 */

public class CuentaBancaria {
    private double saldo;
    private String titular;

    //Constructor por defecto de la clase Rectangulo
    public CuentaBancaria() {
    }

    /**
     * Constructor sobrecargado de la clase CuentaBancaria
     * @param saldo
     * @param titular
     */
    public CuentaBancaria(double saldo,String titular){
        this.saldo = saldo;
        this.titular = titular;
    }

    //Setters

    /**
     * Metodo que establece Saldo
     * @param saldo
     */
    public void setSaldo(double saldo){
        this.saldo = saldo;
    }

    /**
     * Metodo que establece Titular
     * @param titular
     */
    public void setTitular(String titular){
        this.titular=titular;
    }

    //Getters

    /**
     * Metodo que devuelve el saldo
     * @return
     */
    public double getSaldo(){
        return this.saldo;
    }

    /**
     * Metodo que devuelve el titular
     * @return
     */
    public String getTitular(){
        return this.titular;
    }


    //Metodo de ingresar dinero
    public void ingresar(double ingreso, String titular){
        this.saldo += ingreso;
        System.out.println("Saldo actual: " + this.saldo + " del titular: " + titular);
    }

    //Metodo de retirar dinero
    public void retirar(double retiro, String titular){
        this.saldo -= retiro;
        System.out.println("Saldo actual: " + this.saldo + " del titular: " + titular);
    }
}
