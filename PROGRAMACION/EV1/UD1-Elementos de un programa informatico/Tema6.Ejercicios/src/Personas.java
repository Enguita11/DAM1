import java.util.ArrayList;
import java.util.Arrays;

public class Personas {
    private ArrayList<Persona> listaPersonas;

    public ArrayList<Persona> getPersona() {
        return listaPersonas;
    }

    public Personas() {
        this.listaPersonas = new ArrayList<>();
    }

    public Personas(Persona[] arrayPersonas) {
        this.listaPersonas = new ArrayList<>(Arrays.asList(arrayPersonas));
    }
    public void mostarElementos(){
        for (Persona p: this.listaPersonas){
            System.out.println(p);
        }
    }
    public double mediaPersonas(){
        double suma = 0;
        for (Persona p : listaPersonas){
            suma += p.calcularEdad();
        }
        return suma / listaPersonas.size();
    }
    public Persona masEdad(){
        Persona mayor = listaPersonas.get(0);
        for(Persona m : listaPersonas){
            if (m.calcularEdad() > mayor.calcularEdad()){
                mayor = m;
            }
        }
        return mayor;
    }
}
