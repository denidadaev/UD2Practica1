package com.ieschabas;

/**
 * Clase que representa una cuenta bancaria con saldo y titular.
 */
public class CuentaBancaria {
    // Atributos privados para almacenar el saldo y el titular
    private double saldo;
    private String titular;

    /**
     * Constructor que inicializa una cuenta bancaria
     * @param titular El nombre del titular de la cuenta
     * @param saldo El saldo inicial de la cuenta
     */
    public CuentaBancaria(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }

    /**
     * Método para ingresar dinero en la cuenta
     * @param cantidad La cantidad a ingresar
     */
    public void ingresarDinero(double cantidad) {
        if (cantidad > 0) {
            saldo += cantidad; // Suma la cantidad al saldo
        }
    }

    /**
     * Método para retirar dinero de la cuenta
     * @param cantidad La cantidad a retirar
     * @return true si la retirada es exitosa, false si no hay suficiente saldo
     */
    public boolean retirarDinero(double cantidad) {
        if (cantidad > 0 && saldo >= cantidad) {
            saldo -= cantidad; // Resta la cantidad del saldo
            return true;
        }
        return false;
    }

    /**
     * Getter para obtener el saldo
     * @return El saldo actual
     */
    public double getSaldo() {
        return saldo;
    }

    /**
     * Getter para obtener el titular
     * @return El nombre del titular
     */
    public String getTitular() {
        return titular;
    }
}
