
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;

public class Cine {

    private static int contadorCines = 1;

    // private final int MAXSALAS = 10;
    private String nombre;
    private String ciudad;
    private String pais;
    private String codigo;

    private ArrayList<Sala> salas = new ArrayList<>();
    private ArrayList<Pelicula> peliculas = new ArrayList<>();
    private ArrayList<Cliente> clientes = new ArrayList<>();

    public Cine(String nombre, String ciudad, String pais) {
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.pais = pais;
        generarCodigo();
    }

    /**
     * Constructor Cine con salas, peliculas y clientes iniciales
     *
     * @param nombre
     * @param ciudad
     * @param pais
     * @param salas
     * @param peliculas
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

    // ========== MÉTODOS ========== //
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

    public boolean registrarCliente(Cliente cliente) {
        boolean clienteAgregado = true;
        for (Cliente c : clientes) {
            if (c.getDni().equalsIgnoreCase(cliente.getDni())) {
                clienteAgregado = false;
            }
        }
        if (clienteAgregado) {
            clientes.add(cliente);
        }
        return clienteAgregado;
    }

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

    public Pelicula buscarPeliculaCodigo(String codigo) {
        Pelicula encontrada = null;
        for (Pelicula pelicula : peliculas) {
            if (pelicula.getCodigo().equalsIgnoreCase(codigo)) {
                encontrada = pelicula;
            }
        }
        return encontrada;
    }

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

    public Cliente buscarClienteDni(String dni) {
        Cliente encontrado = null;
        for (Cliente cliente : clientes) {
            if (cliente.getDni().equalsIgnoreCase(dni)) {
                encontrado = cliente;
            }
        }
        return encontrado;
    }

    public Proyeccion buscarProyeccion(String codigoProyeccion) {
        Proyeccion proyeccionEncontrada = null;

        for (Sala sala : salas) {
            if (sala.buscarProyeccionCodigo(codigoProyeccion) != null) {
                proyeccionEncontrada = sala.buscarProyeccionCodigo(codigoProyeccion);
            }
        }
        return proyeccionEncontrada;
    }

    /**
     * Metodo que permite crear una proyeccion a partir de una pelicula, una
     * hora de inicio y una sala; y añadirla a dicha sala del cine
     *
     * @param pelicula Pelicula a añadir en al proyeccion
     * @param inicio Hora inicio de la proyeccion
     * @param sala Sala donde se va a añadir al proyeccion
     * @return Array de booleanos para gestionar los errores
     *
     * Si no exite la sala ni la pelicula devuelvo la lista con dos posiciones (
     * [0] -> No existe la sala. [1] --> No exite la pelicula). Si exiten
     * devulevo el array de errores del metodo aniadirProyeccion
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
     * Método que permite cancelar una proyección en el cine a partir del código
     * de la proyeccion.
     *
     *
     * @param codigoProyeccion Código de la proyección a cancelar
     * @return ArrayList de booleanos para gestionar los resultados de la
     * cancelación.
     *
     */
    // Posicion [0] --> true si se ha cancelado la proyección con éxito.
    // Si no se puede cancelar:
    // Posicion [1] --> false si la proyeccion no está en ninguna sala.
    // Posicion [2] --> false si la proyeccion ya ha finalizado.
    // Posicion [3] --> false si la proyeccion no exite.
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

    public String mostrarDetalles() {
        int totalSalas;
        totalSalas = salas.size();
        return nombre.toUpperCase() + "\n"
                + "País: " + pais + " | Código: " + codigo + " | Nº Salas: " + totalSalas;
    }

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

    // Posicion [0] --> true si se ha cancelado la asistencia con éxito.
    // Si no se puede cancelar:
    // Posicion [1] --> false si el cliente no está en la proyección.
    // Posicion [2] --> false si la proyeccion ya ha finalizado.
    // Posicion [3] --> false si el cliente no exite.
    // Posicion [4] --> false si la proyeccion no existe.
    public ArrayList<Boolean> cancelarAsistencia(Cliente cliente, Proyeccion proyeccion) {
        ArrayList<Boolean> resultadosCancelacion = new ArrayList<>(Arrays.asList(false, true, true, true, true));

        if (cliente != null && proyeccion != null) {
            //Si la proyeccion tiene al cliente y no ha finalizado cancelo la asistencia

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

    public String listarClientes() {
        String resultado = "";

        for (Cliente cliente : clientes) {
            resultado += cliente.getNombre() + " " + cliente.getApellido()
                    + " | DNI: " + cliente.getDni() + "\n";
        }

        return resultado;
    }
}
