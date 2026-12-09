/*
Jimena González Páez bw0193
Sergio Manrique González bw0290
IWSIM 11
 */

public class Rutina {

    private String nombre;
    private int maxEjercicios;
    private int maxEstiramientos;
    private String[] ejercicios;
    private String[] estiramientos;
    private int numEjercicios;
    private int numEstiramientos;

    /**
     * Crea una rutina vacía con las capacidades indicadas.
     *
     * @param nombre           nombre de la rutina
     * @param maxEjercicios    número máximo de ejercicios
     * @param maxEstiramientos número máximo de estiramientos
     */
    public Rutina(String nombre, int maxEjercicios, int maxEstiramientos) {
        this.nombre = nombre;
        this.maxEjercicios = maxEjercicios;
        this.maxEstiramientos = maxEstiramientos;
        this.ejercicios = new String[maxEjercicios];
        this.estiramientos = new String[maxEstiramientos];
        this.numEjercicios = 0;
        this.numEstiramientos = 0;
    }

    public String getNombre() {
        return nombre;
    }

    public String[] getEjercicios() {
        String[] copia = new String[numEjercicios()];
        for (int i = 0; i < numEjercicios; i++)
            copia[i] = ejercicios[i];
        return copia;
    }

    public String[] getEstiramientos() {
        String[] copia = new String[numEstiramientos()];
        for (int i = 0; i < numEstiramientos; i++)
            copia[i] = estiramientos[i];
        return copia;
    }

    /**
     * Añade un ejercicio al final de la lista.
     * Si no queda capacidad, no lo añade y muestra "No se pueden añadir más ejercicios".
     *
     * @param ejercicio texto del ejercicio
     * @return true si se añadió o false si la lista estaba completa
     */
    public boolean agregarEjercicio(String ejercicio) {
        if (numEjercicios < maxEjercicios) {
            ejercicios[numEjercicios] = ejercicio;
            numEjercicios++;
            return true;
        } else {
            System.out.print("No se pueden añadir más ejercicios.\n");
            return false;
        }
    }

    /**
     * Añade un estiramiento al final de la lista.
     * Si no queda capacidad, no lo añade y muestra {@code No se pueden añadir más estiramientos.}.
     *
     * @param estiramiento texto del estiramiento
     * @return true si se añadió o false si la lista estaba completa
     */
    public boolean agregarEstiramiento(String estiramiento) {
        if (numEstiramientos < maxEstiramientos) {
            estiramientos[numEstiramientos] = estiramiento;
            numEstiramientos++;
            return true;
        } else {
            System.out.print("No se pueden añadir más estiramientos.\n");
            return false;
        }
    }

    public boolean ejerciciosCompletos() {
        if (numEjercicios >= maxEjercicios)
            return true;
        return false;
    }

    public boolean estiramientosCompletos() {
        if (numEstiramientos >= maxEstiramientos)
            return true;
        return false;
    }

    public int numEjercicios() {
        return numEjercicios;
    }

    public int numEstiramientos() {
        return numEstiramientos;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Rutina: ").append(nombre).append("\n");
        sb.append("Ejercicios:").append("\n");
        for (int i = 0; i < numEjercicios; i++)
            sb.append("- ").append(ejercicios[i]).append("\n");
        sb.append("Estiramientos:").append("\n");
        for (int i = 0; i < numEstiramientos; i++)
            sb.append(i+1 + ". ").append(estiramientos[i]).append("\n");
        return sb.toString();
    }

    public String toRawString() {
        StringBuilder sb = new StringBuilder();
        sb.append(nombre).append("\n");
        if (numEjercicios == 0 && numEstiramientos == 0){
            sb.append("ESTIRAMIENTOS").append("\n").append("=====").append("\n");
        } else {
            for (int i = 0; i < numEjercicios; i++) {
                if (i > 0) sb.append("\n");
                sb.append(ejercicios[i]);
            }

            sb.append("\nESTIRAMIENTOS\n");
            for (int i = 0; i < numEstiramientos; i++) {
                if (i > 0) sb.append("\n");
                sb.append(estiramientos[i]);
            }
            sb.append("\n=====\n");
        }
        return sb.toString();
    }

    public int getMaxEjercicios() {
        return maxEjercicios;
    }

    public int getMaxEstiramientos() {
        return maxEstiramientos;
    }

    public boolean eliminarEjercicio(int posicion){
        for (int i = 0; i < numEjercicios; i++) {
            if (i == posicion){
                for (int j = i; j < numEjercicios - 1; j++) {
                    ejercicios[j] = ejercicios[j+1];
                }
                ejercicios[numEjercicios - 1] = null;
                numEjercicios--;
                return true;
            }
        }
        return false;
    }

    public int buscarEjercicio(String texto){
        if (texto == null){
            return -1;
        }
        for (int i = 0; i < numEjercicios; i++) {
            if (ejercicios[i].toLowerCase().contains(texto.toLowerCase())){
                return i;
            }
        }
        return -1;
    }
}
