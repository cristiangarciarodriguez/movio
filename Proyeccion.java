
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Proyeccion {

    private static int contadorProyecciones = 1;
    private final int FILAS = 10;
    private final int COLUMNAS = 20;

    private String codigo;
    private Pelicula pelicula;
    private ArrayList<Cliente> asistentes = new ArrayList<>();
    private Butaca[][] butacas;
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
        this.butacas = new Butaca[FILAS][COLUMNAS];
        inicializarButacas();
    }

    private void inicializarButacas() {
        for (int i = 0; i < this.FILAS; i++) {
            for (int j = 0; j < this.COLUMNAS; j++) {
                char letra = (char) ('A' + j);
                String codigoButaca = (i + 1 + "" + letra);
                this.butacas[i][j] = new Butaca(codigoButaca);
            }
        }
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

    // ========== MÉTODOS ========== //
    public boolean registrarAsistente(Cliente cliente) {
        boolean registrado = false;

        if (!clienteEnProyeccion(cliente)) {
            for (int i = 0; i < butacas.length && !registrado; i++) {

                for (int j = 0; j < butacas[i].length && !registrado; j++) {
                    Butaca butacaActual = butacas[i][j];

                    if (butacaActual.ocuparButaca(cliente)) {
                        registrado = true;
                    }
                }
            }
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

    public boolean clienteEnProyeccion(Cliente cliente) {
        boolean estaRegistrado = false;
        for (int i = 0; i < butacas.length && !estaRegistrado; i++) {
            for (int j = 0; j < butacas[i].length && !estaRegistrado; j++) {
                if (butacas[i][j].getCliente() != null && butacas[i][j].getCliente().getDni().equalsIgnoreCase(cliente.getDni())) {
                    estaRegistrado = true;
                }
            }
        }
        return estaRegistrado;
    }

    public boolean aforoCompleto() {
        boolean proyeccionCompleta = true;
        for (int i = 0; i < butacas.length && proyeccionCompleta; i++) {
            for (int j = 0; j < butacas[i].length && proyeccionCompleta; j++) {
                Butaca butacaActual = butacas[i][j];
                if (butacaActual.libre) {
                    proyeccionCompleta = false;
                }
            }
        }
        return proyeccionCompleta;
    }
}
