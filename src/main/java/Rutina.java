public class Rutina {

    private String nombre;
    private int maxEjercicios;
    private int maxEstiramientos;

    public Rutina(String nombre, int maxEjercicios, int maxEstiramientos) {
        this.nombre = nombre;
        this.maxEjercicios = maxEjercicios;
        this.maxEstiramientos = maxEstiramientos;
    }

    public String getNombre() {
        return nombre;
    }

    public String[] getEjercicios() {
        return null;
    }

    public String[] getEstiramientos() {
        return null;
    }

    public boolean agregarEjercicio(String ejercicio) {
        return false;
    }

    public boolean agregarEstiramiento(String estiramiento) {
        return false;
    }

    public boolean ejerciciosCompletos() {
        return false;
    }

    public boolean estiramientosCompletos() {
        // Comprueba si la rutina tiene el máximo de estiramientos
        return false;
    }

    public int numEjercicios() {
        // Devuelve el número de ejercicios de la rutina
        return 0;
    }

    public int numEstiramientos() {
        // Devuelve el número de estiramientos de la rutina
        return 0;
    }

    @Override
    public String toString() {
        // Devuelve una representación en forma de cadena de la rutina, para mostrar por pantalla
        return null;
    }

    public String toRawString() {
        // Devuelve una representación en forma de cadena de la rutina sin formato, para guardar en archivo
        return null;
    }

    public int getMaxEjercicios() {
        // Devuelve el máximo de ejercicios permitidos en la rutina
        return 0;
    }

    public int getMaxEstiramientos() {
        // Devuelve el máximo de estiramientos permitidos en la rutina
        return 0;
    }
}
