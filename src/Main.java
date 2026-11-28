import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    // Lector de consola compartido por todo el programa
    private static final Scanner scanner = new Scanner(System.in);

    // Montículo mínimo con el que interactúa el usuario
    private static final MinHeap heap = new MinHeap();

    public static void main(String[] args) {
        // Mensaje de bienvenida
        System.out.println("==================================================");
        System.out.println("           MONTICULO MINIMO (MIN-HEAP)");
        System.out.println("==================================================");
        System.out.println("Cada elemento tiene una clave numerica (su prioridad) y un dato de texto.");
        System.out.println("La cima del monticulo siempre es el elemento con la clave mas pequena.");

        // Se muestra el menú hasta que el usuario decida salir
        menu();

        // Se cierra el lector de consola antes de terminar el programa
        scanner.close();
    }

    // Menú principal del programa
    public static void menu() {
        int opcion;

        do {
            System.out.println("\n==================================================");
            System.out.println("  MENU PRINCIPAL - Elementos en el monticulo: " + heap.getTamanio());
            System.out.println("==================================================");
            System.out.println("1. Insertar un elemento");
            System.out.println("2. Eliminar el minimo (extraer la cima)");
            System.out.println("3. Ver la cima (peek)");
            System.out.println("4. Convertir un arreglo desordenado en monticulo (heapify)");
            System.out.println("5. Mostrar el monticulo");
            System.out.println("6. Cargar datos de ejemplo");
            System.out.println("7. Extraer todos los elementos en orden");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = leerEntero();
            System.out.println();

            switch (opcion) {
                case 1 -> insertarElemento();
                case 2 -> eliminarMinimo();
                case 3 -> verCima();
                case 4 -> aplicarHeapify();
                case 5 -> heap.mostrar();
                case 6 -> cargarDatosEjemplo();
                case 7 -> extraerTodos();
                case 0 -> System.out.println("Gracias por usar el programa. Hasta luego.");
                default -> System.out.println("Opcion no valida. Elija un numero del 0 al 7.");
            }
        } while (opcion != 0);
    }

    // Opción 1: pide una clave y un dato y los inserta en el montículo
    private static void insertarElemento() {
        System.out.print("Ingrese la clave (numero entero): ");
        int clave = leerEntero();
        System.out.print("Ingrese el dato asociado: ");
        String dato = leerTexto();

        heap.insertar(clave, dato);
        System.out.println("Elemento insertado: " + clave + " (" + dato + ")");
        System.out.println("Cima actual: " + heap.peek());
    }

    // Opción 2: extrae la cima y muestra cuál es la nueva
    private static void eliminarMinimo() {
        NodoHeap eliminado = heap.eliminarMin();

        if (eliminado == null) {
            System.out.println("El monticulo esta vacio: no hay nada que eliminar.");
            return;
        }

        System.out.println("Se elimino el minimo: " + eliminado);
        if (heap.estaVacio()) {
            System.out.println("El monticulo quedo vacio.");
        } else {
            System.out.println("Nueva cima: " + heap.peek());
        }
    }

    // Opción 3: muestra la cima sin eliminarla
    private static void verCima() {
        NodoHeap cima = heap.peek();

        if (cima == null) {
            System.out.println("El monticulo esta vacio.");
        } else {
            System.out.println("Cima del monticulo: " + cima);
        }
    }

    // Opción 4: pide un arreglo de elementos en cualquier orden y lo convierte en montículo
    private static void aplicarHeapify() {
        System.out.println("Atencion: el contenido actual del monticulo sera reemplazado por el nuevo arreglo.");

        int cantidad;
        do {
            System.out.print("Cuantos elementos tendra el arreglo?: ");
            cantidad = leerEntero();
            if (cantidad <= 0) {
                System.out.println("La cantidad debe ser mayor que cero.");
            }
        } while (cantidad <= 0);

        // Se llena el arreglo en el orden en que el usuario escribe los elementos
        List<NodoHeap> arreglo = new ArrayList<>();
        for (int i = 0; i < cantidad; i++) {
            System.out.println("Elemento " + (i + 1) + ":");
            System.out.print("   Clave: ");
            int clave = leerEntero();
            System.out.print("   Dato: ");
            String dato = leerTexto();
            arreglo.add(new NodoHeap(clave, dato));
        }

        System.out.println("\nArreglo original (desordenado): " + arreglo);

        // Se convierte el arreglo en un montículo válido
        heap.heapify(arreglo);

        System.out.println("\nResultado despues de heapify():");
        heap.mostrar();
    }

    // Opción 6: inserta varios elementos de prueba, uno por uno, para facilitar la demostración
    private static void cargarDatosEjemplo() {
        int[] claves = {50, 30, 40, 10, 20, 35, 5, 30};
        String[] datos = {"Revisar correos", "Pagar recibo", "Estudiar", "Entregar practica",
                "Llamar al banco", "Hacer ejercicio", "Emergencia", "Comprar comida"};

        // Cada elemento se inserta con insertar(), por lo que se aplica upHeapify() en cada inserción
        for (int i = 0; i < claves.length; i++) {
            heap.insertar(claves[i], datos[i]);
        }

        System.out.println("Se insertaron " + claves.length + " elementos de ejemplo (incluye una clave repetida: 30).\n");
        heap.mostrar();
    }

    // Opción 7: extrae la cima repetidamente hasta vaciar el montículo,
    // lo que muestra los elementos ordenados de menor a mayor clave
    private static void extraerTodos() {
        if (heap.estaVacio()) {
            System.out.println("El monticulo esta vacio.");
            return;
        }

        System.out.println("Elementos extraidos en orden (de menor a mayor clave):");
        int posicion = 1;
        while (!heap.estaVacio()) {
            System.out.println("   " + posicion + ". " + heap.eliminarMin());
            posicion++;
        }
        System.out.println("El monticulo quedo vacio.");
    }

    // Lee un número entero de forma segura; si el usuario escribe otra cosa, lo vuelve a pedir
    private static int leerEntero() {
        while (true) {
            String linea = scanner.nextLine().trim();
            try {
                return Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                System.out.print("Debe ingresar un numero entero. Intente de nuevo: ");
            }
        }
    }

    // Lee un texto que no esté vacío
    private static String leerTexto() {
        while (true) {
            String linea = scanner.nextLine().trim();
            if (!linea.isEmpty()) {
                return linea;
            }
            System.out.print("El dato no puede estar vacio. Intente de nuevo: ");
        }
    }
}
