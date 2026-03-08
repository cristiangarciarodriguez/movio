
public class Cine {

    private static int codigoCine = 1;

    public String nombre;
    public String ciudad;
    public String pais;
    private String codigo;

    public Cine(String nombre, String ciudad, String pais) {
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.pais = pais;
        this.codigo = codigo;
    }

    public void setCodigo() {
        this.codigo = "CN-" + codigoCine;
    }

}
