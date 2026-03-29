
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;

/**
 * Esta clase representa un cine dentro del sistema.
 *
 * En ella se guarda la información básica del cine, como su nombre, ciudad,
 * país y código.
 *
 * Además, el cine gestiona sus {@link Sala}, las {@link Pelicula} disponibles y
 * los {@link Cliente} registrados.
 *
 * Desde esta clase también se pueden realizar acciones como programar una
 * {@link Proyeccion}, cancelarla o consultar la información general del cine.
 *
 * @author Cristian
 * @since 1.0
 * @version 1.0
 * @see Sala
 * @see Pelicula
 * @see Cliente
 * @see Proyeccion
 */
public class Cine {

    /**
     * Contador que se utiliza para generar códigos únicos de cine.
     */
    private static int contadorCines = 1;

    private String nombre;
    private String ciudad;
    private String pais;
    private String codigo;

    private ArrayList<Sala> salas = new ArrayList<>();
    private ArrayList<Pelicula> peliculas = new ArrayList<>();
    private ArrayList<Cliente> clientes = new ArrayList<>();

    /**
     * Crea un nuevo cine con su nombre, ciudad y país.
     *
     * Además se genera automáticamente su código.
     *
     * @param nombre nombre del cine
     * @param ciudad ciudad donde se encuentra el cine
     * @param pais país donde se encuentra el cine
     */
    public Cine(String nombre, String ciudad, String pais) {
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.pais = pais;
        generarCodigo();
    }

