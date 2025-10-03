package Ejercicios;

public class Carro {

    // clase tiene su atributos

    // Atributos del carro (características)
    String marca;
    String modelo;
    int anio;
    String estado;

    // Metodo para encender el carro

    void encender() { estado = "Encendido";
        System.out.println("El carro " + marca + " " + modelo + " está " + estado + "."); }


    // Metodo para apagar el carro

    void apagar() { estado = "Apagado";
        System.out.println("El carro " + marca + " " + modelo + " está " + estado + "."); }

    // Metodo para mostrar información del carro

    void mostrarInfo()
    { System.out.println("Marca: " + marca + ", Modelo: " + modelo + ", Año: " + anio);
    }
}
