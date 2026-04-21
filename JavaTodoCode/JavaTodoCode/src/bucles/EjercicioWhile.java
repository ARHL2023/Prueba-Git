package bucles;

import java.util.Scanner;

public class EjercicioWhile {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        //bucle controlado por conrador
//        int contador = 0;
//
//        while (contador<10)
//            {
//                System.out.println(" Estoy en la vuelta: "+contador);
//                contador++;
//            }

        //bucle controlado por centinela
        boolean bandera = true;
        String respuesta;

         while (bandera == true){
             System.out.println("\nEl valor de mi bandera es: "+bandera);
             System.out.println("Estas actuakmente suscrito? ");
             System.out.println("Queres desuscribirte? escriba (si/SI) para salir");
             respuesta = entrada.next();

             if(respuesta.equalsIgnoreCase("si")){
                 bandera = false;
             }

         }

    }
}
