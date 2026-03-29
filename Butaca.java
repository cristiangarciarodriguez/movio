
/**
 * Esta clase representa una butaca dentro de una sala.
 *
 * Cada butaca tiene un código que la identifica y puede estar libre
 * u ocupada. Cuando está ocupada, también guarda el {@link Cliente} al que
 * pertenece.
 *
 * @author Cristian
 * @since 1.0
 * @version 1.0
 * @see Cliente
 */
public class Butaca {

    private String codigo;
    private boolean libre;
    private Cliente cliente;

    /**
     * Crea una nueva butaca con el código indicado.
     *
     * Al crearse, la butaca queda libre por defecto.
     *
     * @param codigo código que identifica la butaca
     */
    public Butaca(String codigo) {
        this.codigo = codigo;
        this.libre = true;
    }

    public String getCodigo() {
        return codigo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    /**
     * Comprueba si la butaca está libre.
     *
     * @return true si la butaca está libre, false si está ocupada
     */
    public boolean estaLibre() {
        return libre;
    }

    /**
     * Ocupa la butaca con un cliente.
     *
     * Solo se puede ocupar si la butaca estaba libre.
     *
     * @param espectador cliente que va a ocupar la butaca
     * @return true si la butaca se ha ocupado correctamente, false si ya estaba
     * ocupada
     */
    public boolean ocuparButaca(Cliente espectador) {
        boolean espectadorRegistrado = false;
        if (espectador != null && libre) {
            this.cliente = espectador;
            libre = false;
            espectadorRegistrado = true;
        }
        return espectadorRegistrado;
    }

    /**
     * Libera la butaca y elimina el cliente asociado.
     *
     * @return true si la butaca se ha liberado correctamente, false si ya
     * estaba libre
     */
    public boolean liberarButaca() {
        boolean liberada = false;
        if (!libre) {
            this.libre = true;
            this.cliente = null;
            liberada = true;
        }
        return liberada;
    }
}
