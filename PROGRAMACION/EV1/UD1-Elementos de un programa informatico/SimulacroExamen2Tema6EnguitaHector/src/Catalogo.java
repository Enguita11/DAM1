import java.time.Period;
import java.util.ArrayList;

public class Catalogo {
    private ArrayList<Videojuego> listaJuegos;

    public Catalogo() {
        this.listaJuegos = new ArrayList<>();
    }

    public Catalogo(ArrayList<Videojuego> listaJuegos) {
        this.listaJuegos = listaJuegos;
    }

    public ArrayList<Videojuego> getListaJuegos() {
        return this.listaJuegos;
    }

    public void mostrarJuegos(){
        for (Videojuego j: listaJuegos){
            System.out.println(j);
        }
    }
    public double horasPromedio(){
        double suma = 0;
        for (Videojuego j : listaJuegos){
            suma += j.getHorasDuracion();
        }
        return suma/listaJuegos.size();
    }

    public Videojuego juegoMasAntiguo(){
        Videojuego masAntiguo = this.listaJuegos.get(0);
        for (Videojuego j: listaJuegos){
            if (j.getFechaLanzamiento().isBefore(masAntiguo.getFechaLanzamiento())){
                masAntiguo = j;
            }
        }
        return masAntiguo;
    }

    public boolean buscarJuego(String busqueda){
        boolean encontrado = false;
        for (Videojuego j: listaJuegos){
            if (j.getTitulo().equalsIgnoreCase(busqueda)||j.getEstudio().equalsIgnoreCase(busqueda)||j.getGenero().equalsIgnoreCase(busqueda)){
                System.out.println(j);
                encontrado = true;
            }
        }
        return encontrado;
    }

    public void añadirVideojuego(Videojuego v){
        this.listaJuegos.add(v);
    }
}
