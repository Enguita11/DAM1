import java.time.LocalDate;

public class DemoCatalogo {
    public static void main(String[] args) {

        Videojuego v1 = new Videojuego("The Legend of Zelda: Breath of the Wild", "Nintendo", LocalDate.of(2017, 3, 3), 50, "Aventura", 9.7);
        Videojuego v2 = new Videojuego("Elden Ring", "FromSoftware", LocalDate.of(2022, 2, 25), 60, "RPG", 9.5);
        Videojuego v3 = new Videojuego("Hollow Knight", "Team Cherry", LocalDate.of(2017, 2, 24), 30, "Metroidvania", 9.2);
        Videojuego v4 = new Videojuego("Dark Souls", "FromSoftware", LocalDate.of(2011, 9, 22), 45, "RPG", 9.1);
        Videojuego v5 = new Videojuego("Hades", "Supergiant Games", LocalDate.of(2020, 9, 17), 25, "Roguelike", 9.3);
        Videojuego v6 = new Videojuego("Red Dead Redemption 2", "Rockstar Games", LocalDate.of(2018, 10, 26), 65, "Acción-Aventura", 10);

        Catalogo catalogo = new Catalogo();

        catalogo.getListaJuegos().add(v1);
        catalogo.getListaJuegos().add(v2);
        catalogo.getListaJuegos().add(v3);
        catalogo.getListaJuegos().add(v4);
        catalogo.getListaJuegos().add(v5);

        catalogo.mostrarJuegos();
        System.out.println(catalogo.horasPromedio());
        System.out.println(catalogo.juegoMasAntiguo());
        v1.descripcion();
        System.out.println();
        for (Videojuego v: catalogo.getListaJuegos()){
            System.out.print("Tiene: " + v.calcularAniosLanzamiento() + " años. ");
            System.out.println(v);
        }
        System.out.println("Buscar por nintendo");
        catalogo.buscarJuego("Nintendo");

        catalogo.añadirVideojuego(v6);
        catalogo.mostrarJuegos();
    }
}
