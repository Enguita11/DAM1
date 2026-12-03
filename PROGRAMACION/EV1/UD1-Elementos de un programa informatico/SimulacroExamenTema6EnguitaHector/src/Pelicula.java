import java.time.LocalDate;
import java.time.Period;

public class Pelicula {
    private String titulo;
    private String director;
    private LocalDate fechaEstreno;
    private int duracionMinutos;
    private String genero;
    private double calificacion;

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public LocalDate getFechaEstreno() {
        return fechaEstreno;
    }

    public void setFechaEstreno(LocalDate fechaEstreno) {
        this.fechaEstreno = fechaEstreno;
    }

    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    public void setDuracionMinutos(int duracionMinutos) {
        this.duracionMinutos = duracionMinutos;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public double getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(double calificacion) {
        this.calificacion = calificacion;
    }

    //CONSTRUCTORES

    public Pelicula(String titulo) {
        this.titulo = titulo;
    }

    public Pelicula(String titulo, String director) {
        this.titulo = titulo;
        this.director = director;
    }

    public Pelicula(String titulo, String director, LocalDate fechaEstreno, int duracionMinutos, String genero, double calificacion) {
        this.titulo = titulo;
        this.director = director;
        this.fechaEstreno = fechaEstreno;
        this.duracionMinutos = duracionMinutos;
        this.genero = genero;
        this.calificacion = calificacion;
    }

    @Override
    public String toString() {
        return "Pelicula{" +
                "titulo='" + titulo + '\'' +
                ", director='" + director + '\'' +
                ", fechaEstreno=" + fechaEstreno +
                ", duracionMinutos=" + duracionMinutos +
                ", genero='" + genero + '\'' +
                ", calificacion=" + calificacion +
                '}';
    }

    public String descripcion(){
        return "La película " + this.titulo + ", dirigida por " + this.director + ", pertenece al género " + this.genero + ".";

    }
    public int calcularAñosPelicula(){
        return Period.between(fechaEstreno, LocalDate.now()).getYears();
    }
}
