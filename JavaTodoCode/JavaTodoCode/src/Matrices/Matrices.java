package Matrices;

import java.util.Scanner;

public class Matrices {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int matriz[][] = new int[3][3];

        //recorrido de matrices
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.println("Ingrese valor para la fila: " + i + " columna " + j + ": ");
                matriz[i][j] = entrada.nextInt();
            }
        }

        //recorrido y muestra
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.println("Fila: " + i + " columna: " + j + " = " + matriz[i][j]);
            }
        }


    }
}
