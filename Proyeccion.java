
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;

public class Proyeccion {

    private static int contadorProyecciones = 1;
    public static final int FILAS = 10;
    public static final int COLUMNAS = 20;

    private String codigo;
    private Pelicula pelicula;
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
        char letra;
        String codigoButaca;
        for (int i = 0; i < this.FILAS; i++) {
            for (int j = 0; j < this.COLUMNAS; j++) {
                letra = (char) ('A' + j);
                codigoButaca = (i + 1 + "" + letra);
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

    public String toStringLinea() {
        DateTimeFormatter formatoHoras = DateTimeFormatter.ofPattern("HH:mm");

        return codigo + " | " + pelicula.getTitulo() + " | "
                + inicio.format(formatoHoras) + "-" + fin.format(formatoHoras);
    }
    // ========== MÉTODOS ========== //

    public boolean registrarAsistente(Cliente cliente) {
        boolean registrado = false;
        if (!clienteEnProyeccion(cliente)) {
            Butaca butacaActual;
            for (int i = 0; i < butacas.length && !registrado; i++) {

                for (int j = 0; j < butacas[i].length && !registrado; j++) {
                    butacaActual = butacas[i][j];

                    if (butacaActual.ocuparButaca(cliente)) {
                        registrado = true;
                    }
                }
            }
        }
        return registrado;
    }

    public ArrayList<Boolean> registrarAsistenteEnButaca(Cliente cliente, Butaca butaca) {

        ArrayList<Boolean> resultado = new ArrayList<>(Arrays.asList(false, false, false, false));

        // [0] → True si registro correcto
        // [1] → True si cliente NO está en la proyección
        // [2] → True si butaca libre
        // [3] → False si el aforo está completo
        if (!clienteEnProyeccion(cliente)) {
            resultado.set(1, true);

            if (!aforoCompleto()) {
                resultado.set(3, true);
                if (butaca.ocuparButaca(cliente)) {
                    resultado.set(2, true);
                    resultado.set(0, true);
                }
            }
        }
        return resultado;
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
        Butaca butacaCliente = buscarButacaCliente(cliente);
        if (butacaCliente != null) {
            butacaCliente.liberarButaca();
            cancelado = true;
        }
        return cancelado;
    }

    public String mostrarAsistentes() {
        String listaAsistentes = "";
        if (estaVacia()) {
            listaAsistentes = "No hay asistentes en la proyección";
        } else {
            for (Butaca[] fila : butacas) {
                for (Butaca butaca : fila) {
                    if (!butaca.estaLibre()) {
                        listaAsistentes += " - " + butaca.getCliente().getNombre()
                                + " " + butaca.getCliente().getApellido()
                                + " (" + butaca.getCliente().getDni() + ")"
                                + "\n";
                    }
                }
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

    public Butaca buscarButacaCliente(Cliente cliente) {
        Butaca butaca = null;
        if (clienteEnProyeccion(cliente)) {
            boolean butacaEncontrada = false;
            for (int i = 0; i < butacas.length && !butacaEncontrada; i++) {
                for (int j = 0; j < butacas[i].length && !butacaEncontrada; j++) {

                    if (butacas[i][j].getCliente() != null && butacas[i][j].getCliente().getDni().equalsIgnoreCase(cliente.getDni())) {
                        butacaEncontrada = true;
                        butaca = butacas[i][j];
                    }
                }
            }
        }
        return butaca;
    }

    public boolean aforoCompleto() {
        boolean proyeccionCompleta = true;
        for (int i = 0; i < butacas.length && proyeccionCompleta; i++) {
            for (int j = 0; j < butacas[i].length && proyeccionCompleta; j++) {
                Butaca butacaActual = butacas[i][j];

                if (butacaActual.estaLibre()) {
                    proyeccionCompleta = false;
                }
            }
        }
        return proyeccionCompleta;
    }

    public boolean estaVacia() {
        boolean vacia = true;
        for (int i = 0; i < butacas.length && vacia; i++) {
            for (int j = 0; j < butacas[i].length && vacia; j++) {
                Butaca butacaActual = butacas[i][j];
                if (!butacaActual.estaLibre()) {
                    vacia = false;
                }
            }
        }
        return vacia;
    }

    public Butaca buscarButacaCodigo(String codigo) {
        Butaca butaca = null;
        boolean butacaEncontrada = false;

        for (int i = 0; i < butacas.length && !butacaEncontrada; i++) {
            for (int j = 0; j < butacas[i].length && !butacaEncontrada; j++) {

                if (butacas[i][j].getCodigo().equalsIgnoreCase(codigo)) {
                    butacaEncontrada = true;
                    butaca = butacas[i][j];
                }
            }
        }
        return butaca;
    }

    public String visualizarButacas() {
        String letrasColumnas = "    ";
        for (int j = 0; j < butacas[0].length; j++) {
            char letra = (char) ('A' + j);
            letrasColumnas += letra + "   ";
        }
        String matriz = letrasColumnas + "\n\n";
        for (int i = 0; i < butacas.length; i++) {
            if ((i + 1) >= 10) {
                matriz += (i + 1) + " ";
            } else {
                matriz += (i + 1) + "  ";
            }
            for (int j = 0; j < butacas[i].length; j++) {
                Butaca butacaActual = butacas[i][j];
                if (butacaActual.estaLibre()) {
                    matriz += "[O] ";
                } else {
                    matriz += "[X] ";
                }
            }
            matriz += "\n\n";
        }
        return matriz;
    }

    public int contarAsistentes() {
        int numeroAsistentes = 0;
        if (!estaVacia()) {
            for (Butaca[] fila : butacas) {
                for (Butaca butaca : fila) {
                    if (!butaca.estaLibre()) {
                        numeroAsistentes++;
                    }
                }
            }
        }
        return numeroAsistentes;
    }
}
