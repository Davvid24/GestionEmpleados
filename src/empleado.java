public class empleado {



private String dni;
private String nombre;
private String apellido;
private float telefono;
private double salario;

    public empleado() {
    }

    public empleado(String dni, String nombre, String apellido, float telefono, double salario) {
        this.dni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.salario = salario;
    }
    public void compareTo(String dni){
        this.dni = dni;

    }
}
