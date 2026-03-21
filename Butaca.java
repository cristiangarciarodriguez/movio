
public class Butaca {

    private String codigo;
    private boolean libre;
    private Cliente cliente;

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

    public boolean estaLibre() {
        return libre;
    }

    public boolean ocuparButaca(Cliente espectador) {
        boolean espectadorRegistrado = false;
        if (libre) {
            this.cliente = espectador;
            libre = false;
            espectadorRegistrado = true;
        }
        return espectadorRegistrado;
    }

    public boolean liberarButaca() {
        boolean liberada = false;
        if (!libre) {
            this.libre = true;
            this.cliente = null;
            liberada = true;
        }
        return liberada;
    }

    // public boolean estaLibre() {
    //     boolean disponible = false;
    //     if (this.libre && this.cliente == null) {
    //         disponible = true;
    //     }
    //     return disponible;
    // }
}
