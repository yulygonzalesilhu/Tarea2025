package Ejercicios;

public class GatoMain {
    public static void main(String[] args) {
        // Primer gato
        Gato gato1 = new Gato();
        gato1.nombre = "Mishito";
        gato1.color = "Blanco";
        gato1.maullar();

        // Segundo gato
        Gato gato2 = new Gato();
        gato2.nombre = "Pelusa";
        gato2.color = "Gris";
        gato2.dormir();



        // Tercer gato
        Gato gato3 = new Gato();
        gato3.nombre = "Garfield";
        gato3.color = "Naranja";
        gato2.maullar();


        // Mensajes
        System.out.println("El primer gato se llama " + gato1.nombre + " y es de color " + gato1.color );
        System.out.println("El segundo gato tiene el nombre: " + gato2.nombre + " y su color es " + gato2.color );
        System.out.println("El tercer gato es " + gato3.nombre + " y su pelaje es de color " + gato3.color );
    }
}
