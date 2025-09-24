package com.ieschabas;
public class CuentaBancaria {
    // Atributos: variables que almacenan los datos de la cuenta
    private double saldo;   // Saldo disponible en la cuenta
    private String titular; // Nombre del titular de la cuenta

    // Constructor: inicializa los atributos al crear un objeto
    public CuentaBancaria(String titular, double saldo) {
        this.titular = titular; // Asigna el titular recibido al atributo
        this.saldo = saldo;     // Asigna el saldo recibido al atributo
    }

    // Método para ingresar dinero: añade una cantidad al saldo
    public void ingresar(double cantidad) {
        if (cantidad > 0) { // Verifica que la cantidad sea positiva
            saldo += cantidad; // Aumenta el saldo
            System.out.println("Ingresados " + cantidad + ". Nuevo saldo: " + saldo);
        } else {
            System.out.println("La cantidad debe ser positiva.");
        }
    }

    // Método para retirar dinero: resta una cantidad del saldo
    public void retirar(double cantidad) {
        if (cantidad > 0 && cantidad <= saldo) { // Verifica cantidad válida y saldo suficiente
            saldo -= cantidad; // Reduce el saldo
            System.out.println("Retirados " + cantidad + ". Nuevo saldo: " + saldo);
        } else {
            System.out.println("Cantidad inválida o saldo insuficiente.");
        }
    }

    // Getter para saldo: devuelve el valor del atributo saldo
    public double getSaldo() {
        return saldo;
    }

    // Setter para saldo: permite modificar el atributo saldo
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    // Getter para titular: devuelve el valor del atributo titular
    public String getTitular() {
        return titular;
    }

    // Setter para titular: permite modificar el atributo titular
    public void setTitular(String titular) {
        this.titular = titular;
    }

    // Método main: punto de entrada para probar la clase
    public static void main(String[] args) {
        // Crear un objeto CuentaBancaria con titular "Ana" y saldo inicial 1000
        CuentaBancaria cuenta = new CuentaBancaria("Ana", 1000.0);
        // Probar el método ingresar con 500
        cuenta.ingresar(500.0);
        // Probar el método retirar con 200
        cuenta.retirar(200.0);
        // Mostrar titular y saldo final usando getters
        System.out.println("Titular: " + cuenta.getTitular() + ", Saldo: " + cuenta.getSaldo());
    }
}