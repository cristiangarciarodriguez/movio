
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;

public class Sala {

    private static int contadorSalas = 1;

    private String codigo;
    private int capacidadMaxima;
    private ArrayList<Proyeccion> proyecciones = new ArrayList<>();

    public Sala(int capacidadMaxima) {
        this.capacidadMaxima = capacidadMaxima;
        generarCodigo();
    }

    public String getCodigo() {
        return codigo;
    }

    private void generarCodigo() {
        this.codigo = "SL-" + contadorSalas;
        contadorSalas++;
    }

    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }

    public void setCapacidadMaxima(int capacidadMaxima) {
        this.capacidadMaxima = capacidadMaxima;
    }

    public ArrayList<Proyeccion> getProyecciones() {
        return proyecciones;
    }

    public void setProyecciones(ArrayList<Proyeccion> proyecciones) {
        this.proyecciones = proyecciones;
    }

    @Override
    public String toString() {

        return "\n===== SALA " + codigo + " =====\n"
                + "Capacidad máxima: " + capacidadMaxima + "\n"
                + "Proyecciones: " + proyecciones + "\n"
                + "================";
    }

    /**
     * Metodo que permite buscar una proyeccion por su codigo dentro de una sala
     *
     * @param codigo Codigo de la proyeccion a buscar
     * @return Devuelve la proyeccion encontrada o null si no se ha encontrado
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

    public Proyeccion buscarProyeccion(Proyeccion proyeccionBuscada) {
        Proyeccion encontrada = null;
        for (Proyeccion proyeccion : proyecciones) {
            if (proyeccionBuscada.getCodigo().equalsIgnoreCase(proyeccion.getCodigo())) {
                encontrada = proyeccion;
            }
        }
        return encontrada;
    }

    /**
     * Método que permite añadir una proyeccion a una sala
     *
     * @param proyeccion Proyeccion a añadir
     *
     * @return Devuelve un array de booleanos para saber si se ha añadido la
     * proyeccion a la sala o si por el contrario no se ha podido, indicar el
     * motivo. [0] --> Se puede añadir proyeccion. [1] --> No se puede porque se
     * solapan horas. [2] --> No se puede porque la proyeccion ya está en la
     * sala
     */
    // [0] --> True si la proyección se ha añadido correctamente
    // [1] --> True si no se solapan las horas
    // [2] --> True si la proyeccion no esta repetida
    // [3] --> True si el aforo de la sala no se ha superado.
    public ArrayList<Boolean> aniadirProyeccion(Proyeccion proyeccion) {
        ArrayList<Boolean> controlErrores = new ArrayList<>(Arrays.asList(false, false, false, false));
        boolean noSeSolapa = true;
        if (!aforoCompleto(proyeccion)) {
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
     * Método que permite buscar y cancelar una proyeccion
     *
     * @param codigo Codigo de la proyeccion que se desea cancelar
     * @return Devuelve true si se ha cancelado(eliminado) o false si no.
     */
    public boolean eliminarProyeccion(Proyeccion proyeccion) {
        return proyecciones.remove(proyeccion);
    }

    /**
     * Metodo que comprueba si hay alguna proyeccion en curso en este mismo
     * momento
     *
     * @return Devuleve la proyeccion que esta en curso actualmente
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
     * Metodo que comprueba si hay alguna proyeccion en curso en este mismo
     * momento
     *
     * @return Devuleve disponible = true si la sala esta libre a esa hora o
     * disponible = false si esta ocupada
     */
    public boolean estaDisponible() {
        LocalDateTime ahora = LocalDateTime.now();
        boolean disponible = true;

        for (Proyeccion proyeccion : proyecciones) {
            if (ahora.isAfter(proyeccion.getInicio()) && ahora.isBefore(proyeccion.getFin())) {
                disponible = false;
            }
        }
        return disponible;
    }

    /**
     * Comprueba si el aforo de la sala para una proyección determinada está
     * completo.
     *
     * El método compara el número de asistentes registrados en la proyección
     * con la capacidad máxima de la sala. Si el número de asistentes es mayor o
     * igual a la capacidad máxima, se considera que el aforo está completo.
     *
     * @param proyeccion Proyección cuya lista de asistentes se quiere
     * comprobar.
     * @return {@code true} si la sala ha alcanzado o superado su capacidad
     * máxima, {@code false} si aún quedan plazas disponibles.
     */
    public boolean aforoCompleto(Proyeccion proyeccion) {
        boolean salaCompleta = false;
        if (proyeccion.getAsistentes().size() >= capacidadMaxima) {
            salaCompleta = true;
        }
        return salaCompleta;
    }
}
