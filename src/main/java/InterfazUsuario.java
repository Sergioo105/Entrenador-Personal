/*
Jimena González Páez bw0193
Sergio Manrique González bw0290
IWSIM 11
 */

import java.io.IOException;
import java.util.Scanner;

public class InterfazUsuario {
    private static final int OPCION_SALIR = 7;
    private static final String TEXTO_FIN_LISTA = "fin";
    private static final String TEXTO_CANCELAR = "-FIN-";

    private static final int EDITAR_AGREGAR_EJERCICIO = 1;
    private static final int EDITAR_AGREGAR_ESTIRAMIENTO = 2;
    private static final int EDITAR_ELIMINAR = 3;
    private static final int EDITAR_VOLVER = 4;

    private CatalogoDeRutinas catalogo;
    private PlanificadorSemanal planificador;
    private int maxEjercicios;
    private int maxEstiramientos;


    /**
     * Crea la interfaz con un catálogo vacío y un planificador sin entrenamientos.
     *
     * @param maxEjercicios        máximo de ejercicios por rutina
     * @param maxEstiramientos     máximo de estiramientos por rutina
     * @param maxRutinasEnCatalogo capacidad del catálogo
     */
    public InterfazUsuario(int maxEjercicios, int maxEstiramientos, int maxRutinasEnCatalogo) {
        this.maxEjercicios = maxEjercicios;
        this.maxEstiramientos = maxEstiramientos;
        this.catalogo = new CatalogoDeRutinas(maxRutinasEnCatalogo);
        this.planificador = new PlanificadorSemanal();
    }

    /**
     * Crea la interfaz y carga las rutinas del fichero indicado, si la carga falla,
     * se muestra el error y la aplicación arranca con el catálogo vacío.
     *
     * @param maxEjercicios        máximo de ejercicios por rutina
     * @param maxEstiramientos     máximo de estiramientos por rutina
     * @param maxRutinasEnCatalogo capacidad del catálogo
     * @param archivoRutinas       fichero con las rutinas iniciales
     */
    public InterfazUsuario(int maxEjercicios, int maxEstiramientos, int maxRutinasEnCatalogo, String archivoRutinas) {
        this(maxEjercicios, maxEstiramientos, maxRutinasEnCatalogo);
        cargarRutinasDeArchivo(archivoRutinas);
    }

    public void iniciar() {
        Scanner scanner = new Scanner(System.in);
        menuPrincipal(scanner);
    }

    private void menuPrincipal(Scanner scanner) {
        int opcion;
        do {
            mostrarMenuPrincipal();
            opcion = Utilidades.leerNumero(scanner, "Elige una opción: ", 1, OPCION_SALIR);
            ejecutarOpcion(scanner, opcion);
        } while (opcion != OPCION_SALIR);
    }

    private void mostrarMenuPrincipal() {
        System.out.println("--- Menú Principal ---");
        System.out.println("1. Agregar Rutina");
        System.out.println("2. Consultar/Editar Rutina");
        System.out.println("3. Planificar Entrenamientos");
        System.out.println("4. Guardar Rutinas");
        System.out.println("5. Cargar Rutinas");
        System.out.println("6. Guardar Plan Semanal");
        System.out.println("7. Salir");
        System.out.println();
    }

    private void ejecutarOpcion(Scanner scanner, int opcion) {
        switch (opcion) {
            case 1:
                agregarRutina(scanner);
                break;
            case 2:
                consultarRutina(scanner);
                break;
            case 3:
                planificarEntrenamientos(scanner);
                break;
            case 4:
                guardarRutinas(scanner);
                break;
            case 5:
                cargarRutinas(scanner);
                break;
            case 6:
                guardarPlanSemanal(scanner);
                break;
            default:
                break;
        }
    }

    private void agregarRutina(Scanner scanner) {
        String nombre = Utilidades.leerCadena(scanner, "Nombre de la rutina: ");
        Rutina rutina = new Rutina(nombre, maxEjercicios, maxEstiramientos);

        System.out.println("Introduce los ejercicios (una línea por ejercicio, escribe 'fin' para terminar):");
        String linea = scanner.nextLine();
        while (!linea.equalsIgnoreCase(TEXTO_FIN_LISTA)) {
            rutina.agregarEjercicio(linea);
            linea = scanner.nextLine();
        }

        System.out.println("Introduce los estiramientos (una línea por estiramiento, escribe 'fin' para terminar):");
        linea = scanner.nextLine();
        while (!linea.equalsIgnoreCase(TEXTO_FIN_LISTA)) {
            rutina.agregarEstiramiento(linea);
            linea = scanner.nextLine();
        }

        if (catalogo.agregarRutina(rutina)) {
            System.out.println("¡Rutina agregada exitosamente!");
        } else {
            System.out.println("No se pudo añadir la rutina.");
        }
    }

