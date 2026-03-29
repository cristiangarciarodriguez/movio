

/**
 * Esta clase representa una película dentro del sistema del cine.
 *
 * Cada película tiene información básica como el título, la duración,
 * la clasificación por edad y el género.
 *
 * Las películas registradas en el sistema pueden utilizarse posteriormente
 * para crear {@link Proyeccion} en las distintas salas del cine.
 *
 * Cada película tiene un código único que se genera automáticamente
 * al crear el objeto.
 *
 * @author Cristian
 * @since 1.0
 * @version 1.0
 * @see Proyeccion
 */
public class Pelicula {

    /**
     * Contador que se utiliza para generar códigos únicos de película.
     */
    private static int contadorPeliculas = 1;

    /**
     * Constantes que representan las distintas clasificaciones por edad
     * que puede tener una película.
     */
    public static final int TODOSPUBLICOS = 0;
    public static final int MAYORES_7 = 7;
    public static final int MAYORES_12 = 12;
    public static final int MAYORES_16 = 16;
    public static final int MAYORES_18 = 18;

    private String titulo;
    private int duracion;
    private int calificacionEdad;
    private String genero;
    private String codigo;

    /**
     * Crea una nueva película con su información principal.
     *
     * Cuando se crea la película se hacen algunas comprobaciones. Por ejemplo,
     * se ajusta la duración si está fuera del rango permitido, se comprueba que
     * la clasificación de edad sea válida y se genera automáticamente un código
     * para identificar la película.
     *
     * @param titulo título de la película
     * @param duracion duración de la película en minutos
     * @param calificacionEdad clasificación de edad permitida
     * @param genero género de la película
     */
    public Pelicula(String titulo, int duracion, int calificacionEdad, String genero) {
        this.titulo = titulo;
        setDuracion(duracion);
        establecerCalificacionEdad(calificacionEdad);
        this.genero = genero;
        generarCodigo();
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getDuracion() {
        return duracion;
    }

    /**
     * Establece la duración de la película.
     *
     * Para evitar valores poco realistas, la duración se limita a un rango
     * entre 90 y 300 minutos.
     *
     * @param duracion duración que se quiere asignar a la película
     */
    public void setDuracion(int duracion) {
        if (duracion < 90) {
            this.duracion = 90;
        } else if (duracion > 300) {
            this.duracion = 300;
        } else {
            this.duracion = duracion;
        }
    }

    public int getCalificacionEdad() {
        return calificacionEdad;
    }

    /**
     * Establece la clasificación de edad de la película.
     *
     * Solo se aceptan las clasificaciones definidas en las constantes
     * de la clase.
     *
     * @param calificacionEdad edad mínima recomendada para ver la película
     * @return true si la clasificación se ha establecido correctamente,
     *         false si el valor no es válido
     */
    public boolean establecerCalificacionEdad(int calificacionEdad) {
        boolean establecida = false;

        if (calificacionEdad == TODOSPUBLICOS
                || calificacionEdad == MAYORES_7
                || calificacionEdad == MAYORES_12
                || calificacionEdad == MAYORES_16
                || calificacionEdad == MAYORES_18) {

            this.calificacionEdad = calificacionEdad;
            establecida = true;
        }

        return establecida;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getCodigo() {
        return codigo;
    }

    /**
     * Genera automáticamente el código de la película.
     *
     * El código se crea utilizando el prefijo {@code PL-} seguido de un número
     * que aumenta cada vez que se crea una nueva película.
     */
    private void generarCodigo() {
        this.codigo = "PL-" + contadorPeliculas;
        contadorPeliculas++;
    }

    /**
     * Devuelve la información de la película en formato de texto.
     *
     * @return texto con todos los datos de la película
     */
    @Override
    public String toString() {
        return "\n----- " + titulo.toUpperCase() + " -----\n"
                + "Código: " + codigo + "\n"
                + "Duración: " + duracion + " minutos\n"
                + "Clasificación edad: " + calificacionEdad + "\n"
                + "Género: " + genero + "\n"
                + "--------------------";
    }

    /**
     * Devuelve los datos principales de la película en formato de texto.
     */
    public String detallePelicula() {
        return "Título: " + titulo + "\n"
                + "Duración: " + duracion + " minutos\n"
                + "Clasificación edad: " + calificacionEdad + "\n"
                + "Género: " + genero + "\n";
    }
}