import java.util.ArrayList;
import java.util.List;

public class MinHeap {

    // Atributos
    // Arreglo que representa el montículo: la casilla 0 es la cima (el elemento con la clave más pequeña)
    private ArrayList<NodoHeap> monticulo;

    // Métodos
    // Constructor
    public MinHeap() {
        monticulo = new ArrayList<>();
    }

    // Indica si el montículo no tiene elementos
    public boolean estaVacio() {
        return monticulo.isEmpty();
    }

    // Cantidad de elementos del montículo
    public int getTamanio() {
        return monticulo.size();
    }

    // Fórmulas para ubicar a los parientes de un nodo dentro del arreglo
    private int padre(int indice) {
        return (indice - 1) / 2;
    }

    private int hijoIzquierdo(int indice) {
        return 2 * indice + 1;
    }

    private int hijoDerecho(int indice) {
        return 2 * indice + 2;
    }

    // Intercambia de posición los nodos de dos casillas del arreglo
    private void intercambiar(int i, int j) {
        NodoHeap temporal = monticulo.get(i);
        monticulo.set(i, monticulo.get(j));
        monticulo.set(j, temporal);
    }

    // Inserción de un nuevo nodo
    // El nodo se agrega al final del arreglo y luego se sube hasta su posición correcta
    public void insertar(int clave, String dato) {
        monticulo.add(new NodoHeap(clave, dato));
        upHeapify(monticulo.size() - 1);
    }

    // Sube un nodo de forma recursiva mientras su clave sea menor que la de su padre
    private void upHeapify(int indice) {
        // Caso base: la cima no tiene padre, por lo que el nodo ya no puede subir más
        if (indice == 0) {
            return;
        }

        int indicePadre = padre(indice);

        // Si el nodo es menor que su padre, se intercambian y se vuelve a evaluar desde la nueva posición
        if (monticulo.get(indice).getClave() < monticulo.get(indicePadre).getClave()) {
            intercambiar(indice, indicePadre);
            upHeapify(indicePadre);
        }
    }

    // Elimina y retorna la cima (el elemento con la clave más pequeña), o null si el montículo está vacío
    public NodoHeap eliminarMin() {
        if (estaVacio()) {
            return null;
        }

        // Se guarda la cima para retornarla al final
        NodoHeap cima = monticulo.getFirst();

        // Se retira el último elemento del arreglo
        NodoHeap ultimo = monticulo.removeLast();

        // Si aún quedan elementos, el último pasa a la cima y se baja hasta su posición correcta
        if (!estaVacio()) {
            monticulo.set(0, ultimo);
            downHeapify(0);
        }

        return cima;
    }

    // Baja un nodo de forma recursiva, intercambiándolo con su hijo más pequeño
    // mientras alguno de sus hijos tenga una clave menor que la suya
    private void downHeapify(int indice) {
        int izquierdo = hijoIzquierdo(indice);
        int derecho = hijoDerecho(indice);
        int menor = indice;

        // Se determina cuál es el menor entre el nodo y sus hijos (si los tiene)
        if (izquierdo < monticulo.size() && monticulo.get(izquierdo).getClave() < monticulo.get(menor).getClave()) {
            menor = izquierdo;
        }
        if (derecho < monticulo.size() && monticulo.get(derecho).getClave() < monticulo.get(menor).getClave()) {
            menor = derecho;
        }

        // Caso base: el nodo ya es menor o igual que sus hijos, por lo que está en su lugar correcto
        // Si no, se intercambia con su hijo más pequeño y se vuelve a evaluar desde la nueva posición
        if (menor != indice) {
            intercambiar(indice, menor);
            downHeapify(menor);
        }
    }

    // Retorna la cima sin eliminarla, o null si el montículo está vacío
    public NodoHeap peek() {
        if (estaVacio()) {
            return null;
        }
        return monticulo.getFirst();
    }

    // Convierte un arreglo potencialmente desordenado en un montículo válido y
    // reemplaza con él el contenido anterior del montículo
    public void heapify(List<NodoHeap> arreglo) {
        // Se copia el arreglo recibido para no modificar el original
        monticulo = new ArrayList<>(arreglo);

        // Se aplica downHeapify() a cada nodo que tiene hijos, empezando por el último de ellos
        // y avanzando hacia la cima (las hojas ya cumplen la propiedad por sí solas)
        for (int i = monticulo.size() / 2 - 1; i >= 0; i--) {
            downHeapify(i);
        }
    }

    // Muestra el montículo en forma de arreglo y en forma de árbol
    public void mostrar() {
        if (estaVacio()) {
            System.out.println("El monticulo esta vacio.");
            return;
        }

        // Representación como arreglo, indicando el índice de cada casilla
        System.out.println("Como arreglo:");
        for (int i = 0; i < monticulo.size(); i++) {
            System.out.println("   [" + i + "] " + monticulo.get(i));
        }

        // Representación como árbol, empezando por la cima
        System.out.println("\nComo arbol:");
        imprimirNodo(0, "", true);
    }

    // Impresión recursiva de un nodo y sus hijos con forma de árbol
    private void imprimirNodo(int indice, String indentacion, boolean esUltimo) {
        System.out.println(indentacion + "+- " + monticulo.get(indice));
        indentacion += esUltimo ? "   " : "|  ";

        int izquierdo = hijoIzquierdo(indice);
        int derecho = hijoDerecho(indice);

        // Se imprime el hijo izquierdo y luego el derecho, si existen
        if (izquierdo < monticulo.size()) {
            imprimirNodo(izquierdo, indentacion, derecho >= monticulo.size());
        }
        if (derecho < monticulo.size()) {
            imprimirNodo(derecho, indentacion, true);
        }
    }
}
