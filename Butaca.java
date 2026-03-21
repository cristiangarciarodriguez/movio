
public class Butaca {

    String codigo;
    boolean libre;
    Cliente cliente;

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

    
}
