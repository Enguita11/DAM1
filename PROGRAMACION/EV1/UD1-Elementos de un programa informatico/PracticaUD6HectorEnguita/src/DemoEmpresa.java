import java.time.LocalDate;
import java.util.Scanner;

public class DemoEmpresa {
    static void main() {
        Scanner sc = new Scanner(System.in);
        Empleado e1 = new Empleado("Pascual", "Sanchez", LocalDate.of(2000, 9, 1), "18458365C", 1300.0, "informatica");
        Empleado e2 = new Empleado("Manuel", "Ciro", LocalDate.of(2001, 1, 2), "18452395>", 1200.0, "recursos humanos");
        Empleado e3 = new Empleado("Ramiro", "Garcia", LocalDate.of(2002, 2, 3), "18412366K", 1100.0, "informatica");
        Empleado e4 = new Empleado("Elsa", "Lozano", LocalDate.of(2003, 3, 4), "18476365M", 1600.0, "ventas");
        Empleado e5 = new Empleado("Marta", "Dia<", LocalDate.of(2004, 4, 5), "18452398L", 1900.0, "recursos humanos");

        Empresa empresa1 = new Empresa();

        empresa1.getEmpleados().add(e1);
        empresa1.getEmpleados().add(e2);
        empresa1.getEmpleados().add(e3);
        empresa1.getEmpleados().add(e4);
        empresa1.getEmpleados().add(e5);

        empresa1.mostrarElementos();
        System.out.println("El salario promedio es: " + empresa1.salarioPromedio());
        System.out.println("El empleado con mas antiguedad es: " + empresa1.mayorAntiguedad());


        do {
            System.out.println("Empleado que quieras buscar: (Poner dos veces el nombre)");
            sc.nextLine();
        } while (!sc.hasNextLine());
        String sujeto = sc.nextLine();
        empresa1.buscarEmpleado(sujeto);
    }


}
