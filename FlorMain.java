package Ejercicios;

public class FloresMain {
    public static void main(String[] args) {
         // flores
        Flor flor1 = new Flor();
        flor1.nombre = " Girasol ";
        flor1.color = " Amarillo ";
        flor1.tamano = "Pequeño ";
        flor1.mostrarColor();


        Flor flor2 = new Flor();
        flor2.nombre = " Tulipan ";
        flor2.color = " Blanco ";
        flor2.tamano = " Grande ";
        flor2.mostrarColor();


        Flor flor3 = new Flor();
        flor3.nombre = " Clavel ";
        flor3.color = "  Rojo ";
        flor3.tamano = " Mediano ";
        flor3.mostrarColor();
        flor3.moverse();

        System.out.println( " La Flor de " +flor3.nombre+ " es " +flor2.tamano+ "  esta en el jardin");
        System.out.println( " El nombre de esta flor es , " + flor2.nombre + "  es de color " + flor2.color + " , es hermoso");
        System.out.println( " Las Flores de " + flor3.nombre + " y de  " +flor1.nombre +" son lindos ");
    }
}
