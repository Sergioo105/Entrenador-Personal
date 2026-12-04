import java.io.*;

public class CatalogoDeRutinas {

    private int maxRutinasEnCatalogo;
    private int numRutinas;
    private Rutina[] rutinas;

    public CatalogoDeRutinas(int maxRutinasEnCatalogo) {
        this.maxRutinasEnCatalogo = maxRutinasEnCatalogo;
        this.numRutinas = 0;
        this.rutinas = new Rutina[this.maxRutinasEnCatalogo];
    }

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
