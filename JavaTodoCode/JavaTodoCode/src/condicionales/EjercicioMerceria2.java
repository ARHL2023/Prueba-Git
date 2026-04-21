package condicionales;/*
Ejercicio: Mercería
        Una mercería vende canutillos y mostacillas al por mayor mediante su
        página web. Como se trata de una mercería mayorista, solicita la
        cantidad de paquetes en cada venta y dependiendo de esta realiza los
        siguientes controles:

        •Si la cantidad de productos es menor a 5:
         Se debe emitir un mensaje indicando que no se permiten compras inferiores a 5 productos.

        •Si la cantidad de productos es mayor o igual a 5 pero menor o iqual a 15:
         Se debe emitir un mensaje que el costo de envío es de $10 USD.

        •Si la cantidad de productos es mayor a 15:
         Se debe emitir un mensaje de que el envío es gratuito.

         Realizar el programa necesario para llevar a cabo los 3 controles citados.


        Punto Extra

        Solicitar, además de la cantidad de paquetes, el costo total que suma
        compra en USD. Y aplicar las siguientes promociones:

        • Si el monto total es inferior a 100 USD:
          No hay promociones. Informar cuantos $USD más necesita para poder entrar a una promoción.

        • Si el monto supera los 100 USD pero es menor a los 300:
         Informar que posee un un descuento del 5% sobre el total.
         Especificar cuánto sería el nuevo monto total con descuento.

        • Si el monto supera los 300 USD:
        Informar que posee un descuento del 10%. Especificar cuánto sería el nuevo monto total con descuento.

*/

import java.util.Scanner;

public class EjercicioMerceria2 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int cantidadadPaquetes;
        double montoTotal;
        double diferencia;
        double descuento;
        double totalConDescuento;

        System.out.println("Ingrese cantidad de paquetes: ");
        cantidadadPaquetes = entrada.nextInt();

        if(cantidadadPaquetes<5){
            System.out.println("no se permiten compras inferiores a 5");
        }

        else{
            System.out.println("Ingrese monto total: ");
            montoTotal = entrada.nextDouble();
            if(cantidadadPaquetes>=5 && cantidadadPaquetes<=15){
                montoTotal +=10;
                System.out.println("el costo de envío es de $10 USD");
            }
            else {
                System.out.println("el envío es gratuito");
            }

            if(montoTotal<100){
                diferencia = 100 - montoTotal;
                System.out.println("No entra en promocion le faltan $"+diferencia);
            }
            else {
                if(montoTotal>100 && montoTotal<300){
                    descuento = 0.05;
                    totalConDescuento = montoTotal - (montoTotal*descuento);
                    System.out.println("El Monto total con descuento del 5% es: "+totalConDescuento);
                }
                else{
                    descuento = 0.10;
                    totalConDescuento = montoTotal - (montoTotal*descuento);
                    System.out.println("El Monto total con descuento del 10% es: "+totalConDescuento);

                }
            }

        }//cierre else


    }
}

