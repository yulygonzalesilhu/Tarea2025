package Ejercicios;

public class ComputadorasMain {
    public static void main(String[] args) {

        // primera computadora

        Computadora compu1 = new Computadora();
        compu1.marca = "HP";
        compu1.procesador = "Intel Core i5";



        // Segunda computadora
        Computadora compu2 = new Computadora();
        compu2.marca = "Azus";
        compu2.procesador = "M1";


        // Tercera computadora
        Computadora compu3 = new Computadora();
        compu3.marca = "Dell";
        compu3.procesador = "Ryzen 7";

        //  Mensajes
        System.out.println("La primera computadora es de la marca " + compu1.marca + " con procesador " + compu1.procesador);
        System.out.println("La segunda computadora es de la marca " + compu2.marca + " con procesador " + compu2.procesador);
        System.out.println("La tercera computadora es de la marca " + compu3.marca + " con procesador " + compu3.procesador);
    }
}

