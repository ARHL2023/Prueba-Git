package _1POO.Logica;

public class Main {
    public static void main(String[] args) {

        _1POO.Logica.Alumno alu1 = new _1POO.Logica.Alumno();
        _1POO.Logica.Alumno alu2 = new _1POO.Logica.Alumno(1, "Andy", "Holguin");

        System.out.println(alu2.toString());

        System.out.println("-------------------------");

        alu1.setId(2);
        alu1.setNombre("Lady");
        alu1.setApellido("Mite");

        System.out.println(alu1.getId());
        System.out.println(alu1.getNombre());
        System.out.println(alu1.getApellido());

        System.out.println("-------------------------");

        System.out.println(alu2.getId());
        System.out.println(alu2.getNombre());
        System.out.println(alu2.getApellido());


    }
}
