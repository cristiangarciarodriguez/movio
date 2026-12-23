
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;

/**
 * Esta clase representa una sala dentro de un cine.
 *
 * Cada sala tiene un código único y una lista de {@link Proyeccion}
 * programadas.
 *
 * La capacidad máxima de la sala no se guarda como atributo, sino que se
 * calcula automáticamente a partir del número de filas y columnas definidas en
 * {@link Proyeccion}.
 *
 * La sala se encarga de gestionar las proyecciones que se realizan en ella y de
 * comprobar si está libre o si hay alguna en curso.
 *
 * @author Cristian
 * @since 1.0
 * @version 1.0
 * @see Cine
 * @see Proyeccion
 */
public class Sala {

    /**
     * Contador utilizado para generar códigos únicos de sala.
     */
    private static int contadorSalas = 1;
    // private int filas;
    // private int columnas;
    private String codigo;
    private ArrayList<Proyeccion> proyecciones = new ArrayList<>();

    /**
     * Crea una nueva sala y genera automáticamente su código.
     */
    public Sala() {
        generarCodigo();
    }

    // public Sala(int filas, int columnas) {
    //     generarCodigo();
    //     this.filas = filas;
    //     this.columnas = columnas;
    // }

    public String getCodigo() {
        return codigo;
    }

    /**
     * Genera automáticamente el código de la sala.
     *
     * El código se crea con el prefijo {@code SL-} seguido de un número que
     * aumenta cada vez que se crea una nueva sala.
     */
    private void generarCodigo() {
        this.codigo = "SL-" + contadorSalas;
        contadorSalas++;
    }

    public ArrayList<Proyeccion> getProyecciones() {
        return proyecciones;
    }

    /**
     * Calcula la capacidad máxima de la sala.
     *
     * La capacidad se obtiene a partir del número de filas y columnas definidas
     * en {@link Proyeccion}.
     *
     * @return capacidad máxima de la sala
     */
    public int getCapacidadMaxima() {
        return Proyeccion.FILAS * Proyeccion.COLUMNAS;
    }

    public void setProyecciones(ArrayList<Proyeccion> proyecciones) {
        this.proyecciones = proyecciones;
    }

    @Override
    public String toString() {
        return "\n===== SALA " + codigo + " =====\n"
                + "Capacidad máxima: " + getCapacidadMaxima() + "\n"
                + "Proyecciones: " + proyecciones + "\n"
                + "================";
    }

    // ========== MÉTODOS ========== //
    /**
     * Busca una proyección dentro de la sala a partir de su código.
     *
     * @param codigo código de la proyección a buscar
     * @return la proyección encontrada o null si no existe
     */
    public Proyeccion buscarProyeccionCodigo(String codigo) {
        Proyeccion encontrada = null;
        for (Proyeccion proyeccion : proyecciones) {
            if (proyeccion.getCodigo().equalsIgnoreCase(codigo)) {
                encontrada = proyeccion;
            }
        }
        return encontrada;
    }

    /**
     * Comprueba si una proyección ya está incluida en la sala.
     *
     * @param proyeccionBuscada proyección que se quiere comprobar
     * @return true si la proyección ya está en la sala, false si no
     */
    public boolean contieneProyeccion(Proyeccion proyeccionBuscada) {
        boolean existe = false;
        if (proyeccionBuscada != null) {
            for (Proyeccion proyeccion : proyecciones) {
                if (proyeccionBuscada.getCodigo().equalsIgnoreCase(proyeccion.getCodigo())) {
                    existe = true;
                }
            }
        }
        return existe;
    }

    /**
     * Método que permite añadir una proyección a la sala.
     *
     * @param proyeccion proyección a añadir
     * @return lista de booleanos que indica el resultado de la operación: Para
     * cada posición del array: [0] true si la proyección se ha añadido
     * correctamente [1] true si no se solapan los horarios [2] true si la
     * proyección no estaba repetida [3] true si el aforo de la sala no se ha
     * superado
     */
    public ArrayList<Boolean> aniadirProyeccion(Proyeccion proyeccion) {
        ArrayList<Boolean> controlErrores = new ArrayList<>(Arrays.asList(false, false, false, false));
        boolean noSeSolapa = true;

        if (!proyeccion.aforoCompleto()) {
            controlErrores.set(3, true);

            if (!proyecciones.contains(proyeccion)) {
                controlErrores.set(2, true);

                for (Proyeccion proy : proyecciones) {
                    if (proyeccion.getInicio().isBefore(proy.getFin()) && proy.getInicio().isBefore(proyeccion.getFin())) {
                        noSeSolapa = false;
                    }
                }
                if (noSeSolapa) {
                    controlErrores.set(1, true);
                    proyecciones.add(proyeccion);
                    controlErrores.set(0, true);
                }
            }
        }
        return controlErrores;
    }

    /**
     * Elimina una proyección de la sala.
     *
     * @param proyeccion proyección que se quiere eliminar
     * @return true si se ha eliminado, false si no
     */
    public boolean eliminarProyeccion(Proyeccion proyeccion) {
        return proyecciones.remove(proyeccion);
    }

    /**
     * Busca si hay alguna proyección que esté en curso en este momento.
     *
     * @return la proyección que está en curso actualmente o {@code null} si no
     * hay ninguna
     */
    public Proyeccion buscarProyeccionEnCurso() {
        Proyeccion proyeccionEnCurso = null;
        LocalDateTime ahora = LocalDateTime.now();
        for (Proyeccion proyeccion : proyecciones) {
            if (ahora.isAfter(proyeccion.getInicio()) && ahora.isBefore(proyeccion.getFin())) {
                proyeccionEnCurso = proyeccion;
            }
        }
        return proyeccionEnCurso;
    }

    /**
     * Comprueba si la sala está libre en este momento.
     *
     * @return true si la sala está disponible o false si hay una proyección en
     * curso
     */
    public boolean estaDisponible() {
        LocalDateTime ahora = LocalDateTime.now();
        boolean disponible = true;

        if (!proyecciones.isEmpty()) {
            for (Proyeccion proyeccion : proyecciones) {
                if (ahora.isAfter(proyeccion.getInicio()) && ahora.isBefore(proyeccion.getFin())) {
                    disponible = false;
                }
            }
        }
        return disponible;
    }
}
