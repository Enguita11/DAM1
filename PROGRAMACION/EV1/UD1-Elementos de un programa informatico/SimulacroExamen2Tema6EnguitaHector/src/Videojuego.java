import java.time.LocalDate;
import java.time.Period;

public class Videojuego {
    private String titulo;
    private String estudio;
    private LocalDate fechaLanzamiento;
    private int horasDuracion;
    private String genero;
    private double puntuacion;

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getEstudio() {
        return estudio;
    }

    public void setEstudio(String estudio) {
        this.estudio = estudio;
    }

    public LocalDate getFechaLanzamiento() {
        return fechaLanzamiento;
    }

    public void setFechaLanzamiento(LocalDate fechaLanzamiento) {
        this.fechaLanzamiento = fechaLanzamiento;
    }

    public int getHorasDuracion() {
        return horasDuracion;
    }

    public void setHorasDuracion(int horasDuracion) {
        this.horasDuracion = horasDuracion;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public double getPuntuacion() {
        return puntuacion;
    }

    public void setPuntuacion(double puntuacion) {
        this.puntuacion = puntuacion;
    }

    public Videojuego(String titulo) {
        this.titulo = titulo;
    }

    public Videojuego(String titulo, String estudio) {
        this.titulo = titulo;
        this.estudio = estudio;
    }

    public Videojuego(String titulo, String estudio, LocalDate fechaLanzamiento, int horasDuracion, String genero, double puntuacion) {
        this.titulo = titulo;
        this.estudio = estudio;
        this.fechaLanzamiento = fechaLanzamiento;
        this.horasDuracion = horasDuracion;
        this.genero = genero;
        this.puntuacion = puntuacion;
    }

    @Override
    public String toString() {
        return "Videojuego{" +
                "titulo='" + titulo + '\'' +
                ", estudio='" + estudio + '\'' +
                ", fechaLanzamiento=" + fechaLanzamiento +
                ", horasDuracion=" + horasDuracion +
                ", genero='" + genero + '\'' +
                ", puntuacion=" + puntuacion +
                '}';
    }

    public String descripcion(){
        return "El videojuego " + this.titulo + " desarrollado por " + this.estudio + " pertenece al género " + this.genero;
    }

    public int calcularAniosLanzamiento(){
        return Period.between(this.fechaLanzamiento,LocalDate.now()).getYears();
    }
}
