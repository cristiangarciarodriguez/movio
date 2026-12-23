
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;

/**
 * Esta clase representa una proyección de una película dentro del cine.
 *
 * Una proyección indica cuándo se va a emitir una {@link Pelicula} y también
 * gestiona las {@link Butaca} disponibles para los asistentes.
 *
 * Cada proyección tiene un código único, una hora de inicio y una hora de fin
 * que se calcula automáticamente en función de la duración de la película.
 *
 * Además, cada proyección cuenta con una matriz de butacas que permite
 * registrar clientes, consultar aforo y mostrar la ocupación de la sala.
 *
 * @author Cristian
 * @since 1.0
 * @version 1.0
 * @see Sala
 * @see Pelicula
 */
public class Proyeccion {

    /**
     * Contador que se utiliza para generar códigos únicos de proyección.
     */
    private static int contadorProyecciones = 1;
    public static final int FILAS = 10;
    public static final int COLUMNAS = 20;

    private String codigo;
    private Pelicula pelicula;
    private Butaca[][] butacas;
    private LocalDateTime inicio;
    private LocalDateTime fin;

    /**
     * Crea una nueva proyección para una película en una fecha y hora
     * determinadas.
     *
     * Al crear la proyección se genera automáticamente un código, se calcula la
     * hora de fin y se inicializa la matriz de butacas.
     *
     * @param pelicula película que se va a proyectar
     * @param inicio fecha y hora de inicio de la proyección
     */
    public Proyeccion(Pelicula pelicula, LocalDateTime inicio) {
        generarCodigo();
        this.pelicula = pelicula;
        this.inicio = inicio;
        calcularHoraFin();
        this.butacas = new Butaca[FILAS][COLUMNAS];
        inicializarButacas();
    }

