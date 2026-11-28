public class NodoHeap {

    // Atributos
    private final int clave; // Valor que determina el orden dentro del montículo (la prioridad)
    private final String dato; // Información asociada a la clave

    // Métodos
    // Constructor
    public NodoHeap(int clave, String dato) {
        this.clave = clave;
        this.dato = dato;
    }

    // Getters
    public int getClave() {
        return clave;
    }

    public String getDato() {
        return dato;
    }

    // toString()
    @Override
    public String toString() {
        return clave + " (" + dato + ")";
    }
}
