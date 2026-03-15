
public class Cliente {

    private static int contadorEntradas = 1;

    private String nombre;
    private String apellido;
    private String tipoEntrada;
    private String dni;
    private int numeroEntrada;
    private int edad;

    public Cliente(String nombre, String apellido, String dni, int edad, String tipoEntrada) {
        this.apellido = apellido;
        this.dni = dni;
        this.edad = edad;
        this.nombre = nombre;
        generarNumeroEntrada();
        this.tipoEntrada = tipoEntrada;
    }

    private void generarNumeroEntrada() {
        this.numeroEntrada = contadorEntradas;
        contadorEntradas++;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getDni() {
        return dni;
    }

    public String getTipoEntrada() {
        return tipoEntrada;
    }

    public void setTipoEntrada(String tipoEntrada) {
        this.tipoEntrada = tipoEntrada;
    }

    public int getNumeroEntrada() {
        return numeroEntrada;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    @Override
    public String toString() {
        return "Cliente: " + nombre + " " + apellido
                + " | DNI: " + dni
                + " | Edad: " + edad
                + " | Entrada nº: " + numeroEntrada
                + " | Tipo: " + tipoEntrada;
    }

}
