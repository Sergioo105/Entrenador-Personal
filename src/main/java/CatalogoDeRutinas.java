import java.io.IOException;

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
        if (rutinas == null) {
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
        int contador = 0;
        Rutina[] aux = new Rutina[numRutinas];
        for (int i = 0; i < numRutinas; i++) {
            if (texto.toLowerCase().equals(rutinas[i].getNombre().toLowerCase()) ||
                    texto.toUpperCase().equals(rutinas[i].getNombre().toUpperCase()) ||
                    texto.equals(rutinas[i].getNombre())) {
                aux[i] = rutinas[i];
                contador++;
            }
        }
        aux = new Rutina[contador];
        Rutina[] long0 = new Rutina[0];
        if(aux == null){
            return long0;
        }
        return aux;
    }

    public void guardarRutinasEnArchivo(String nombreArchivo) throws IOException {
        // Guarda las rutinas en un archivo de texto
    }

    public void cargarRutinasDeArchivo(String nombreArchivo, int maxEjercicios, int maxEstiramientos) throws IOException {
        // Carga las rutinas desde un archivo de texto y las añade al catálogo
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
        // Elimina una rutina del catálogo
    }
}