    private void consultarRutina(Scanner scanner) {
        Rutina seleccionada = buscarRutinaPorNombre(scanner);
        if (seleccionada != null) {
            editarRutina(scanner, seleccionada);
        }
    }

    private Rutina buscarRutinaPorNombre(Scanner scanner) {
        Rutina seleccionada = null;
        boolean terminado = false;
        while (!terminado) {
            String texto = Utilidades.leerCadena(scanner,
                    "Introduce el texto de la rutina a buscar (" + TEXTO_CANCELAR + " para volver): ");
            if (texto.equalsIgnoreCase(TEXTO_CANCELAR)) {
                terminado = true;
            } else {
                Rutina[] encontradas = catalogo.buscarRutinaPorNombre(texto);
                if (encontradas.length == 0) {
                    System.out.println("No se encontraron rutinas.");
                } else {
                    seleccionada = seleccionarRutina(scanner, encontradas);
                    terminado = true;
                }
            }
        }
        return seleccionada;
    }

    private void editarRutina(Scanner scanner, Rutina seleccionada) {
        System.out.println(seleccionada);
        System.out.println("1. Añadir ejercicio");
        System.out.println("2. Añadir estiramiento");
        System.out.println("3. Eliminar rutina");
        System.out.println("4. Volver");
        int opcion = Utilidades.leerNumero(scanner, "Elige una opción: ", EDITAR_AGREGAR_EJERCICIO, EDITAR_VOLVER);

        if (opcion == EDITAR_AGREGAR_EJERCICIO) {
            seleccionada.agregarEjercicio(Utilidades.leerCadena(scanner, "Introduce el ejercicio a añadir: "));
        } else if (opcion == EDITAR_AGREGAR_ESTIRAMIENTO) {
            seleccionada.agregarEstiramiento(Utilidades.leerCadena(scanner, "Introduce el estiramiento a añadir: "));
        } else if (opcion == EDITAR_ELIMINAR) {
            catalogo.eliminarRutina(seleccionada);
            System.out.println("Rutina eliminada.");
        }
    }

    private Rutina seleccionarRutina(Scanner scanner, Rutina[] rutinas) {
        System.out.println("Rutinas encontradas:");
        for (int i = 0; i < rutinas.length; i++) {
            System.out.println((i + 1) + ". " + rutinas[i].getNombre());
        }
        int numero = Utilidades.leerNumero(scanner, "Elige una rutina: ", 1, rutinas.length);
        return rutinas[numero - 1];
    }

    private void planificarEntrenamientos(Scanner scanner) {
        System.out.println("Planificación de entrenamientos para la semana:");
        System.out.print(planificador);
        int dia = Utilidades.leerDiaDeLaSemana(scanner, "Introduce el día de la semana (L, M, X, J, V, S, D): ");

        Rutina seleccionada = buscarRutinaPorNombre(scanner);
        if (seleccionada != null) {
            planificador.agregarEntrenamiento(dia, seleccionada);
            System.out.println("Rutina planificada para " + Utilidades.posicionADiaSemana(dia));
        }
    }

    private void guardarRutinas(Scanner scanner) {
        String archivo = Utilidades.leerCadena(scanner, "Introduce el nombre del archivo donde guardar las rutinas: ");
        try {
            catalogo.guardarRutinasEnArchivo(archivo);
            System.out.println("Rutinas guardadas en " + archivo);
        } catch (IOException e) {
            System.out.println("Error al guardar el archivo.");
        }
    }

    private void cargarRutinas(Scanner scanner) {
        String archivo = Utilidades.leerCadena(scanner, "Introduce la ruta del archivo de donde cargar las rutinas: ");
        cargarRutinasDeArchivo(archivo);
    }

    private void cargarRutinasDeArchivo(String archivo) {
        try {
            catalogo.cargarRutinasDeArchivo(archivo, maxEjercicios, maxEstiramientos);
            System.out.println("Rutinas cargadas desde " + archivo);
        } catch (IOException e) {
            System.out.println("Error al cargar el archivo.");
        }
    }

    private void guardarPlanSemanal(Scanner scanner) {
        String archivo = Utilidades.leerCadena(scanner, "Introduce el nombre del archivo donde guardar el plan semanal: ");
        try {
            planificador.guardarPlanEnArchivo(archivo);
            System.out.println("Plan semanal guardado en " + archivo);
        } catch (IOException e) {
            System.out.println("Error al guardar el archivo.");
        }
    }
}