/*
Ejercicio: Estacionamiento
        Un administrador de un estacionamiento necesita un programa que
        permita calcular el total a pagar de varios clientes que utilizan el
        servicio.

        El programa debe solicitar por tectado dos datos:
        • La patente del vehículo
        • El tipo de estacionamiento

        Los tipos de estacionamiento disponibles son 3:
        • Por hora (cuyo valor es de $3 USD por hora)                             - 1 HORA O MAS
        • Media jornada (cuyo valor total es de $15 USD y posee 5% de  descuento) - 5 HORAS
        • Jornada completa (cuyo valor fijo es de $30 USD y posee 10% de          - 10 HORAS
        descuento)

        El programa debe calcular el monto a pagar para cada cliente en función
        del tipo de estacionamiento seleccionado. La carga de datos debe
        continuar hasta que el usuario ingrese la palabra "FIN" en lugar de la patente.

        Al finalizar, el programa debe mostrar por pantalla:
        • La cantidad total de estacionamientos por hora
        • La cantidad total de estacionamientos de media jornada
        • La cantidad total de estacionamientos de jornada completa
        • La suma total de ingresos en USD que hubo durante el día.
*/
package bucles;

import java.util.Scanner;

public class EjercicioEstacionamiento {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        String placaVehiculo;
        int tipoEstacionamiento;
        double precio;
        double descuento;
        boolean bandera = true;
        double totalEstacionamientoPorHora = 0;
        int contadorPorHora = 0;
        double totalEstacionamientoMediaJornada = 0;
        int contadorPorHoraMediaJornada = 0;
        double totalEstacionamientoJornadaCompleta = 0;
        int contadorPorHoraJornadaCompleta = 0;
        double total;

        while (bandera == true) {

            System.out.println("\nIngrese la placa del vehiculo: ");
            placaVehiculo = entrada.next();

            System.out.print("Seleccion el tipo de estacionamiento \n1. Por hora \n2.Media jornada \n3.Jornada completa \nOpcion: ");
            tipoEstacionamiento = entrada.nextInt();

            switch (tipoEstacionamiento) {
                case 1:
                    contadorPorHora++;
                    int horas = 3;
                    int cantidadHoras;
                    System.out.println("Ingrese cantidad de horas: ");
                    cantidadHoras = entrada.nextInt();
                    if (cantidadHoras <= 0) {
                        System.out.println("La cantidad de horas debe ser mayor a 0");
                        break;
                    }
                    precio = horas * cantidadHoras;
                    System.out.println("El total a pagar por " + cantidadHoras + " estacionado es de: " + precio);
                    totalEstacionamientoPorHora = totalEstacionamientoPorHora + precio;
                    break;

                case 2:
                    contadorPorHoraMediaJornada++;
                    precio = 15;
                    descuento = 0.05;
                    precio = precio - (precio * descuento);
                    System.out.println("El total a pagar con descuento del 5% es de: " + precio);
                    totalEstacionamientoMediaJornada = totalEstacionamientoMediaJornada + precio;
                    break;

                case 3:
                    contadorPorHoraJornadaCompleta++;
                    precio = 30;
                    descuento = 0.10;
                    precio = precio - (precio * descuento);
                    System.out.println("El total a pagar con descuento del 10% es de: " + precio);
                    totalEstacionamientoJornadaCompleta = totalEstacionamientoJornadaCompleta + precio;
                    break;

                default:
                    System.out.println("Opcion incorrecta (solo elija 1-2-3): ");
            }//fin switch


            System.out.println("Desea continuar: (fin para salir) ");
            String frase = entrada.next();
            if (frase.equalsIgnoreCase("fin")) {
                bandera = false;
                System.out.println("gracias");
            }

        }//fin while

        System.out.println("\ntotalEstacionamientoPorHora = " + totalEstacionamientoPorHora);
        System.out.println("totalEstacionamientoMediaJornada = " + totalEstacionamientoMediaJornada);
        System.out.println("totalEstacionamientoJornadaCompleta = " + totalEstacionamientoJornadaCompleta);

        total = totalEstacionamientoPorHora + totalEstacionamientoMediaJornada + totalEstacionamientoJornadaCompleta;

        System.out.println("total = " + total);


    }
}
