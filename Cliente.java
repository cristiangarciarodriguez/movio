

/**
 * Esta clase representa a un cliente del cine.
 *
 * Un cliente es una persona que puede asistir a una {@link Proyeccion} y ocupar
 * una {@link butaca} dentro de una sala.
 *
 * De cada cliente se guarda información básica como su nombre, apellido, DNI,
 * edad y el tipo de entrada.
 *
 * Además, cada cliente tiene un número de entrada único que se genera
 * automáticamente al crear el objeto.
 *
 * @author Cristian
 * @since 1.0
 * @version 1.0
 * @see Proyeccion
 */
public class Cliente {

    /**
     * Contador que se utiliza para generar números de entrada únicos.
     */
    private static int contadorEntradas = 1;

    private String nombre;
    private String apellido;
    private String tipoEntrada;
    private final String DNI;
    private int numeroEntrada;
    private int edad;

    /**
     * Crea un nuevo cliente con sus datos principales.
     *
     * Cuando se crea el cliente se genera automáticamente un número de entrada
     * único.
     *
     * @param nombre nombre del cliente
     * @param apellido apellido del cliente
     * @param dni documento de identidad del cliente
     * @param edad edad del cliente
     * @param tipoEntrada tipo de entrada que ha comprado
     */
    public Cliente(String nombre, String apellido, String dni, int edad, String tipoEntrada) {
        this.apellido = apellido;
        this.DNI = dni;
        this.edad = edad;
        this.nombre = nombre;
        generarNumeroEntrada();
        this.tipoEntrada = tipoEntrada;
    }

    /**
     * Genera automáticamente el número de entrada del cliente.
     *
     * Cada cliente recibe un número de entrada distinto.
     */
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

    public String getDNI() {
        return DNI;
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

    /**
     * Devuelve la información del cliente en formato de texto.
     *
     * @return texto con los datos principales del cliente
     */
    @Override
    public String toString() {
        return "Cliente: " + nombre + " " + apellido
                + " | DNI: " + DNI
                + " | Edad: " + edad
                + " | Entrada nº: " + numeroEntrada
                + " | Tipo: " + tipoEntrada;
    }
}
