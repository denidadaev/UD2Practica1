package com.ieschabas;


public class Main {
    public static void main(String[] args) {
        //Instanciamos un objeto Persona
        Persona persona1 = new Persona();
        //Hemos añadido datos al objeto persona1
        persona1.setNombre("Deni");
        persona1.setApellidos("Dadaev");
        persona1.setDni("Y5771784V");
        persona1.setEdad(19);
        persona1.setTelefono("+34674568379");
        //Imprimimos los datos por consola
        System.out.println(persona1.toString());

        //Instanciamos un objeto Persona con constructor sobrecargado
        Persona persona2 = new Persona(19, "Y5771784V", "Deni", "Dadaev", "+34674568379");
        System.out.println(persona2.toString());

        //Cambiamos la edad a 50 e imprimir el objeto
        persona1.setEdad(50);
        //Comprobamos que la edad se ha establecido
        System.out.println("Nueva edad: " + persona1.getEdad());
        //Imprimimos todo el objeto
        System.out.println(persona1.toString());

        //Uso de la clase Rectangulo
        Rectangulo rectangulo1 = new Rectangulo();
        Rectangulo rectangulo2 = new Rectangulo(2.3, 2.5);

        //Setear la base y la altura de rectangulo1
        rectangulo1.setBase(5.2);
        rectangulo1.setAltura(6.2);

        System.out.println("Area del rectangulo 1: " + rectangulo1.calcularArea());
        System.out.println("Area del rectangulo 2: " + rectangulo2.calcularArea());

        //Uso de la clase CuentaBancaria
        CuentaBancaria cuentaBancaria1 = new CuentaBancaria();
        cuentaBancaria1.ingresar(500, "Deni");

        //Uso de la clase coche
        Coche honda = new Coche(50);
        honda.accelerar(20);
        honda.frenar(10);

        //Utilizamos clase PotenciaYRaiz
        MathOperaciones  raiz = new MathOperaciones();
        raiz.usuario();
        System.out.println("La raiz cuadrada es: " + raiz.calcularRaizCuadrada());
        MathOperaciones potencia = new MathOperaciones();
        potencia.usuario();
        System.out.println("La potencia es: " + potencia.calcularPotencia(2));

        //Uso de la clase Libro
        Libro libro1 = new Libro("Cien Años de Soledad", "Gabriel García Márquez", 400);
        libro1.mostrarinformacion();

        //Uso de la clase alumno
        Alumno alumno1 = new Alumno("Deni", 19);
        System.out.println(alumno1.aprobado());

        //Uso de la clase Circulo
        Circulo circulo = new Circulo(5);
        System.out.println("La area es: " + circulo.calcularArea());

        //Uso de la clase Calculadora
        Calculadora calculadora = new Calculadora();
        calculadora.usuario();

    }
}