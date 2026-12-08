/*
Jimena González Páez bw0193
Sergio Manrique González bw0290
IWSIM 11
 */

import java.util.Scanner;

/**
 * Clase con métodos de utilidad para la entrada de datos por teclado y el manejo de días de la semana.
 */
public class Utilidades {
    public static String leerCadena(Scanner teclado, String s) {
        System.out.print(s);
        s = teclado.nextLine();
        return s;
    }

    public static int leerNumero(Scanner teclado, String mensaje, int minimo, int maximo) {
        int numero = 0;
        boolean valido = false;

        while (!valido) {
            System.out.print(mensaje);
            String entrada = teclado.nextLine().trim();
            try {
                numero = Integer.parseInt(entrada);
                if (numero >= minimo && numero <= maximo) {
                    valido = true;
                }
            } catch (NumberFormatException e) {
            }
        }

        return numero;
    }

    public static int leerDiaDeLaSemana(Scanner teclado, String mensaje) {
        int posicion = -1;

        while (posicion == -1) {
            System.out.print(mensaje);
            String entrada = teclado.nextLine().trim();
            posicion = diaSemanaAPosicion(entrada);
        }

        return posicion;
    }

    /**
     * Convierte la inicial de un día en su posición.
     * Acepta mayúsculas y minúsculas.
     *
     * @param dia inicial del día
     * @return posición 0-6, o -1 si es vacío, con más de un carácter o no válido
     */
    public static int diaSemanaAPosicion(String dia) {
        if(dia == null){
            return -1;
        }
        dia = dia.toUpperCase();
        switch (dia) {
            case "L":
                return 0;
            case "M":
                return 1;
            case "X":
                return 2;
            case "J":
                return 3;
            case "V":
                return 4;
            case "S":
                return 5;
            case "D":
                return 6;
            default:
                return -1;
        }
    }

    /**
     * Convierte una posición 0-6 en el nombre del día.
     *
     * @param pos posición del día
     * @return nombre del día, -1 si la posición no es válida
     */
    public static String posicionADiaSemana(int pos) {
        switch (pos){
            case 0:
                return "Lunes";
            case 1:
                return "Martes";
            case 2:
                return "Miércoles";
            case 3:
                return "Jueves";
            case 4:
                return "Viernes";
            case 5:
                return "Sábado";
            case 6:
                return "Domingo";
            default:
                return "Desconocido";
        }
    }
}