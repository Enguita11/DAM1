import java.util.ArrayList;

public class Empresa {
    private  ArrayList<Empleado> empleados;

    public Empresa() {
        this.empleados = new ArrayList<>();
    }

    public Empresa(ArrayList<Empleado> empleados) {
        this.empleados = empleados;
    }

    public ArrayList<Empleado> getEmpleados() {
        return empleados;
    }

    public void mostrarElementos(){
        for (Empleado e : empleados){
            System.out.println(e + " ");
        }
    }

    public void setEmpleados(ArrayList<Empleado> empleados) {
        this.empleados = empleados;
    }

    public double salarioPromedio(){
        double suma = 0;
        for (Empleado e : empleados){
            suma += e.salario;
        }
        return suma/empleados.size();
    }
    public Empleado mayorAntiguedad(){
        Empleado viejo = empleados.getFirst();
        for (Empleado e : empleados){
            if (e.getFechaDeContratacion().isBefore(viejo.getFechaDeContratacion())){
                viejo = e;
            }
        }
        return viejo;
    }

    public void buscarEmpleado(String buscar){
        boolean encontrado = false;
        for (Empleado e : empleados){
            if (e.getNombre().equalsIgnoreCase(buscar)){
                encontrado = true;
                System.out.println(e.toString());
            }
        }
        if (!encontrado){
            System.out.println("No está");
        } else {
            System.out.println("Esta");
        }
    }
}
