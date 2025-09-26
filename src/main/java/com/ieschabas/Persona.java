package com.ieschabas;

/**
 * La clase Persona define un objeto de tipo persona con atributos como,
 * nombre, apellidos, edad, dni y telefono
 * @author Deni
 * @version 1.0
 */

public class Persona {
    //Atributos de la clase
    private int edad;
    private String dni;
    private String nombre;
    private String apellidos;
    private String telefono;

    //Constructores

    /**
     * Constructor por defeto, crea una instancia de persona sin datos
     */

    public Persona(){
    }

    /**
     * Constructor sobrecargado de la clase Persona, crea una instancia con los datos pasados como parametros
     * @param edad
     * @param dni
     * @param nombre
     * @param apellidos
     * @param telefono
     */
    public Persona(int edad, String dni, String nombre, String apellidos, String telefono){
        this.edad = edad;
        this.dni = dni;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.telefono = telefono;
    }

    //Setters

    /**
     * Inserta la edad en el objeto Persona
     * @param edad
     */
    public void setEdad(int edad){
        this.edad = edad;
    }

    /**
     * Inserta el DNI en el objeto Persona
     * @param dni
     */
    public void setDni(String dni){
        this.dni = dni;
    }

    /**
     * Inserta el nombre en el objeto Persona
     * @param nombre
     */
    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    /**
     * Inserta los apellidos en el objeto Persona
     * @param apellidos
     */
    public void setApellidos(String apellidos){
        this.apellidos = apellidos;
    }

    /**
     * Inserta el telefono en el objeto Persona
     * @param telefono
     */
    public void setTelefono(String telefono){
        this.telefono = telefono;
    }

    //Getters

    /**
     * Devuelve la edad del objeto Persona
     * @return Edad
     */
    public int getEdad(){
        return this.edad;
    }
    /**
     * Devuelve el DNI del objeto Persona
     * @return Dni
     */
    public String getDni(){
        return this.dni;
    }
    /**
     * Devuelve el nombre del objeto Persona
     * @return nombre
     */
    public String getNombre(){
        return this.nombre;
    }

    /**
     * Devuelve los apellidos del objeto Persona
     * @return apellidos
     */
    public String getApellidos(){
        return this.apellidos;
    }

    /**
     * Devuelve el telefono del objeto Persona
     * @return telefono
     */
    public String getTelefono() {
        return telefono;
    }

    //Metodo que imprime el objeto

    /**
     * Devuelve el objeto Persona en formato cadena
     * @return cadena con los valores de Persona
     */
    public String toString(){
        return "Nombre: " + this.nombre + "\nApellidos: " + this.apellidos + "\nEdad: " + this.edad + "\nDNI: " + this.dni + "\nTelefono: " + this.telefono;
    }
}