    /**
     * Crea todas las butacas de la proyección y les asigna un código.
     *
     * El formato del código combina el número de fila con una letra, por
     * ejemplo: {@code 1A}, {@code 1B}, {@code 2A}, etc.
     */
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
        if (pelicula != null) {
            this.pelicula = pelicula;
            calcularHoraFin();
        }
    }

    public LocalDateTime getInicio() {
        return inicio;
    }

    /**
     * Cambia la fecha y hora de inicio de la proyección.
     *
     * Al cambiar la hora de inicio, la hora de fin se vuelve a calcular
     * automáticamente.
     *
     * @param inicio nueva fecha y hora de inicio
     */
    public void setInicio(LocalDateTime inicio) {
        this.inicio = inicio;
        calcularHoraFin();
    }

    public LocalDateTime getFin() {
        return fin;
    }

    /**
     * Genera automáticamente el código de la proyección.
     *
     * El código se crea utilizando el prefijo {@code PR-} seguido de un número
     * que aumenta cada vez que se crea una nueva proyección.
     */
    private void generarCodigo() {
        this.codigo = "PR-" + contadorProyecciones;
        contadorProyecciones++;
    }

    /**
     * Calcula la hora de fin de la proyección.
     *
     * La hora de fin se obtiene sumando la duración de la película a la hora de
     * inicio.
     */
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

    /**
     * Devuelve un resumen de la proyección en una sola línea.
     *
     * Este formato se usa cuando se quiere mostrar la proyección de forma más
     * compacta en listados o menús.
     *
     * @return texto resumido con el código, película y horario
     */
    public String toStringLinea() {
        DateTimeFormatter formatoHoras = DateTimeFormatter.ofPattern("HH:mm");

        return codigo + " | " + pelicula.getTitulo() + " | "
                + inicio.format(formatoHoras) + "-" + fin.format(formatoHoras);
    }

    // ========== MÉTODOS ========== //
    /**
     * Registra un cliente en la primera butaca libre que encuentre.
     *
     * Solo se registra si el cliente todavía no está dentro de la proyección.
     *
     * @param cliente cliente que se quiere registrar
     * @return true si el cliente se ha registrado correctamente, false si no se
     * ha podido registrar
     */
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

    /**
     * Registra un cliente en una butaca concreta.
     *
     * Antes de hacerlo se comprueba que el cliente no esté ya en la proyección,
     * que el aforo no esté completo y que la butaca esté libre.
     *
     * @param cliente cliente que se quiere registrar
     * @param butaca butaca en la que se quiere sentar al cliente
     * @return lista de booleanos con el resultado de la operación:
     *
     * [0] true si el registro se ha realizado correctamente 
     * [1] true si el cliente no estaba ya en la proyección 
     * [2] true si la butaca estaba libre
     * [3] true si el aforo no estaba completo
     */
    public ArrayList<Boolean> registrarAsistenteEnButaca(Cliente cliente, Butaca butaca) {

        ArrayList<Boolean> resultado = new ArrayList<>(Arrays.asList(false, false, false, false));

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

    /**
     * Comprueba si la proyección ya ha finalizado.
     *
     * Para ello se compara la hora actual con la hora de fin de la proyección.
     *
     * @return true si la proyección ya ha terminado
     */
    public boolean finalizada() {
        LocalDateTime ahora = LocalDateTime.now();
        boolean finalizada = false;
        if (getFin().isBefore(ahora)) {
            finalizada = true;
        }
        return finalizada;
    }

    /**
     * Cancela la asistencia de un cliente a la proyección.
     *
     * Si el cliente estaba ocupando una butaca, esa butaca se libera.
     *
     * @param cliente cliente cuya asistencia se quiere cancelar
     * @return true si la cancelación se ha realizado correctamente, false si el
     * cliente no estaba en la proyección
     */
    public boolean cancelarAsistente(Cliente cliente) {
        boolean cancelado = false;
        Butaca butacaCliente = buscarButacaCliente(cliente);
        if (butacaCliente != null) {
            butacaCliente.liberarButaca();
            cancelado = true;
        }
        return cancelado;
    }

    /**
     * Muestra el listado de asistentes de la proyección.
     *
     * @return texto con los asistentes registrados o un mensaje si no hay
     * ninguno
     */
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
                                + " (" + butaca.getCliente().getDNI() + ")"
                                + "\n";
                    }
                }
            }
        }
        return listaAsistentes;
    }

    /**
     * Comprueba si un cliente ya está registrado en la proyección.
     *
     * @param cliente cliente que se quiere comprobar
     * @return true si el cliente ya está en la proyección, false si no
     */
    public boolean clienteEnProyeccion(Cliente cliente) {
        boolean estaRegistrado = false;
        Cliente clienteComparado;
        if (cliente != null) {
            for (int i = 0; i < butacas.length && !estaRegistrado; i++) {
                for (int j = 0; j < butacas[i].length && !estaRegistrado; j++) {
                    clienteComparado = butacas[i][j].getCliente();
                    if (clienteComparado != null && clienteComparado.getDNI().equalsIgnoreCase(cliente.getDNI())) {
                        estaRegistrado = true;
                    }
                }
            }
        }
        return estaRegistrado;
    }

    /**
     * Busca la butaca en la que está sentado un cliente.
     *
     * @param cliente cliente que se quiere buscar
     * @return la butaca del cliente o null si no está en la proyección
     */
    public Butaca buscarButacaCliente(Cliente cliente) {
        Butaca butaca = null;
        if (clienteEnProyeccion(cliente)) {
            boolean butacaEncontrada = false;
            for (int i = 0; i < butacas.length && !butacaEncontrada; i++) {
                for (int j = 0; j < butacas[i].length && !butacaEncontrada; j++) {

                    if (butacas[i][j].getCliente() != null && butacas[i][j].getCliente().getDNI().equalsIgnoreCase(cliente.getDNI())) {
                        butacaEncontrada = true;
                        butaca = butacas[i][j];
                    }
                }
            }
        }
        return butaca;
    }

    /**
     * Comprueba si el aforo de la proyección está completo.
     *
     * @return true si no queda ninguna butaca libre, false si todavía hay
     * plazas disponibles
     */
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

    /**
     * Comprueba si la proyección no tiene ningún asistente registrado.
     *
     * @return true si todas las butacas están libres, false si hay alguna
     * ocupada
     */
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

    /**
     * Busca una butaca a partir de su código.
     *
     * @param codigo código de la butaca que se quiere buscar
     * @return la butaca encontrada o null si no existe
     */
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

    /**
     * Devuelve una representación visual de la distribución de butacas.
     *
     * Las butacas libres se muestran como {@code [O]} y las ocupadas como
     * {@code [X]}.
     *
     * @return texto con la matriz de butacas de la proyección
     */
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

    /**
     * Cuenta cuántos asistentes hay registrados en la proyección.
     *
     * @return número total de asistentes
     */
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
