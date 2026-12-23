# Movio — Cinema Management

Proyecto de Programación de primer curso de Desarrollo de Aplicaciones Web (DAW). Es una aplicación de consola en Java para organizar la programación de un cine y gestionar la asistencia a sus sesiones.

[Demostración interactiva](https://movio.cristiangarciarodriguez.com) · [Portfolio de Cristian García Rodríguez](https://cristiangarciarodriguez.com)

La demo web adapta las clases del proyecto a una interfaz con un plano interactivo de butacas. Este repositorio contiene la versión académica que se ejecuta en la terminal.

## Qué permite hacer

- Consultar los datos del cine, listar sus salas y comprobar su disponibilidad.
- Explorar la cartelera, consultar la ficha de una película y ver sus proyecciones.
- Programar y cancelar proyecciones, con comprobación de solapamientos en la misma sala.
- Dar de alta clientes, asignarles una butaca y cancelar su asistencia.
- Consultar la lista de asistentes y el aforo de una proyección.

Cada proyección tiene su propio plano de butacas. Una misma butaca puede estar ocupada en una sesión y libre en la siguiente. Al registrar a un asistente, el programa comprueba si la sesión ha terminado, si queda aforo, si la butaca está libre y si el cliente ya estaba inscrito.

## Ejecución local

Necesitas un JDK con `javac` y `java` disponibles en la terminal. La aplicación se ha probado con **JDK 25** y utiliza únicamente la biblioteca estándar de Java.

Desde la carpeta que contiene `Main.java`, ejecuta estos comandos en macOS o Linux.

```sh
javac -encoding UTF-8 -d out *.java
java -cp out Main
```

Para una primera prueba, selecciona **2. Gestionar Salas**, luego **1. Listar salas de cine** y escribe `Vergeles`. Verás las salas con sus códigos, capacidad y estado. Pulsa `5` para volver al menú principal y `5` de nuevo para salir.

Al arrancar se generan datos de ejemplo para el cine Vergeles. La cartelera y la ocupación pueden variar entre ejecuciones. Los datos se mantienen en memoria y se pierden al cerrar el programa. Usa datos ficticios al registrar clientes.

## Estructura del proyecto

Los ocho archivos Java están en la raíz del repositorio.

| Archivo | Responsabilidad |
| --- | --- |
| `Main.java` | Menús de consola, lectura de opciones y coordinación de las operaciones. |
| `Cine.java` | Gestión de salas, películas, clientes y programación. |
| `Sala.java` | Capacidad y comprobación de horarios. |
| `Pelicula.java` | Ficha de la película, duración, género y edad recomendada. |
| `Proyeccion.java` | Sesión de una película, horario, asistentes y matriz de butacas. |
| `Butaca.java` | Identificación, ocupación y liberación de una plaza. |
| `Cliente.java` | Datos del cliente y tipo de entrada. |
| `Faker.java` | Generación de datos de ejemplo para probar el programa. |
