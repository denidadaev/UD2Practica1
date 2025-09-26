package com.ieschabas;

/**
 * Clase que representa un alumno con nombre y nota.
 */
public class Alumno {
    // Atributos: variables que almacenan los datos del alumno
    private String nombre; // Nombre del alumno
    private double nota;   // Nota del alumno

    // Constructor: inicializa los atributos al crear un objeto
    public Alumno(String nombre, double nota) {
        this.nombre = nombre; // Asigna el nombre recibido al atributo
        this.nota = nota;     // Asigna la nota recibida al atributo
    }

    // Método para verificar si el alumno aprobó (nota >= 5)
    public boolean aprobado() {
        return nota >= 5; // Devuelve true si la nota es mayor o igual a 5
    }

    // Getter para nombre: devuelve el valor del atributo nombre
    public String getNombre() {
        return nombre;
    }

    // Setter para nombre: permite modificar el atributo nombre
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Getter para nota: devuelve el valor del atributo nota
    public double getNota() {
        return nota;
    }

    // Setter para nota: permite modificar el atributo nota
    public void setNota(double nota) {
        this.nota = nota;
    }

    // Método main: punto de entrada para probar la clase
    public void Alumno() {
    }
}
