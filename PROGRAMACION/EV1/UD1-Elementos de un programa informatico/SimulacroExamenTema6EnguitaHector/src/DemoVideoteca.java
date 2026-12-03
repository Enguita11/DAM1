import java.time.LocalDate;
import java.util.Scanner;

public class DemoVideoteca {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Pelicula p1 = new Pelicula("hola", "Pascual", LocalDate.of(1999, 9, 10), 90, "Accion", 9.6);
        Pelicula p2 = new Pelicula("que", "Manuel", LocalDate.of(1995, 9, 10), 120, "Comedia", 8.6);
        Pelicula p3 = new Pelicula("tal", "Pascual", LocalDate.of(1996, 9, 10), 60, "Thriller", 7.6);
        Pelicula p4 = new Pelicula("estas", "Pascual", LocalDate.of(1989, 9, 10), 70, "Misterio", 6.6);
        Pelicula p5 = new Pelicula("adios", "Luis", LocalDate.of(2005, 5, 20), 105, "Drama", 7.8);

        Videoteca videoteca = new Videoteca();

        videoteca.getListaPeliculas().add(p1);
        videoteca.getListaPeliculas().add(p2);
        videoteca.getListaPeliculas().add(p3);
        videoteca.getListaPeliculas().add(p4);

        videoteca.mostarPelis();
        System.out.println("Promedio " + videoteca.promedioDuracion());
        System.out.println("Pelicula mas antigua " + videoteca.masAntigua());

        System.out.println("Busca pelicula por titulo, genero o director: ");
        System.out.println("buscar por comedia ");
        videoteca.buscarPelis("Comedia");
        videoteca.anadirPelicula(p5);
        videoteca.mostarPelis();
    }
}
