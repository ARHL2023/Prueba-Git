package Matrices.Vectores;

import java.util.Scanner;

public class Vectores {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

//        int numeros [] = new int[8];

//        numeros [0] = 1;
//        numeros [1] = 2;
//        numeros [2] = 3;
//        numeros [3] = 4;
//        numeros [4] = 5;
//        numeros [5] = 6;
//        numeros [6] = 7;
//        numeros [7] = 8;

//        System.out.println("El numero del indice 0 es: "+numeros[0]);
//
//        for (int i =0; i<numeros.length; i++){
//            System.out.println("indice "+(i) +" = " + numeros[i]);
//        }

        System.out.print("Ingrese tamaño del vector: ");
        int tamaño = entrada.nextInt();
        int numeros[] = new int[tamaño];

        System.out.println();
        for (int i = 0; i < tamaño; i++) {//carga de datos
            System.out.print("Ingrese valor del indice " + i+": ");
            numeros[i] = entrada.nextInt();
        }

        System.out.println("\nEl vector es: ");
        for (int i = 0; i < tamaño; i++) {//recorrido de datos
            System.out.println("indice " + (i) + " = " + numeros[i]);
        }

    }
}
