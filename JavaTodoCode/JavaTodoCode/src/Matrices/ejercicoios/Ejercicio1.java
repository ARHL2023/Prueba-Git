//        Llevar a cabo un programa que incluya un vector que almacene los
//        nombres: Alejandra, Leonardo, Rosa, Guillermo, Gabriel, Daniel,
//        Luisa y Ludmila. Realizar un recorrido del vector para cargar los
//        datos y otro recorrido para mostrar los mismos por pantalla.

package Matrices.ejercicoios;

import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        String nombres[] = new String[8];

        for (int i = 0; i < nombres.length; i++) {
            System.out.println("Ingrese nombre "+(i+1) +": ");
            nombres[i] = entrada.nextLine();
        }

        for (int i = 0; i < nombres.length; i++) {
            System.out.println("Nombre "+(i+1)+": "+nombres[i]);
        }

    }
}
