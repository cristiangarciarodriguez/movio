
import java.time.LocalDateTime;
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

    public Cine(String nombre, String ciudad, String pais) {
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.pais = pais;
        setCodigo();
    }

    /**
     * Constructor Cine con salas y peliculas ya agregadas
     *
     * @param nombre
     * @param ciudad
     * @param pais
     * @param salas
     * @param peliculas
     */
    public Cine(String nombre, String ciudad, String pais, ArrayList<Sala> salas, ArrayList<Pelicula> peliculas) {
        this(nombre, ciudad, pais);
        this.salas = salas;
        this.peliculas = peliculas;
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

    private void setCodigo() {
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

    @Override
    public String toString() {
        return nombre.toUpperCase() + "\nCiudad: " + ciudad + "ais=" + pais + ", codigo=" + codigo + ", salas="
                + salas + "]";
    }

    // Agregar sala
    public boolean agregarSala(Sala sala) {
        boolean salaAgregada = true;
        for (Sala s : salas) {
            if (s.getCodigo().equals(sala.getCodigo())) {
                salaAgregada = false;
            }
        }
        if (salaAgregada) {
            salas.add(sala);
        }
        return salaAgregada;
    }

    // Añadir pelicula al cine ()
    public boolean agregarPelicula(Pelicula pelicula) {
        boolean peliculaAgregada = true;
        for (Pelicula p : peliculas) {
            if (p.getCodigo().equals(pelicula.getCodigo())) {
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
            if (pelicula.getCodigo().equals(codigo)) {
                encontrada = pelicula;
            }
        }
        return encontrada;
    }

    public Sala buscarSalaCodigo(String codigo) {
        Sala encontrada = null;
        for (Sala sala : salas) {
            if (sala.getCodigo().equals(codigo)) {
                encontrada = sala;
            }
        }
        return encontrada;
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
     * [0] -> No existe la sala. [1] --> No exite la pelicila). Si exiten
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
            errores.add(false);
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

    // Cancelar proyeccion
    // Mostrar pelicula (codigo)
    // Buscar pelicula (codigo)
    // Mostrar sala (codigo)
    // Buscar sala (codigo)
    // Mostrar proyeccion (codigo)
    // Buscar proyeccion (codigo)
    // Mostrar salas del cine
    // Mostrar todas las proyecciones de una pelicula
    // Mostrar peliculas (todas las del cine)
    // Mostrar cartelera (proyecciones activas en sala)
    // Comprobar disponibilidad de una sala justo en este momento DATETIME.now()
    // Buscar sala por codigo de proyeccion (mostrar sala y proyeccion)
    // Buscar sala por codigo de proyeccion (mostrar sala y proyeccion)
}
