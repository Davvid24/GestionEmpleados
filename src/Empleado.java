public class Empleado {


private String dni;
private String nombre;
private String apellido;
private float telefono;
private double salario;

    public Empleado() {
    }

    public Empleado(String dni, String nombre, String apellido, float telefono, double salario) {
        this.dni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.salario = salario;

    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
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

    public float getTelefono() {
        return telefono;
    }

    public void setTelefono(float telefono) {
        this.telefono = telefono;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    @Override
    public String toString() {
        return "empleado{" +
                "dni='" + dni + '\'' +
                ", nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", telefono= 555-" + Math.round(telefono) +
                ", salario=" + salario +
                '}';
    }

    public void compareTo(String dni){
        this.dni = dni;

    }
    /*public int compare(String cadena1, String cadena2){

    }*/
}
