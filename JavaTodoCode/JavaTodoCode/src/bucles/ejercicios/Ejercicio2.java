//          2.
//        Realizar un programa que dado por teclado un límite numérico (por ejemplo 100) muestre en
//        pantalla todos los números hasta ese límite (empezando por 1).

package bucles.ejercicios;

import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int numero;

        System.out.println("Ingrese un numero: ");
        numero = entrada.nextInt();

        for (int i = 0; i < numero; i++) {
            System.out.println(i+1);
        }

    }
}
