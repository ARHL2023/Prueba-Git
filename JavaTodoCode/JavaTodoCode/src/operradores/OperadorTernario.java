package operradores;

import java.util.Scanner;

public class OperadorTernario {
    public static void main(String[] args) {

        //programa que dependiendo del alumno nos diga si aprobo o no una materia

        Scanner entrada = new Scanner(System.in);

        double promedio = 0;
        String condicionFinal;
        System.out.println("Ingrese promedio final: ");
        promedio = entrada.nextDouble();

        condicionFinal = (promedio>=7)? "Aprobado" : "Reprobado";

        System.out.println("condicionFinal = " + condicionFinal);

    }
}
