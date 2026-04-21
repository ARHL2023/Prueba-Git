//3. Realizar un programa que muestre por pantalla los números del 200 al 250 saltando de 2 en
//        dos. La secuencia debería ser: 200…202…204…etc.


package bucles.ejercicios;

public class Ejercicio3 {
    public static void main(String[] args) {

        int i = 200;

        while (i<=250){
            System.out.println(i);
            i+=2;
        }

//        for (int i = 200; i <= 250; i += 2) {
//            System.out.println(i);
//        }


    }
}
