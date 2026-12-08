/*
Jimena González Páez bw0193
Sergio Manrique González bw0290
IWSIM 11
 */

import java.io.FileWriter;
import java.io.IOException;


/**
 * Planificador semanal: como máximo una rutina por día.
 * Las posiciones 0-6 representan de lunes a domingo; un día sin rutina es de descanso.
 */
public class PlanificadorSemanal {

    private  Rutina[] entrenamientos;
    private static final String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};

    public PlanificadorSemanal() {
        this.entrenamientos = new Rutina[7];
    }

    public void agregarEntrenamiento(int dia, Rutina rutina) {
        if (dia >= 0 && dia <= 6)
            entrenamientos[dia] = rutina;
    }

    /**
     * Devuelve el plan como tabla de una columna por día.
     * El ancho de columna es la longitud del texto más largo entre las cabeceras y los nombres de rutina, más 1.
     * La cadena termina en \n\n.
     *
     * @return tabla del plan semanal
     */
    @Override
    public String toString() {
        int maximo = 0;
        for (int i = 0; i < 7; i++) {
            if (dias[i].length() > maximo)
                maximo = dias[i].length();
            if (entrenamientos[i] != null && entrenamientos[i].getNombre().length() > maximo)
                maximo = entrenamientos[i].getNombre().length();
        }
        int ancho = maximo + 1;
        String separador = "";
        for (int i = 0; i < 7* (ancho + 1); i++)
            separador = separador + "-";

        String cabecera = "";
        for (int i = 0; i < 7; i++) {
            cabecera = cabecera + " " + dias[i];
            for (int j = dias[i].length(); j < ancho; j++)
                cabecera = cabecera + " ";
        }
        String fila = "";
        for (int i = 0; i < 7; i++) {
            String texto = "";
            if (entrenamientos[i] != null)
                texto = entrenamientos[i].getNombre();
            fila = fila + " " + texto;
            for (int j = texto.length(); j < ancho; j++)
                fila = fila + " ";
        }
        return separador + "\n" + cabecera + "\n" + separador + "\n" + fila + "\n" + separador + "\n\n";
    }

    /**
     * Guarda el plan con una línea por día. Día: nombre de la rutina o Día: Descanso.
     * Si el fichero existe, se sobreescribe.
     *
     * @param nombreArchivo ruta del fichero de destino
     * @throws IOException si no se puede escribir en el fichero
     */
    public void guardarPlanEnArchivo(String nombreArchivo) throws IOException {
        FileWriter fw = new FileWriter(nombreArchivo);
        try {
            for (int i = 0; i < 7; i++) {
                if (entrenamientos[i] != null) {
                    fw.write(dias[i] + ": " + entrenamientos[i].getNombre() + "\n");
                } else {
                    fw.write(dias[i] + ": Descanso\n");
                }
            }
        } finally {
            fw.close();
        }
    }
}
