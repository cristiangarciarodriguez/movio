
import java.time.*;
import java.time.format.DateTimeFormatter;

public class Proyeccion {

    private static int contadorProyecciones = 1;

    private String codigo;
    private Pelicula pelicula;
    private LocalDateTime inicio;
    private LocalDateTime fin;

    public Proyeccion(Pelicula pelicula, LocalDateTime inicio) {
        generarCodigo();
        this.pelicula = pelicula;
        this.inicio = inicio;
        calcularHoraFin();
    }

    public String getCodigo() {
        return codigo;
    }

    public Pelicula getPelicula() {
        return pelicula;
    }

    public void setPelicula(Pelicula pelicula) {
        this.pelicula = pelicula;
    }

    public LocalDateTime getInicio() {
        return inicio;
    }

    public void setInicio(LocalDateTime inicio) {
        this.inicio = inicio;
        calcularHoraFin();
    }

    public LocalDateTime getFin() {
        return fin;
    }

    private void generarCodigo() {
        this.codigo = "PR-" + contadorProyecciones;
        contadorProyecciones++;
    }

    private void calcularHoraFin() {
        fin = inicio.plusMinutes(pelicula.getDuracion());
    }

    @Override
    public String toString() {

        DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter formatoHoras = DateTimeFormatter.ofPattern("HH:mm");

        return "\n----- PROYECCIÓN (" + codigo + ") -----\n"
                + "Película: " + pelicula.getTitulo() + "\n"
                + "Fecha: " + inicio.format(formatoFecha)
                + " | " + inicio.format(formatoHoras) + " - " + fin.format(formatoHoras) + "\n"
                + "-----------------------------";
    }

}
