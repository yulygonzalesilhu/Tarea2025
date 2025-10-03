package Ejercicios;

public class Flor {

    // Atributos
    String nombre;
    String color;
    String tamano ;

    //metodos
    void mostrarNombre(){
        System.out.println("El Nombre de la Flor es" +nombre+ "es de color ");
    }
    void mostrarColor(){
        System.out.println("Los "+nombre + " son de color" + color);

    }
    void mostrarTamaño(){
        System.out.println("La flor de nombre " + nombre+ "es "+ tamano);
    }
    void moverse(){
        System.out.println(" La Flor  de" + nombre +"se esta moviendo");
    }

}