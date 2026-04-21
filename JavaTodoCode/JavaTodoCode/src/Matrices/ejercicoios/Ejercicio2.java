//        Realizar un programa que permita la carga de 10 números en
//        un vector. Una vez cargados, se necesita que el programa
//        determine cual es el mayor y cual es el menor de ellos.

package Matrices.ejercicoios;

public class Ejercicio2 {

    public static void main(String[] args) {

        int numeros [] =  {1,22,3,4,5,66,7,80,9,10};



        //numero mayor
        int mayor = Integer.MIN_VALUE;
        for(int i=0;i<numeros.length;i++){
            if(numeros[i]>mayor){
                mayor = numeros[i];
            }
        }

        //numero menor
        int menor = Integer.MAX_VALUE;
        for(int i=0;i<numeros.length;i++){
            if(numeros[i]<menor){
                menor = numeros[i];
            }
        }

        System.out.println("Mayoy: "+mayor);
        System.out.println("Menor: "+menor);

    }
}
