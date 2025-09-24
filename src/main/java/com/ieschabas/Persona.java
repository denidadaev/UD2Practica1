package com.ieschabas;
public class Persona {
    // Atributos: variables que almacenan los datos de la persona
    private String nombre; // Nombre de la persona
    private int edad;     // Edad de la persona

    // Constructor: inicializa los atributos al crear un objeto
    public Persona(String nombre, int edad) {
        this.nombre = nombre; // Asigna el nombre recibido al atributo
        this.edad = edad;     // Asigna la edad recibida al atributo
    }

    // Método para mostrar la información de la persona
    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre); // Imprime el nombre
        System.out.println("Edad: " + edad);     // Imprime la edad
    }

    // Getter para nombre: devuelve el valor del atributo nombre
    public String getNombre() {
        return nombre;
    }

    // Setter para nombre: permite modificar el atributo nombre
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Getter para edad: devuelve el valor del atributo edad
    public int getEdad() {
        return edad;
    }

    // Setter para edad: permite modificar el atributo edad
    public void setEdad(int edad) {
        this.edad = edad;
    }

    // Método main: punto de entrada para probar la clase
    public static void main(String[] args) {
        // Crear un objeto de la clase Persona con nombre "Deni" y edad 19
        Persona persona1 = new Persona("Deni", 19);
        // Llamar al método para mostrar la información
        persona1.mostrarInformacion();
    }
}