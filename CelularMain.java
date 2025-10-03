package Ejercicios;

public class Celular {
    // Atributos

    String marca;
    String modelo;
    int almacenamiento; // en GB
    double precio;      // en dólares

    // Metodo para encender
    void encender() {
        System.out.println("El celular " + marca + " " + modelo + " está encendido.");
    }

    void mostrarInfo() {
        System.out.println("Marca " + marca + ", Modelo  " + modelo + ", Almacenamiento " + almacenamiento + "GB, Precio $" + precio);


    }
}