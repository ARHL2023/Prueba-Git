package GPT;

import java.util.Scanner;

public class EjercicioIntegrador1 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

         int tipoCliente;
         int cantidadCursos;
         String incluyeCertificacion;
         double montoTotal;
         String formaPago;

        System.out.print("\n1. Estudiante \n2. Profesional \n3. Empresa ");
        System.out.print("\nSeleccione el tipo de cliente: ");
        tipoCliente = entrada.nextInt();

        System.out.print("Ingrese la cantidad de cursos a comprar: ");
        cantidadCursos = entrada.nextInt();
        if(cantidadCursos<0){
            System.out.println("Cantidad de cursos no válida");
        }

        System.out.print("¿Incluye certificación oficial?: ");
        incluyeCertificacion = entrada.next();

        System.out.print("Ingrese el monto total a pagar: ");

        System.out.print("Seleccione su forma de pago: ");

    }
}
