import java.time.LocalDate;

public class DemoPersonas {
    public static void main(String[] args) {
        Persona p1 = new Persona("Hector", "Enguita", LocalDate.of(2007,8,19), "18471159C", 'M');
        Persona p2 = new Persona("Manuel", "Rodriguez", LocalDate.of(2005,2,9), "18671159U", 'M');
        Persona p3 = new Persona("Pedro", "Enguita", LocalDate.of(1973,2,28), "18471459I", 'M');
        Persona p4 = new Persona("Elsa", "Enguita", LocalDate.of(2003,3,18), "18434159O", 'F');
        Persona p5 = new Persona("Mapi", "Sierra", LocalDate.of(1973,11,7), "18471769P", 'F');

        Personas personas = new Personas();
        Persona[] array = {p1, p2, p3, p4, p5};
        Personas grupo = new Personas(array);
        //Personas personas = new Personas();
        //personas.getPersona().add(p1)
        //personas.getPersona().add(p2)
        //personas.getPersona().add(p3)
        //personas.getPersona().add(p4)
        //personas.getPersona().add(p5)

        System.out.println(p1.saludar());
        System.out.println(p1.calcularEdad());
        grupo.mostarElementos();
        System.out.println("Media de edad: " + grupo.mediaPersonas());
        System.out.println("Persona mas vieja: " + grupo.masEdad());
    }
}
