package Ejercicios;

public class Computadora {

    // Atributos
    String marca;
    String procesador;

    // Métodos
    void encender() {
        System.out.println("La computadora " + marca + " está encendida.");
    }

    void mostrarInfo() {
        System.out.println("Marca: " + marca + ", Procesador: " + procesador);
    }

    void apagar() {
        System.out.println("La computadora " + marca + " se ha apagado.");
    }
}
