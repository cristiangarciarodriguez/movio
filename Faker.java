import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Random;

public class Faker {

    private static final Random random = new Random();

    private static final String[] NOMBRES = {
        "Lucía", "Carlos", "Ana", "Pedro", "María", "Javier", "Laura", "Sergio",
        "Marta", "Pablo", "Elena", "David", "Carmen", "Raúl", "Paula", "Adrián"
    };

    private static final String[] APELLIDOS = {
        "García", "López", "Fernández", "Martínez", "Sánchez", "Pérez",
        "Gómez", "Ruiz", "Díaz", "Moreno"
    };

    private static final String[] GENEROS = {
        "Acción", "Comedia", "Drama", "Ciencia ficción", "Terror"
    };

    private static final String[] TITULOS = {
        "Horizonte Final", "Código Rojo", "Mundo Perdido",
        "Sombras del Tiempo", "Destino Incierto", "Ciudad de Cristal"
    };

    private static final String[] TIPOS = {
        "NORMAL", "INFANTIL", "SENIOR", "VIP"
    };

    private static final int[] EDADES = {0, 7, 12, 16, 18};

    // ===== MÉTODO PRINCIPAL =====
    public static void cargarDatos(Cine cine) {
        generarSalas(cine);
        generarPeliculas(cine);
        generarClientes(cine);
        generarProyecciones(cine);
        ocuparButacas(cine);
    }

    // ===== SALAS =====
    private static void generarSalas(Cine cine) {
        for (int i = 0; i < 3; i++) {
            cine.agregarSala(new Sala());
        }
    }

    // ===== PELÍCULAS =====
    private static void generarPeliculas(Cine cine) {
        for (int i = 0; i < 6; i++) {
            String titulo = TITULOS[random.nextInt(TITULOS.length)] + " " + (i + 1);
            int duracion = 90 + random.nextInt(60);
            int edad = EDADES[random.nextInt(EDADES.length)];
            String genero = GENEROS[random.nextInt(GENEROS.length)];

            cine.agregarPelicula(new Pelicula(titulo, duracion, edad, genero));
        }
    }

    // ===== CLIENTES =====
    private static void generarClientes(Cine cine) {
        for (int i = 0; i < 30; i++) {
            String nombre = NOMBRES[random.nextInt(NOMBRES.length)];
            String apellido = APELLIDOS[random.nextInt(APELLIDOS.length)];
            String dni = generarDni(i);
            int edad = 10 + random.nextInt(60);
            String tipo = TIPOS[random.nextInt(TIPOS.length)];

            Cliente cliente = new Cliente(nombre, apellido, dni, edad, tipo);
            cine.registrarCliente(cliente);
        }
    }

    // ===== PROYECCIONES =====
    private static void generarProyecciones(Cine cine) {
        for (Sala sala : cine.getSalas()) {

            for (int i = 0; i < 3; i++) {

                Pelicula peli = cine.getPeliculas()
                        .get(random.nextInt(cine.getPeliculas().size()));

                LocalDateTime inicio = LocalDateTime.now()
                        .plusDays(random.nextInt(3))
                        .withHour(16 + i * 3)
                        .withMinute(0)
                        .withSecond(0)
                        .withNano(0);

                Proyeccion p = new Proyeccion(peli, inicio);
                sala.aniadirProyeccion(p);
            }
        }
    }

    // ===== OCUPAR BUTACAS =====
    private static void ocuparButacas(Cine cine) {

        ArrayList<Cliente> clientes = cine.getClientes();

        for (Sala sala : cine.getSalas()) {
            for (Proyeccion p : sala.getProyecciones()) {

                int ocupaciones = 15 + random.nextInt(20);
                int metidos = 0;
                int intentos = 0;

                while (metidos < ocupaciones && intentos < 500) {

                    Cliente c = clientes.get(random.nextInt(clientes.size()));
                    String codigo = generarButaca();

                    Butaca b = p.buscarButacaCodigo(codigo);

                    if (b != null) {
                        ArrayList<Boolean> res = p.registrarAsistenteEnButaca(c, b);

                        if (res.get(0)) {
                            metidos++;
                        }
                    }

                    intentos++;
                }
            }
        }
    }

    // ===== DNI PREDECIBLE =====
    private static String generarDni(int i) {
        int numero = 10000000 + i;
        char letra = (char) ('A' + (i % 26));
        return numero + "" + letra;
    }

    // ===== BUTACA ALEATORIA =====
    private static String generarButaca() {
        int fila = 1 + random.nextInt(Proyeccion.FILAS);
        char col = (char) ('A' + random.nextInt(Proyeccion.COLUMNAS));
        return fila + "" + col;
    }
}