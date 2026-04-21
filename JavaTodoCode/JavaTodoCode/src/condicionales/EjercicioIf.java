package condicionales;

import java.util.InputMismatchException;
import java.util.Scanner;

public class EjercicioIf {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese su edad: ");
        int edad = entrada.nextInt();

        if (edad > 18) {
            System.out.println("Eres mayor de edad");
        } else {
            if (edad == 18) {
                System.out.println("Tenes 18 años");
            } else {
                System.out.println("Eres menor de edad");
            }
        }

    }
}
