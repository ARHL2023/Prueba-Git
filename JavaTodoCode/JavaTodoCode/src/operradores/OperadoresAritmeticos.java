package operradores;

import java.util.Scanner;

public class OperadoresAritmeticos {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese primer numero: ");
        int numero1 = entrada.nextInt();
        System.out.print("Ingrese segundo numero: ");
        int numero2 = entrada.nextInt();

        int suma = numero1 + numero2;
        int resta = numero1 - numero2;
        int producto = numero1 * numero2;
        double division = (double)numero1 / numero2;

        System.out.println("suma = " + suma);
        System.out.println("resta = " + resta);
        System.out.println("producto = " + producto);
        System.out.println("division = " + division);

    }
}
