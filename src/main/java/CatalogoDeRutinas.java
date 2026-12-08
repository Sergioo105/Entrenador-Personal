/*
Jimena González Páez bw0193
Sergio Manrique González bw0290
IWSIM 11
 */

import java.io.*;

public class CatalogoDeRutinas {

    private int maxRutinasEnCatalogo;
    private int numRutinas;
    private Rutina[] rutinas;

    /**
     * Crea un catálogo vacío.
     *
     * @param maxRutinasEnCatalogo número máximo de rutinas que puede almacenar
     */
    public CatalogoDeRutinas(int maxRutinasEnCatalogo) {
        this.maxRutinasEnCatalogo = maxRutinasEnCatalogo;
        this.numRutinas = 0;
        this.rutinas = new Rutina[this.maxRutinasEnCatalogo];
    }

    /**
     * Añade una rutina al final del catálogo.
     * Si está completo muestra "No se pueden añadir más rutinas"; si la rutina es nullno muestra nada.
     *
     * @param rutina rutina a añadir
     * @return true si se añadió o false si el catálogo está completo o la rutina es null
     */
    public boolean agregarRutina(Rutina rutina) {
        if (rutina == null) {
            return false;
        }
        if (numRutinas < maxRutinasEnCatalogo) {
            rutinas[numRutinas] = rutina;
            numRutinas++;
            return true;
        } else {
            System.out.print("No se pueden añadir más rutinas.\n");
            return false;
        }
    }

    /**
     * Busca las rutinas cuyo nombre contiene el texto, sin distinguir mayúsculas de minúsculas.
     * Un texto vacío devuelve todas las rutinas.
     *
     * @param texto texto a buscar en el nombre
     * @return array con las coincidencias en orden de inserción; longitud 0 si no hay ninguna, nunca null
     */
    public Rutina[] buscarRutinaPorNombre(String texto) {
        Rutina[] vacio = new Rutina[0];
        if (texto == null) {
            return vacio;
        }
        String buscado = texto.toLowerCase();
        int contador = 0;
        for (int i = 0; i < numRutinas; i++) {
            if (rutinas[i] !=null && rutinas[i].getNombre() != null &&
                rutinas[i].getNombre().toLowerCase().contains(buscado)) {
                contador++;
            }
        }
        Rutina[] resultado = new Rutina[contador];
        int pos = 0;
        for (int i = 0; i < numRutinas; i++) {
            if (rutinas[i] !=null && rutinas[i].getNombre() != null &&
                    rutinas[i].getNombre().toLowerCase().contains(buscado)) {
                resultado[pos] = rutinas[i];
                pos++;
            }
        }
        return resultado;
    }

    /**
     * Guarda todas las rutinas en un fichero usando toRawString().
     * Si el fichero existe, se sobreescribe.
     *
     * @param nombreArchivo ruta del fichero de destino
     * @throws IOException si no se puede escribir en el fichero
     */
    public void guardarRutinasEnArchivo(String nombreArchivo) throws IOException {
        FileWriter fw = new FileWriter(nombreArchivo);
        try {
            for (int i = 0; i < numRutinas; i++) {
                fw.write(rutinas[i].toRawString());
            }
        } finally {
            fw.close();
        }
    }

    /**
     * Lee rutinas de un fichero y las añade al catálogo existente, sin vaciarlo. Ignora las
     * líneas en blanco entre rutinas y deja de leer cuando el catálogo se llena.
     * Los ejercicios o estiramientos que no caben se descartan
     * mostrando los mensajes de exceso.
     *
     * @param nombreArchivo    ruta del fichero a leer
     * @param maxEjercicios    capacidad de ejercicios de cada rutina cargada
     * @param maxEstiramientos capacidad de estiramientos de cada rutina cargada
     * @throws IOException si el fichero no existe o no se puede leer
     */
    public void cargarRutinasDeArchivo(String nombreArchivo, int maxEjercicios, int maxEstiramientos) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(nombreArchivo));
        try {
            String linea = br.readLine();
            while (linea != null && !catalogoCompleto()) {
                if (!linea.trim().isEmpty()) {
                    Rutina rutina = new Rutina(linea.trim(), maxEjercicios, maxEstiramientos);
                    boolean enEstiramientos = false;
                    linea = br.readLine();
                    while (linea != null && !linea.trim().equals("=====")) {
                        String texto = linea.trim();
                        if (texto.equals("ESTIRAMIENTOS")) {
                            enEstiramientos = true;
                        } else if (!texto.isEmpty()) {
                            if (enEstiramientos) {
                                rutina.agregarEstiramiento(texto);
                            } else {
                                rutina.agregarEjercicio(texto);
                            }
                        }
                        linea = br.readLine();
                    }
                    agregarRutina(rutina);
                }
                linea = br.readLine();
            }
        } finally {
            br.close();
        }
    }

    public boolean catalogoCompleto() {
        if (numRutinas >= maxRutinasEnCatalogo) {
            return true;
        }
        return false;
    }

    public int numRutinas() {
        return numRutinas;
    }

    public void eliminarRutina(Rutina seleccionada) {
        for (int i = 0; i < numRutinas; i++) {
            if (rutinas[i] == seleccionada) {
                for (int j = i; j < numRutinas - 1; j++) {
                    rutinas[j] = rutinas[j + 1];
                }
                rutinas[numRutinas - 1] = null;
                numRutinas--;
                return;
            }
        }
    }
}
