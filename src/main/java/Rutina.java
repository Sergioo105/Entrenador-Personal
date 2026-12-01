public class Rutina {

    private String nombre;
    private int maxEjercicios;
    private int maxEstiramientos;
    private String[] ejericios;
    private String[] estiramientos;
    private int numEjercicios;
    private int numEstiramientos;

    public Rutina(String nombre, int maxEjercicios, int maxEstiramientos) {
        this.nombre = nombre;
        this.maxEjercicios = maxEjercicios;
        this.maxEstiramientos = maxEstiramientos;
        this.ejericios = new String[maxEjercicios];
        this.estiramientos = new String[maxEstiramientos];
        this.numEjercicios = 0;
        this.numEstiramientos = 0;
    }

    public String getNombre() {
        return nombre;
    }

    public String[] getEjercicios() {
        String[] ejercicios = new String[numEjercicios()];
        return ejercicios;
    }

    public String[] getEstiramientos() {
        String[] estiramientos = new String[numEstiramientos()];
        return estiramientos;
    }

    public boolean agregarEjercicio(String ejercicio) {
        if (numEjercicios < maxEjercicios) {
            ejericios[numEjercicios] = ejercicio;
            numEjercicios++;
            return true;
        } else {
            System.out.println("Error");
            return false;
        }
    }

    public boolean agregarEstiramiento(String estiramiento) {
        if (numEstiramientos < maxEstiramientos) {
            estiramientos[numEjercicios] = estiramiento;
            numEstiramientos++;
            return true;
        } else {
            System.out.println("Error");
            return false;
        }
    }

    public boolean ejerciciosCompletos() {
        if (numEjercicios == maxEjercicios)
            return true;
        return false;
    }

    public boolean estiramientosCompletos() {
        if (numEstiramientos == maxEstiramientos)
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
        sb.append("Ejercicios: ").append(numEjercicios).append("/").append(maxEjercicios);
        for (int i = 0; i < maxEjercicios; i++)
            sb.append(ejericios[i]).append("\n");
        sb.append("Estiramientos: ").append(numEstiramientos).append("/").append(maxEstiramientos);
        for (int i = 0; i < maxEstiramientos; i++)
            sb.append(estiramientos[i]).append("\n");
        return sb.toString();
    }

    public String toRawString() {
        StringBuilder sb = new StringBuilder();
        sb.append(nombre).append(";");
        for (int i = 0; i < numEjercicios; i++) {
            if (i > 0) sb.append(",");
            sb.append(ejericios[i]);
        }
        sb.append(";");
        for (int i = 0; i < numEstiramientos; i++) {
            if (i > 0) sb.append(",");
            sb.append(estiramientos[i]);
        }
        return sb.toString();
    }

    public int getMaxEjercicios() {
        return maxEjercicios;
    }

    public int getMaxEstiramientos() {
        return maxEstiramientos;
    }
}
