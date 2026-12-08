/*
Jimena González Páez bw0193
Sergio Manrique González bw0290
IWSIM 11
 */

public class Main {
    private static final String USO = "Uso: java Main <maxEjerciciosPorRutina> <maxEstiramientosPorRutina> "
            + "<maxRutinasEnCatalogo> [archivoRutinas]";
    private static final int ARGUMENTOS_MINIMOS = 3;
    private static final int ARGUMENTOS_MAXIMOS = 4;
    private static final int NUMERO_INVALIDO = -1;

    /**
     * Valida los argumentos y lanza la interfaz de usuario.
     *
     * @param args maxEjercicios, maxEstiramientos, maxRutinasEnCatalogo y, opcionalmente, archivo de rutinas
     */
    public static void main(String[] args) {
        try {
            if (args.length < ARGUMENTOS_MINIMOS || args.length > ARGUMENTOS_MAXIMOS) {
                System.out.println(USO);
            } else {
                lanzar(args);
            }
        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());
        }
    }

    private static void lanzar(String[] args) {
        int maxEjercicios = parsearNoNegativo(args[0]);
        int maxEstiramientos = parsearNoNegativo(args[1]);
        int maxRutinas = parsearNoNegativo(args[2]);

        if (maxEjercicios == NUMERO_INVALIDO || maxEstiramientos == NUMERO_INVALIDO || maxRutinas == NUMERO_INVALIDO) {
            System.out.println(USO);
        } else if (args.length == ARGUMENTOS_MAXIMOS) {
            new InterfazUsuario(maxEjercicios, maxEstiramientos, maxRutinas, args[3]).iniciar();
        } else {
            new InterfazUsuario(maxEjercicios, maxEstiramientos, maxRutinas).iniciar();
        }
    }

    private static int parsearNoNegativo(String texto) {
        int numero;
        try {
            numero = Integer.parseInt(texto);
        } catch (NumberFormatException e) {
            numero = NUMERO_INVALIDO;
        }
        if (numero < 0) {
            numero = NUMERO_INVALIDO;
        }
        return numero;
    }
}
