//5. Realizar un programa que muestre en pantalla palabras que sean ingresadas por teclado
//        hasta que se ingrese la palabra "salir".

package bucles.ejercicios;

import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        boolean bandera = true;

        while (bandera == true) {
            System.out.println("\nIngrese una palabra: ");
            String palabra = entrada.next();
            if (palabra.equalsIgnoreCase("salir")) {
                bandera = false;
                System.out.println("salimos");
            }
        }


    }
}
