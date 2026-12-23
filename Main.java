
import java.time.LocalDateTime;
import java.time.format.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static ArrayList<Cine> cines = new ArrayList<>();

    /**
     * Lee un numero entero del usuario con control de errores
     *
     * @param mensaje Mensaje que se muestra al usuario
     * @param sc Scanner ya creado en el main
     * @return numero entero valido introducido por el usuario
     */
    public static int leerEntero(String mensaje, Scanner sc) {
        int numero = 0;
        boolean correcto = false;

        while (!correcto) {
            try {
                imprimirMensaje(mensaje);
                numero = Integer.parseInt(sc.nextLine().trim());
                correcto = true;
            } catch (NumberFormatException e) {
                imprimirMensaje("Error: introduce un número entero valido");
            }
        }
        return numero;
    }

    /**
     *
     * @param mensajeAMostrar
     */
    public static void imprimirMensaje(String mensajeAMostrar) {
        System.out.println(mensajeAMostrar);
    }

    /**
     * Lee una opcion valida de un menu
     *
     * @param mensaje Mensaje del menu a mostrar
     * @param min Valor minimo permitido
     * @param max Valor maximo permitido
     * @param sc Scanner ya creado en el main
     * @return opcion valida elegida por el usuario
     */
    public static int leerOpcionMenu(String mensaje, int min, int max, Scanner sc) {
        int opcion;
        boolean correcta = false;

        do {
            imprimirMensaje(mensaje);
            opcion = leerEntero("Elige una opcion:", sc);

            if (opcion >= min && opcion <= max) {
                correcta = true;
            } else {
                imprimirMensaje("Error: la opcion debe estar entre " + min + " y " + max);
            }
        } while (!correcta);
        return opcion;
    }

    public static Cine buscarCine(String nombre) {
        Cine cineBuscado = null;
        for (Cine cine : cines) {
            if (cine.getNombre().equalsIgnoreCase(nombre)) {
                cineBuscado = cine;
            }
        }
        return cineBuscado;
    }

    public static Cine pedirCine(String mensaje, Scanner sc) {
        imprimirMensaje(mensaje);
        String nombreCineBuscar = sc.nextLine();
        Cine cineBuscado = buscarCine(nombreCineBuscar);
        return cineBuscado;
    }

    public static Sala pedirSala(String mensaje, Cine cine, Scanner sc) {
        System.out.println(cine.listarSalas());
        imprimirMensaje(mensaje);
        String codigoSala = sc.nextLine();
        Sala salaBuscada = cine.buscarSalaCodigo(codigoSala);
        return salaBuscada;
    }

    public static Sala pedirSalaMenu(String mensaje, Cine cine, Scanner sc) {
        ArrayList<Sala> listadoSalas = cine.getSalas();
        Sala salaBuscada = null;
        String salasEnumeradas = "";
        int opcionMenuSala;
        for (int i = 0; i < listadoSalas.size(); i++) {
            salasEnumeradas += i + 1 + ".- " + listadoSalas.get(i).getCodigo() + "\n";
        }
        opcionMenuSala = leerOpcionMenu("Introduce la sala deseada\n" + salasEnumeradas, 1, listadoSalas.size(), sc);
        salaBuscada = listadoSalas.get(opcionMenuSala - 1);
        return salaBuscada;
    }

    public static Pelicula pedirPelicula(String mensaje, Cine cine, Scanner sc) {
        imprimirMensaje(cine.listarPeliculas());
        imprimirMensaje(mensaje);
        String codigoPelicula = sc.nextLine();
        Pelicula peliculaBuscada = cine.buscarPeliculaCodigo(codigoPelicula);
        return peliculaBuscada;
    }

    public static Proyeccion pedirProyeccion(String mensaje, Cine cine, Scanner sc) {
        imprimirMensaje(cine.listarProyecciones());
        imprimirMensaje(mensaje);
        String codigoProyeccion = sc.nextLine();
        Proyeccion proyeccionBuscada = cine.buscarProyeccion(codigoProyeccion);
        return proyeccionBuscada;
    }

    public static Proyeccion pedirProyeccionDeCliente(String mensaje, Cine cine, Scanner sc, Cliente cliente) {
        Proyeccion proyeccionBuscada = null;
        if (cliente != null) {
            imprimirMensaje(cine.listarProyeccionesCliente(cliente));
            imprimirMensaje(mensaje);
            String codigoProyeccion = sc.nextLine();
            proyeccionBuscada = cine.buscarProyeccion(codigoProyeccion);
        }
        return proyeccionBuscada;
    }

    private static Cliente pedirDniCliente(String mensaje, Cine cine, Scanner sc) {
        imprimirMensaje(cine.listarClientes());
        imprimirMensaje(mensaje);
        String dniCliente = sc.nextLine();
        Cliente clienteBuscado = cine.buscarClienteDni(dniCliente);
        return clienteBuscado;
    }

    private static Butaca pedirButaca(String mensaje, Proyeccion proyeccion, Scanner sc) {
        imprimirMensaje(proyeccion.visualizarButacas());
        imprimirMensaje(mensaje);
        String idButaca = sc.nextLine();
        Butaca butacaBuscada = proyeccion.buscarButacaCodigo(idButaca);
        return butacaBuscada;
    }

    private static Cliente crearNuevoCliente(Scanner sc) {

        imprimirMensaje("Introduce el nombre del nuevo cliente");
        String nombreNuevoCliente = sc.nextLine();

        imprimirMensaje("Introduce el apellido");
        String apellidoNuevoCliente = sc.nextLine();

        imprimirMensaje("Introduce el DNI");
        String dniNuevoCliente = sc.nextLine();

        imprimirMensaje("Introduce la edad");
        int edadNuevoCliente = sc.nextInt();
        sc.nextLine();

        imprimirMensaje("Introduce el tipo de entrada");
        String tipoEntradaNuevoCliente = sc.nextLine();

        Cliente nuevoCliente = new Cliente(nombreNuevoCliente, apellidoNuevoCliente, dniNuevoCliente, edadNuevoCliente, tipoEntradaNuevoCliente);
        return nuevoCliente;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // ======== Cine ========== //
        Cine cine1 = new Cine("Vergeles", "Granada", "España");
        Cine cine2 = new Cine("Kinepolis", "Madrid", "España");
        cines.add(cine1);
        cines.add(cine2);

        // ======== FAKER ========== //
        Faker.cargarDatos(cine1);

        // // ======== Peliculas ========== //
        // Pelicula peli1 = new Pelicula("Matrix", 136, 16, "Ciencia ficción");
        // Pelicula peli2 = new Pelicula("Inception", 148, 12, "Ciencia ficción");
        // Pelicula peli3 = new Pelicula("El Señor de los Anillos", 178, 12, "Fantasía");
        // Pelicula peli4 = new Pelicula("Origen", 150, 12, "Acción");
        // cine1.agregarPelicula(peli1);
        // cine1.agregarPelicula(peli2);
        // cine1.agregarPelicula(peli3);
        // cine1.agregarPelicula(peli4);
        // // ======== Salas ========== //
        // Sala sala1 = new Sala();
        // Sala sala2 = new Sala();
        // Sala sala3 = new Sala();
        // cine1.agregarSala(sala1);
        // cine1.agregarSala(sala2);
        // cine1.agregarSala(sala3);
        // // ======== Proyecciones ========== //
        // Proyeccion proyeccion1 = new Proyeccion(peli1, LocalDateTime.of(2026, 3, 8, 18, 0));
        // Proyeccion proyeccion2 = new Proyeccion(peli2, LocalDateTime.of(2026, 3, 8, 19, 0)); // se solapa con la 1
        // Proyeccion proyeccion3 = new Proyeccion(peli3, LocalDateTime.of(2026, 3, 8, 21, 0)); // no se solapa
        // Proyeccion proyeccion4 = new Proyeccion(peli1, LocalDateTime.of(2026, 3, 8, 17, 30));
        // Proyeccion proyeccion5 = new Proyeccion(peli2, LocalDateTime.of(2026, 3, 8, 20, 30));
        // Proyeccion proyeccion6 = new Proyeccion(peli3, LocalDateTime.now());
        // sala1.aniadirProyeccion(proyeccion1);
        // sala1.aniadirProyeccion(proyeccion2);
        // sala1.aniadirProyeccion(proyeccion3);
        // sala2.aniadirProyeccion(proyeccion4);
        // sala3.aniadirProyeccion(proyeccion6);
        // // ======== Clientes ========== //
        // Cliente cliente1 = new Cliente("Juan", "García", "12345678A", 25, "NORMAL");
        // Cliente cliente2 = new Cliente("Ana", "López", "23456789B", 32, "NORMAL");
        // Cliente cliente3 = new Cliente("Carlos", "Martínez", "34567890C", 14, "INFANTIL");
        // Cliente cliente4 = new Cliente("Lucía", "Fernández", "45678901D", 67, "SENIOR");
        // Cliente cliente5 = new Cliente("Pedro", "Sánchez", "56789012E", 40, "DISCAPACIDAD");
        // cine1.registrarCliente(cliente1);
        // cine1.registrarCliente(cliente2);
        // cine1.registrarCliente(cliente3);
        // cine1.registrarCliente(cliente4);
        // proyeccion6.registrarAsistente(cliente4);
        // System.out.println(proyeccion6.visualizarButacas());
        // ========  M E N U   O P C I O N E S  ========== //
        final int TODOSPUBLICOS = 0;
        final int MAYORES_7 = 7;
        final int MAYORES_12 = 12;
        final int MAYORES_16 = 16;
        final int MAYORES_18 = 18;

        String codigoBuscar;
        Pelicula peliculaEncontrada;
        Sala salaEncontrada;
        Cine cineEncontrado;
        Cliente clienteEncontrado;
        Cliente nuevoCliente;
        Proyeccion proyeccionEncontrada;
        Butaca butacaEncontrada;
        ArrayList<Boolean> resultados = new ArrayList<>();
        int opcionElegida;
        int opcionElegidaSubmenu;
        String menuPrincipal = """
                ===== MENÚ PRINCIPAL =====
                1. Gestionar Cines
                2. Gestionar Salas
                3. Gestionar Películas
                4. Gestionar Clientes
                5. Salir
                """;
        String menuGestionCines = """
                ===== GESTIÓN DE CINES =====
                1. Ver detalles de un cine
                2. Volver al menu principal
                """;
        String menuGestionSalas = """
                ===== GESTIÓN DE SALAS =====
                1. Listar salas de cine
                2. Consultar disponibilidad de una sala
                3. Programar pelicula en una sala
                4. Cancelar proyección
                5. Volver al menu principal
                """;
        String menuGestionPeliculas = """
                ===== GESTIÓN DE PELÍCULAS =====
                1. Listar peliculas
                2. Ver detalles de una película
                3. Ver proyecciones de una película
                4. Volver al menu principal
                """;
        String menuGestionClientes = """
                ===== GESTIÓN DE CLIENTES =====
                1. Registrar cliente en una proyección
                2. Cancelar asistencia
                3. Ver lista de clientes en una proyección
                4. Ver número total de asistentes
                5. Registrar un cliente nuevo
                6. Volver al menu principal
                """;
        do {
            opcionElegida = leerOpcionMenu(menuPrincipal, 1, 5, scanner);

            // ====================================================== GESTIONAR CINE ============================================= //
            if (opcionElegida == 1) {
                do {
                    opcionElegidaSubmenu = leerOpcionMenu(menuGestionCines, 1, 2, scanner);
                    // 1. Ver detalles de un cine
                    if (opcionElegidaSubmenu == 1) {
                        // cineEncontrado = pedirCine("Introduce el nombre del cine para mostrar sus detalles", scanner);

                        // if (cineEncontrado != null) {
                        //     System.out.println(cineEncontrado.mostrarDetalles());
                        // } else {
                        //     System.err.println(" Cine no encontrado");
                        // }
                        System.out.println(cine1.mostrarDetalles());
                    }
                } while (opcionElegidaSubmenu != 2);

                // ====================================================== GESTIONAR SALAS ====================================================== //
            } else if (opcionElegida == 2) {
                do {
                    opcionElegidaSubmenu = leerOpcionMenu(menuGestionSalas, 1, 5, scanner);

                    // 1. Listar salas de cine
                    if (opcionElegidaSubmenu == 1) {
                        cineEncontrado = pedirCine("Introduce el nombre del cine para mostrar sus salas", scanner);

                        if (cineEncontrado != null) {
                            System.out.println(cineEncontrado.listarSalas());
                        } else {
                            System.err.println(" Cine no encontrado");
                        }

                    } else if (opcionElegidaSubmenu == 2) {
                        // 2. Consultar disponibilidad de una sala

                        // cineEncontrado = pedirCine("Introduce el nombre del cine", scanner);
                        cineEncontrado = cine1;

                        //if (cineEncontrado != null) {
                        //salaEncontrada = pedirSala("Introduce el código de sala para ver su disponibilidad", cineEncontrado, scanner);
                        salaEncontrada = pedirSalaMenu("Introduce el código de sala para ver su disponibilidad", cineEncontrado, scanner
                        );

                        if (salaEncontrada != null) {
                            if (salaEncontrada.estaDisponible()) {
                                System.out.println("Sala disponible");
                            } else {
                                System.err.println("Sala ocupada");
                            }
                        } else {
                            System.err.println("Sala no encontrada");
                        }
                        // } else {
                        //     System.err.println(" Cine no encontrado");
                        // }
                    } else if (opcionElegidaSubmenu == 3) {
                        // 3. Programar pelicula en una sala

                        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
                        LocalDateTime fechaInicio = null;
                        boolean valido = false;

                        // cineEncontrado = pedirCine("Introduce el nombre del cine donde deseas Programar películas", scanner);
                        cineEncontrado = cine1;

                        //if (cineEncontrado != null) {
                        //Pido película y valido
                        peliculaEncontrada = pedirPelicula("Introduce el código de la pelicula a programar", cineEncontrado, scanner);

                        if (peliculaEncontrada != null) {
                            do {
                                System.out.println("Introduce fecha y hora (dd-MM-yyyy HH:mm): ");
                                String fechaHoraInicio = scanner.nextLine();
                                try {
                                    fechaInicio = LocalDateTime.parse(fechaHoraInicio, formato);
                                    valido = true;
                                } catch (DateTimeParseException e) {
                                    System.out.println("Formato incorrecto. Introdúcelo de nuevo");
                                }
                            } while (!valido);

                            //Pido la sala y valido
                            salaEncontrada = pedirSala("Introduce el código de la sala donde añadir la proyeccion", cineEncontrado, scanner);

                            if (salaEncontrada != null) {
                                resultados = cineEncontrado.programarPeliculaEnSala(peliculaEncontrada, fechaInicio, salaEncontrada);
                                if (resultados.get(0)) {
                                    System.out.println("Proyección añadida con éxito");
                                } else {
                                    if (!resultados.get(1)) {
                                        System.err.println("Error, la proyección se solapa con otras existentes");
                                    } else if (!resultados.get(2)) {
                                        System.err.println(" Error, la proyección ya está en la sala ");
                                    } else if (!resultados.get(3)) {
                                        System.err.println("Error, aforo de la sala superado");
                                    }
                                }
                            } else {
                                System.err.println("Sala no encontrada en Cine " + cineEncontrado.getNombre());
                            }
                        } else {
                            System.err.println("Película no encontrada en Cine " + cineEncontrado.getNombre());
                        }
                        // } else {
                        //     System.err.println(" Cine no encontrado");
                        // }

                    } else if (opcionElegidaSubmenu == 4) {
                        // 4. Cancelar proyección

                        // cineEncontrado = pedirCine("Introduce el nombre del cine donde deseas Programar películas", scanner);
                        cineEncontrado = cine1;
                        //if (cineEncontrado != null) {
                        proyeccionEncontrada = pedirProyeccion("Introduce el código de la proyección que deseas cancelar", cineEncontrado, scanner);

                        resultados = cine1.cancelarProyeccion(proyeccionEncontrada);

                        if (resultados.get(0)) {
                            System.out.println(" Proyección con código " + proyeccionEncontrada.getCodigo() + ": Cancelada");
                        } else {
                            System.err.println("Proyección no cancelada por el siguiente motivo:");

                            if (!resultados.get(3)) {
                                System.err.println("  - La proyección no exite en cine " + cineEncontrado.getNombre());
                            } else if (!resultados.get(1)) {
                                System.err.println("  - Proyección no disponible en cine " + cineEncontrado.getNombre());
                            } else if (!resultados.get(2)) {
                                System.err.println("  - Proyección ya finalizada");
                            }
                        }
                        // } else {
                        //     System.err.println("Cine no encontrado");
                        // }
                    }
                } while (opcionElegidaSubmenu != 5);

                // ====================================================== GESTIONAR PELÍCULAS ====================================================== //
            } else if (opcionElegida == 3) {
                do {
                    opcionElegidaSubmenu = leerOpcionMenu(menuGestionPeliculas, 1, 4, scanner);
                    // 1. Listar peliculas
                    if (opcionElegidaSubmenu == 1) {
                        System.out.println(cine1.listarPeliculas());
                        System.out.println(cine2.listarPeliculas());

                    } else if (opcionElegidaSubmenu == 2) {
                        // 2. Ver detalles de una película
                        peliculaEncontrada = pedirPelicula("Introduce el código de la película deseada", cine1, scanner);
                        if (peliculaEncontrada != null) {
                            System.out.println(peliculaEncontrada.detallePelicula());
                        } else {
                            System.err.println("Película no encontrada");
                        }

                        // 3. Ver proyecciones de una película
                    } else if (opcionElegidaSubmenu == 3) {
                        peliculaEncontrada = pedirPelicula("Introduce el código de la película deseada", cine1, scanner);
                        if (peliculaEncontrada != null) {
                            System.out.println(cine1.mostrarProyeccionesPelicula(peliculaEncontrada));
                        } else {
                            System.err.println("Película no encontrada");
                        }
                    } else if (opcionElegidaSubmenu == 4) {
                        // 4. Volver al menu principal
                    }
                } while (opcionElegidaSubmenu != 4);

                // ====================================================== GESTIONAR CLIENTES ======================================================//
            } else if (opcionElegida == 4) {
                do {
                    opcionElegidaSubmenu = leerOpcionMenu(menuGestionClientes, 1, 6, scanner);
                    // 1. Registrar cliente en una proyección

                    if (opcionElegidaSubmenu == 1) {
                        clienteEncontrado = pedirDniCliente("Introduce el DNI del cliente a registrar", cine1, scanner);
                        proyeccionEncontrada = pedirProyeccion("Introduce el código de la proyección deseada", cine1, scanner);

                        if (clienteEncontrado == null) {
                            System.err.println("Cliente no encontrado");
                        } else if (proyeccionEncontrada == null) {
                            System.err.println("Proyección no encontrada");
                        } else if (proyeccionEncontrada.finalizada()) {
                            System.err.println("La proyección ya ha finalizado");
                        } else if (proyeccionEncontrada.aforoCompleto()) {
                            System.err.println("Aforo completo, no hay butacas disponibles");
                        } else {
                            int opcionButaca;
                            boolean clienteRegistrado = false;

                            do {
                                opcionButaca = leerOpcionMenu("1. Elegir butaca\n2. Salir", 1, 2, scanner);

                                if (opcionButaca == 1) {
                                    butacaEncontrada = pedirButaca("Introduce el código de la butaca donde registrar al cliente", proyeccionEncontrada, scanner);

                                    if (butacaEncontrada != null) {
                                        resultados = proyeccionEncontrada.registrarAsistenteEnButaca(clienteEncontrado, butacaEncontrada);

                                        if (resultados.get(0)) {
                                            System.out.println("Cliente: " + clienteEncontrado.getNombre() + " "
                                                    + clienteEncontrado.getApellido() + " registrado con éxito");
                                            clienteRegistrado = true;
                                        } else if (!resultados.get(1)) {
                                            System.err.println("El cliente ya estaba registrado en la proyección");
                                        } else if (!resultados.get(3)) {
                                            System.err.println("Aforo completo");
                                        } else if (!resultados.get(2)) {
                                            System.err.println("La butaca está ocupada");
                                        }
                                    } else {
                                        System.err.println("Butaca no encontrada");
                                    }
                                }

                            } while (!clienteRegistrado && opcionButaca != 2);
                        }
                    } else if (opcionElegidaSubmenu == 2) {
                        // 2. Cancelar asistencia

                        clienteEncontrado = pedirDniCliente("Introduce el DNI del cliente", cine1, scanner);

                        if (clienteEncontrado == null) {
                            System.err.println("El cliente no existe");
                        } else {
                            proyeccionEncontrada = pedirProyeccionDeCliente(
                                    "Introduce el codigo de la proyección donde desea cancelar la asistencia", cine1, scanner, clienteEncontrado);

                            resultados = cine1.cancelarAsistencia(clienteEncontrado, proyeccionEncontrada);

                            if (resultados.get(0)) {
                                System.out.println("Asistencia cancelada para " + clienteEncontrado.getNombre() + " "
                                        + clienteEncontrado.getApellido() + " en la proyección " + proyeccionEncontrada.getCodigo());
                            } else {
                                if (!resultados.get(4)) {
                                    System.err.println("La proyección no existe");
                                } else if (!resultados.get(1)) {
                                    System.err.println("El cliente no está en la proyección");
                                } else if (!resultados.get(2)) {
                                    System.err.println("La proyección ha finalizado");
                                }
                            }
                        }
                    } else if (opcionElegidaSubmenu == 3) {
                        // 3. Ver lista de clientes en una proyección
                        proyeccionEncontrada = pedirProyeccion("Introduce la proyección donde deseas ver los asistentes", cine1, scanner);
                        if (proyeccionEncontrada != null) {
                            System.out.println(proyeccionEncontrada.visualizarButacas());
                            System.out.println(proyeccionEncontrada.mostrarAsistentes());
                        } else {
                            System.err.println("La proyección no existe");
                        }
                    } else if (opcionElegidaSubmenu == 4) {
                        // 4. Ver número total de asistentes
                        proyeccionEncontrada = pedirProyeccion("Introduce al proyección para mostrar el total de asistentes", cine1, scanner);
                        if (proyeccionEncontrada != null) {
                            System.out.println(proyeccionEncontrada.visualizarButacas());
                            System.out.println("Número total de asistentes: " + proyeccionEncontrada.contarAsistentes() + " personas");
                        } else {
                            System.err.println("La proyección no existe");
                        }
                    } else if (opcionElegidaSubmenu == 5) {
                        // 5. Registrar un cliente nuevo
                        nuevoCliente = crearNuevoCliente(scanner);
                        if (cine1.registrarCliente(nuevoCliente)) {
                            System.out.println("Cliente registrado");
                        } else {
                            System.err.println("REGISTRO CANCELADO: El DNI del cliente ya estaba registrado en el cine.");
                        }
                    }
                } while (opcionElegidaSubmenu != 6);
            }
        } while (opcionElegida != 5);
        System.out.println(
                "Has salido del programa");
    }
}
