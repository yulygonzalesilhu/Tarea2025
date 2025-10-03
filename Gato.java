package Ejercicios;

public class Gato {

        // Atributos: características basicas
        String nombre;     // Nombre del gato
        String color;      // Color del gato

        // Metodo para maullar
        void maullar() {
            System.out.println("El gato " + nombre + " está maullando: ¡Miau!");
        }

        // Metodo para mostrar información
        void mostrarInfo() {
            System.out.println("Nombre: " + nombre + ", Color: " + color);
        }

        // Metodo adicional: dormir
        void dormir() {
            System.out.println("El gato " + nombre + " está durmiendo tranquilamente.");
        }
    }