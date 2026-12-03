import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;

public class Videoteca {
    private ArrayList<Pelicula> listaPeliculas;

    public ArrayList<Pelicula> getListaPeliculas() {
        return this.listaPeliculas;
    }

    public Videoteca() {
        this.listaPeliculas = new ArrayList<>();
    }

    public Videoteca(ArrayList<Pelicula> listaPeliculas) {
        this.listaPeliculas = new ArrayList<>(listaPeliculas);
    }

    public void mostarPelis(){
        for (Pelicula p: listaPeliculas){
            System.out.println(p);
        }
    }

    public double promedioDuracion(){
        double suma = 0;
        for(Pelicula p: listaPeliculas){
            suma += p.getDuracionMinutos();
        }
        return suma / listaPeliculas.size();
    }
    public Pelicula masAntigua(){
        Pelicula masAntigua = this.listaPeliculas.get(0);
        for (Pelicula p : listaPeliculas){
            if (p.getFechaEstreno().isBefore(masAntigua.getFechaEstreno())){
                masAntigua = p;
            }
        }
        return masAntigua;
    }
    public void buscarPelis(String busqueda) {
        boolean encontrada = false;
        for (Pelicula p : listaPeliculas) {
            if (p.getTitulo().equalsIgnoreCase(busqueda) ||
                    p.getDirector().equalsIgnoreCase(busqueda) ||
                    p.getGenero().equalsIgnoreCase(busqueda)) {
                encontrada = true;
                System.out.println(p);
            }
        }
        if (!encontrada){
            System.out.println("no se ha encontrado");
        }
    }
    public void anadirPelicula(Pelicula p){
        this.listaPeliculas.add(p);
    }
}
