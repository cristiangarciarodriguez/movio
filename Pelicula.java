
public class Pelicula {

    private static int contadorPeliculas = 1;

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

    private void generarCodigo() {
        this.codigo = "PL-" + contadorPeliculas;
        contadorPeliculas++;
    }

    @Override
    public String toString() {
        return "\n----- " + titulo.toUpperCase() + " -----\n"
                + "Código: " + codigo + "\n"
                + "Duración: " + duracion + " minutos\n"
                + "Clasificación edad: " + calificacionEdad + "\n"
                + "Género: " + genero + "\n"
                + "--------------------";
    }

    // ========== MÉTODOS ========== //
    public String detallePelicula() {
        return "Título: " + titulo + "\n"
                + "Duración: " + duracion + " minutos\n"
                + "Clasificación edad: " + calificacionEdad + "\n"
                + "Género: " + genero + "\n";
    }
}