    /**
     * Crea un nuevo cine con sus datos principales y con una lista de salas,
     * películas y clientes ya añadidos.
     *
     * @param nombre nombre del cine
     * @param ciudad ciudad donde se encuentra el cine
     * @param pais país donde se encuentra el cine
     * @param salas lista de salas del cine
     * @param peliculas lista de películas del cine
     * @param clientes lista de clientes registrados en el cine
     */
    public Cine(String nombre, String ciudad, String pais, ArrayList<Sala> salas, ArrayList<Pelicula> peliculas, ArrayList<Cliente> clientes) {
        this(nombre, ciudad, pais);
        this.salas = salas;
        this.peliculas = peliculas;
        this.clientes = clientes;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public String getCodigo() {
        return codigo;
    }

    /**
     * Genera automáticamente el código del cine.
     *
     * El código utiliza el prefijo {@code CN-} seguido de un número que aumenta
     * cada vez que se crea un nuevo cine.
     */
    private void generarCodigo() {
        this.codigo = "CN-" + contadorCines;
        contadorCines++;
    }

    public ArrayList<Sala> getSalas() {
        return salas;
    }

    public void setSalas(ArrayList<Sala> salas) {
        this.salas = salas;
    }

    public ArrayList<Pelicula> getPeliculas() {
        return peliculas;
    }

    public void setPeliculas(ArrayList<Pelicula> peliculas) {
        this.peliculas = peliculas;
    }

    public ArrayList<Cliente> getClientes() {
        return clientes;
    }

    @Override
    public String toString() {
        return nombre.toUpperCase() + "\nCiudad: " + ciudad + "Pais: " + pais + ", Codigo: " + codigo + ", Salas: "
                + salas;
    }

    /**
     * Muestra todas las proyecciones del cine agrupadas por sala.
     *
     * @return texto con las proyecciones de cada sala
     */
    public String listarProyecciones() {
        String resultado = "";

        for (Sala sala : salas) {
            resultado += "=== Sala " + sala.getCodigo() + " ===\n";

            for (Proyeccion proyeccion : sala.getProyecciones()) {
                resultado += "- " + proyeccion.toStringLinea() + "\n";
            }
            resultado += "\n";
        }
        return resultado;
    }

    /**
    * Muestra todas las proyecciones en las que un cliente está registrado.
    *
    * Recorre todas las salas del cine y sus proyecciones, comprobando en cuáles
    * aparece el cliente. Si el cliente está registrado en alguna proyección,
    * se muestran agrupadas por sala.
    *
    * @param cliente cliente del que se quieren consultar sus proyecciones
    * @return cadena de texto con las proyecciones en las que participa el cliente.
    *         Si el cliente no está en ninguna proyección, devuelve una cadena vacía.
    */
    public String listarProyeccionesCliente(Cliente cliente) {
        String resultado = "";
        String proyeccionesDeCliente;
        for (Sala sala : salas) {
            proyeccionesDeCliente = "";
            for (Proyeccion proyeccion : sala.getProyecciones()) {
                if (proyeccion.clienteEnProyeccion(cliente)) {
                    proyeccionesDeCliente += "- " + proyeccion.toStringLinea() + "\n";
                }
            }
            if (!proyeccionesDeCliente.equals("")) {
                resultado += "=== Sala " + sala.getCodigo() + " ===\n";
                resultado += proyeccionesDeCliente + "\n";
            }
        }
        return resultado;
    }

    // ========== MÉTODOS ========== //
    /**
     * Añade una sala al cine si no existe ya otra con el mismo código.
     *
     * @param sala sala que se quiere añadir
     * @return true si la sala se ha añadido correctamente, false si ya existía
     */
    public boolean agregarSala(Sala sala) {
        boolean salaAgregada = true;
        for (Sala s : salas) {
            if (s.getCodigo().equalsIgnoreCase(sala.getCodigo())) {
                salaAgregada = false;
            }
        }
        if (salaAgregada) {
            salas.add(sala);
        }
        return salaAgregada;
    }

    /**
     * Registra un cliente en el cine si no existe ya otro con el mismo DNI.
     *
     * @param cliente cliente que se quiere registrar
     * @return true si el cliente se ha registrado correctamente, false si ya
     * existía
     */
    public boolean registrarCliente(Cliente cliente) {
        boolean clienteAgregado = true;
        for (Cliente c : clientes) {
            if (c.getDNI().equalsIgnoreCase(cliente.getDNI())) {
                clienteAgregado = false;
            }
        }
        if (clienteAgregado) {
            clientes.add(cliente);
        }
        return clienteAgregado;
    }

    /**
     * Añade una película al cine si no existe ya otra con el mismo código.
     *
     * @param pelicula película que se quiere añadir
     * @return true si la película se ha añadido correctamente, false si ya
     * existía
     */
    public boolean agregarPelicula(Pelicula pelicula) {
        boolean peliculaAgregada = true;
        for (Pelicula p : peliculas) {
            if (p.getCodigo().equalsIgnoreCase(pelicula.getCodigo())) {
                peliculaAgregada = false;
            }
        }
        if (peliculaAgregada) {
            peliculas.add(pelicula);
        }
        return peliculaAgregada;
    }

    /**
     * Busca una película del cine a partir de su código.
     *
     * @param codigo código de la película que se quiere buscar
     * @return la película encontrada o {@code null} si no existe
     */
    public Pelicula buscarPeliculaCodigo(String codigo) {
        Pelicula encontrada = null;
        for (Pelicula pelicula : peliculas) {
            if (pelicula.getCodigo().equalsIgnoreCase(codigo)) {
                encontrada = pelicula;
            }
        }
        return encontrada;
    }

    /**
     * Busca una sala del cine a partir de su código.
     *
     * @param codigo código de la sala que se quiere buscar
     * @return la sala encontrada o {@code null} si no existe
     */
    public Sala buscarSalaCodigo(String codigo) {
        Sala encontrada = null;
        if (!salas.isEmpty()) {
            for (Sala sala : salas) {
                if (sala.getCodigo().equalsIgnoreCase(codigo)) {
                    encontrada = sala;
                }
            }
        }
        return encontrada;
    }

    /**
     * Busca un cliente registrado en el cine a partir de su DNI.
     *
     * @param dni DNI del cliente que se quiere buscar
     * @return el cliente encontrado o {@code null} si no existe
     */
    public Cliente buscarClienteDni(String dni) {
        Cliente encontrado = null;
        for (Cliente cliente : clientes) {
            if (cliente.getDNI().equalsIgnoreCase(dni)) {
                encontrado = cliente;
            }
        }
        return encontrado;
    }

    /**
     * Busca una proyección dentro de todas las salas del cine a partir de su
     * código.
     *
     * @param codigoProyeccion código de la proyección
     * @return la proyección encontrada o {@code null} si no existe
     */
    public Proyeccion buscarProyeccion(String codigoProyeccion) {
        Proyeccion proyeccionEncontrada = null;
        Proyeccion buscada;
        for (Sala sala : salas) {
            buscada = sala.buscarProyeccionCodigo(codigoProyeccion);
            if (buscada != null) {
                proyeccionEncontrada = buscada;
            }
        }
        return proyeccionEncontrada;
    }

    /**
     * Crea una proyección a partir de una película, una hora de inicio y una
     * sala, y la añade a esa sala del cine.
     *
     * @param pelicula película que se quiere proyectar
     * @param inicio fecha y hora de inicio de la proyección
     * @param sala sala donde se quiere añadir la proyección
     * @return lista de booleanos con el resultado de la operación [0] false si
     * la sala no existe [1] false si la película no existe
     */
    public ArrayList<Boolean> programarPeliculaEnSala(Pelicula pelicula, LocalDateTime inicio, Sala sala) {
        ArrayList<Boolean> errores = new ArrayList<>(Arrays.asList(true, true));

        if (salas.contains(sala) && peliculas.contains(pelicula)) {
            Proyeccion proyeccion = new Proyeccion(pelicula, inicio);
            errores = sala.aniadirProyeccion(proyeccion);
        } else {
            if (!salas.contains(sala)) {
                errores.set(0, false);
            } else if (!peliculas.contains(pelicula)) {
                errores.set(1, false);
            }
        }
        return errores;
    }

    /**
     * Comprueba si ya existe una película igual en el cine.
     *
     * Para considerarla igual se comparan el título, la duración, la
     * clasificación por edad y el género.
     *
     * @param pelicula película que se quiere comprobar
     * @return true si ya existe una película igual, false si no
     */
    public boolean existePeliculaIgual(Pelicula pelicula) {
        boolean existe = false;

        for (Pelicula p : peliculas) {
            if (p.getTitulo().equalsIgnoreCase(pelicula.getTitulo())
                    && p.getDuracion() == pelicula.getDuracion()
                    && p.getCalificacionEdad() == pelicula.getCalificacionEdad()
                    && p.getGenero().equalsIgnoreCase(pelicula.getGenero())) {
                existe = true;
            }
        }

        return existe;
    }

    /**
     * Cancela una proyección del cine.
     *
     * Solo se puede cancelar si la proyección existe, está en alguna sala del
     * cine y todavía no ha finalizado.
     *
     * @param proyeccionAEliminar proyección que se quiere cancelar
     * @return lista de booleanos con el resultado de la cancelación
     *
     * [0] true si se cancela correctamente [1] false si la proyección no está
     * en ninguna sala [2] false si la proyección ya ha finalizado [3] false si
     * la proyección no existe
     */
    public ArrayList<Boolean> cancelarProyeccion(Proyeccion proyeccionAEliminar) {
        ArrayList<Boolean> resultadosCancelacion = new ArrayList<>(Arrays.asList(false, false, false, false));
        Sala salaConProyeccion = null;

        if (proyeccionAEliminar != null) {
            resultadosCancelacion.set(3, true);

            for (Sala sala : salas) {
                if (sala.contieneProyeccion(proyeccionAEliminar)) {
                    salaConProyeccion = sala;
                    resultadosCancelacion.set(1, true);
                }
            }

            if (salaConProyeccion != null) {
                if (!proyeccionAEliminar.finalizada()) {
                    resultadosCancelacion.set(2, true);
                    salaConProyeccion.eliminarProyeccion(proyeccionAEliminar);
                    resultadosCancelacion.set(0, true);
                }
            }
        }

        return resultadosCancelacion;
    }

    /**
     * Devuelve un listado con todas las salas del cine y su estado actual.
     *
     * @return texto con la información de las salas
     */
    public String listarSalas() {
        String listadoSalas = "";
        String estadoSala;

        for (Sala sala : salas) {
            if (sala.estaDisponible()) {
                estadoSala = "Libre";
            } else {
                estadoSala = " Ocupada";
            }
            listadoSalas += "Código de sala: " + sala.getCodigo() + " | Capacidad máximas: " + sala.getCapacidadMaxima() + " Estado actual: " + estadoSala + "\n";
        }
        return listadoSalas;
    }

    /**
     * Devuelve un resumen con los datos principales del cine.
     *
     * @return texto con el nombre, país, código y número de salas
     */
    public String mostrarDetalles() {
        int totalSalas;
        totalSalas = salas.size();
        return nombre.toUpperCase() + "\n"
                + "País: " + pais + " | Código: " + codigo + " | Nº Salas: " + totalSalas;
    }

    /**
     * Devuelve un listado con todas las películas registradas en el cine.
     *
     * @return texto con las películas del cine o un mensaje si no hay ninguna
     */
    public String listarPeliculas() {
        String listadoPeliculas = "PELICULAS CINE " + nombre.toUpperCase() + "\n";
        if (!peliculas.isEmpty()) {
            for (Pelicula pelicula : peliculas) {
                listadoPeliculas += " - " + "(" + pelicula.getCodigo() + ") " + pelicula.getTitulo() + "\n";
            }
        } else {
            listadoPeliculas = " No hay peliculas registradas en cine " + nombre;
        }
        return listadoPeliculas;

    }

    /**
     * Muestra todas las proyecciones de una película concreta dentro del cine.
     *
     * En el resultado se indica el código de la proyección, la fecha, el
     * horario y la sala en la que se proyecta esa película.
     *
     * @param peliculaEncontrada película de la que se quieren ver sus
     * proyecciones
     * @return texto con las proyecciones encontradas o un mensaje si no hay
     * ninguna
     */
    public String mostrarProyeccionesPelicula(Pelicula peliculaEncontrada) {
        DateTimeFormatter formatoHora = DateTimeFormatter.ofPattern("HH:mm");
        DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd/MM");

        ArrayList<Proyeccion> proyeccionesSala;
        String listadoProyecciones = "";
        boolean sinProyecciones = true;
        for (Sala sala : salas) {
            proyeccionesSala = sala.getProyecciones();
            for (Proyeccion proyeccion : proyeccionesSala) {
                if (proyeccion.getPelicula() == peliculaEncontrada) {
                    sinProyecciones = false;
                    listadoProyecciones += proyeccion.getCodigo() + " | Sesión (" + proyeccion.getInicio().toLocalDate().format(formatoFecha)
                            + ") | Horario: " + proyeccion.getInicio().toLocalTime().format(formatoHora) + " - " + proyeccion.getFin().toLocalTime().format(formatoHora)
                            + " | Sala: " + sala.getCodigo() + "\n";
                }
            }
        }
        if (sinProyecciones) {
            listadoProyecciones = " No exiten proyeciones para la película " + peliculaEncontrada.getTitulo();
        }
        return listadoProyecciones;
    }

    /**
     * Cancela la asistencia de un cliente a una proyección.
     *
     * Solo se puede cancelar si el cliente y la proyección existen, el cliente
     * está registrado en esa proyección y la proyección todavía no ha
     * finalizado.
     *
     * @param cliente cliente cuya asistencia se quiere cancelar
     * @param proyeccion proyección de la que se quiere borrar al cliente
     * @return lista de booleanos con el resultado de la operación:
     *
     * [0] → true si la cancelación se ha realizado correctamente [1] → false si
     * el cliente no está registrado en la proyección [2] → false si la
     * proyección ya ha finalizado [3] → false si el cliente no existe (null)
     * [4] → false si la proyección no existe (null)
     */
    public ArrayList<Boolean> cancelarAsistencia(Cliente cliente, Proyeccion proyeccion) {
        ArrayList<Boolean> resultadosCancelacion = new ArrayList<>(Arrays.asList(false, true, true, true, true));

        if (cliente != null && proyeccion != null) {

            if (proyeccion.clienteEnProyeccion(cliente) && !proyeccion.finalizada()) {
                proyeccion.cancelarAsistente(cliente);
                resultadosCancelacion.set(0, true);
            } else {
                if (!proyeccion.clienteEnProyeccion(cliente)) {
                    resultadosCancelacion.set(1, false);
                }
                if (proyeccion.finalizada()) {
                    resultadosCancelacion.set(2, false);
                }
            }
        } else {
            if (cliente == null) {
                resultadosCancelacion.set(3, false);
            }
            if (proyeccion == null) {
                resultadosCancelacion.set(4, false);
            }
        }
        return resultadosCancelacion;
    }

    /**
     * Devuelve un listado con los clientes registrados en el cine.
     *
     * @return texto con el nombre, apellidos y DNI de cada cliente
     */
    public String listarClientes() {
        String resultado = "";

        for (Cliente cliente : clientes) {
            resultado += cliente.getNombre() + " " + cliente.getApellido()
                    + " | DNI: " + cliente.getDNI() + "\n";
        }

        return resultado;
    }
}
