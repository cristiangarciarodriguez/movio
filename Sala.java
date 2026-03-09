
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
            if (proyeccion.getCodigo().equals(codigo)) {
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
    //[0] --> Se puede añadir proyeccion. Si se añade true
    //[1] --> No se puede porque se solapan horas. Si no se solapa true
    //[2] --> No se puede porque la proyeccion ya está en la sala. Si no esta en la sala true
    public ArrayList<Boolean> aniadirProyeccion(Proyeccion proyeccion) {
        ArrayList<Boolean> controlErrores = new ArrayList<>(Arrays.asList(false, false, false));

        if (!proyecciones.contains(proyeccion)) {
            controlErrores.set(2, true);

            for (Proyeccion proy : proyecciones) {
                if (!proyeccion.getInicio().isBefore(proy.getFin())
                        || !proy.getInicio().isBefore(proyeccion.getFin())) { // no se solapan
                    controlErrores.set(1, true);
                }
            }
            if (controlErrores.get(1)) {
                proyecciones.add(proyeccion);
                controlErrores.set(0, true);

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
    public boolean cancelarProyeccion(Proyeccion proyeccion) {
        return proyecciones.remove(proyeccion);
    }

    /**
     * Metodo que comprueba si hay alguna proyeccion en curso en este mismo
     * momento
     *
     * @return Devuelve true si la sala esta libre o false si no hay una
     * proyeccion en curso
     */
    public boolean estaDisponible() {
        boolean disponible = false;
        LocalDateTime ahora = LocalDateTime.now();
        for (Proyeccion proyeccion : proyecciones) {
            if (ahora.isBefore(proyeccion.getInicio()) || ahora.isAfter(proyeccion.getFin())) {
                disponible = true;
            }
        }
        return disponible;
    }

}
