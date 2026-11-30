import java.time.LocalDate;
import java.time.Period;

public class Empleado {
    String nombre;
    String Apellidos;
    LocalDate fechaDeContratacion;
    String dni;
    double salario;
    String puesto;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return Apellidos;
    }

    public void setApellidos(String apellidos) {
        Apellidos = apellidos;
    }

    public LocalDate getFechaDeContratacion() {
        return fechaDeContratacion;
    }

    public void setFechaDeContratacion(LocalDate fechaDeContratacion) {
        this.fechaDeContratacion = fechaDeContratacion;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public String getPuesto() {
        return puesto;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public Empleado(String nombre) {
        this.nombre = nombre;
    }

    public Empleado(String nombre, LocalDate fechaDeContratacion) {
        this.nombre = nombre;
        this.fechaDeContratacion = fechaDeContratacion;
    }

    public Empleado() {
        this.nombre = nombre;
        Apellidos = apellidos;
        this.fechaDeContratacion = fechaDeContratacion;
        this.dni = dni;
        this.salario = salario;
        this.puesto = puesto;
    }

    public void trabajar(){
        System.out.println("Estoy trabajando como " + puesto);
    }

    @Override
    public String toString() {
        return "Empleado{" +
                "nombre='" + nombre + '\'' +
                ", Apellidos='" + Apellidos + '\'' +
                ", fechaDeContratacion=" + fechaDeContratacion +
                ", dni='" + dni + '\'' +
                ", salario=" + salario +
                ", puesto='" + puesto + '\'' +
                '}';
    }

    public void calcularAntiguedad(){
        Period.between(fechaDeContratacion, LocalDate.now());
    }
}
