package _1POO.Logica;

public class Alumno {


    //ATRIBUTOS
    int id;
    String nombre;
    String apellido;

    //CONSTRUCTOR VACIO
    public Alumno() {
    }

    //CONSTRUCTOR
    public Alumno(int id, String nombre, String apellido) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
    }

    //GETTER Y SETTERS
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    @Override
    public String toString() {
        return "Alumno{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                '}';
    }

    //METODOS
    public void mostrarNombre() {
        System.out.println("Mi nombre es Andy");
    }

}
