
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Proyeccion {

    private static int contadorProyecciones = 1;

    private String codigo;
    private Pelicula pelicula;
    private ArrayList<Cliente> asistentes = new ArrayList<>();
    private LocalDateTime inicio;
    private LocalDateTime fin;

    /**
     * Constructor de la clase Proyeccion. Crea una nueva proyección para una
     * película en un momento de inicio determinado. El código de la proyección
     * se genera automáticamente y la hora de fin se calcula a partir de la
     * duración de la película.
     *
     * @param pelicula Película que se proyectará.
     *
     * @param inicio Fecha y hora de inicio de la proyección. Inicio se
     * introduce con el siguiente formato: {@code LocalDateTime inicio =
     * LocalDateTime.of(año, mes, dia, hora, minuto)}. Ejemplo: {@code LocalDateTime
     * inicio = LocalDateTime.of(2026, 3, 8, 18, 30)}
     */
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

    public ArrayList<Cliente> getAsistentes() {
        return asistentes;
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

    public boolean registrarAsistente(Cliente cliente) {
        boolean registrado = false;
        if (!asistentes.contains(cliente)) {
            asistentes.add(cliente);
        }
        return registrado;
    }

    public boolean finalizada() {
        LocalDateTime ahora = LocalDateTime.now();
        boolean finalizada = false;
        if (getFin().isBefore(ahora)) {
            finalizada = true;
        }
        return finalizada;
    }

    public boolean cancelarAsistente(Cliente cliente) {
        boolean cancelado = false;
        if (asistentes.contains(cliente)) {
            asistentes.remove(cliente);
            cancelado = true;
        }
        return cancelado;
    }

    public String mostrarAsistentes() {
        String listaAsistentes = "";
        if (asistentes.isEmpty()) {
            listaAsistentes = "No hay asistentes en la proyección";
        } else {
            for (Cliente cliente : asistentes) {
                listaAsistentes += " - " + cliente.getNombre() + " " + cliente.getApellido();
            }
        }
        return listaAsistentes;

    }
}
