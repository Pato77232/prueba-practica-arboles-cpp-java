import java.util.LinkedList;
import java.util.Queue;

// Árbol Binario de Búsqueda - toda la lógica del árbol va aquí
public class ArbolBST {
    private Nodo raiz; // nodo raíz del árbol

    public ArbolBST() {
        this.raiz = null;
    }

    // ===================== INSERTAR =====================
    public void insertarEstudiante(Estudiante est) {
        raiz = insertarRecursivo(raiz, est);
    }

    // Recorre el árbol hasta encontrar donde insertar
    private Nodo insertarRecursivo(Nodo nodo, Estudiante est) {
        if (nodo == null) {
            return new Nodo(est); // lugar vacío encontrado, insertar aquí
        }

        int comparacion = est.cedula.compareTo(nodo.estudiante.cedula);

        if (comparacion < 0) {
            nodo.izquierdo = insertarRecursivo(nodo.izquierdo, est); // va al subárbol izquierdo
        } else if (comparacion > 0) {
            nodo.derecho = insertarRecursivo(nodo.derecho, est); // va al subárbol derecho
        } else {
            System.out.println("Ya existe un estudiante con esa cédula.");
        }

        return nodo;
    }

    // ===================== BUSCAR =====================
    public void buscarEstudiante(String cedula) {
        Nodo resultado = buscarRecursivo(raiz, cedula);
        if (resultado != null) {
            System.out.println("Estudiante encontrado:");
            resultado.estudiante.mostrar();
        } else {
            System.out.println("No se encontró estudiante con cédula: " + cedula);
        }
    }

    private Nodo buscarRecursivo(Nodo nodo, String cedula) {
        if (nodo == null) return null; // no existe
        if (cedula.equals(nodo.estudiante.cedula)) return nodo; // encontrado

        // Comparamos para saber a qué lado ir
        if (cedula.compareTo(nodo.estudiante.cedula) < 0) {
            return buscarRecursivo(nodo.izquierdo, cedula);
        } else {
            return buscarRecursivo(nodo.derecho, cedula);
        }
    }

    // ===================== ELIMINAR =====================
    public void eliminarEstudiante(String cedula) {
        if (buscarRecursivo(raiz, cedula) == null) {
            System.out.println("No se encontró el estudiante.");
            return;
        }
        raiz = eliminarRecursivo(raiz, cedula);
        System.out.println("Estudiante eliminado correctamente.");
    }

    private Nodo eliminarRecursivo(Nodo nodo, String cedula) {
        if (nodo == null) return null;

        int comparacion = cedula.compareTo(nodo.estudiante.cedula);

        if (comparacion < 0) {
            nodo.izquierdo = eliminarRecursivo(nodo.izquierdo, cedula);
        } else if (comparacion > 0) {
            nodo.derecho = eliminarRecursivo(nodo.derecho, cedula);
        } else {
            // Nodo encontrado - 3 casos posibles
            if (nodo.izquierdo == null) return nodo.derecho; // sin hijo izquierdo
            if (nodo.derecho == null) return nodo.izquierdo; // sin hijo derecho

            // Tiene dos hijos: buscamos el sucesor inorden (mínimo del subárbol derecho)
            Nodo sucesor = encontrarMinimo(nodo.derecho);
            nodo.estudiante = sucesor.estudiante;
            nodo.derecho = eliminarRecursivo(nodo.derecho, sucesor.estudiante.cedula);
        }
        return nodo;
    }

    // Encuentra el nodo con la cédula más pequeña (el más a la izquierda)
    private Nodo encontrarMinimo(Nodo nodo) {
        while (nodo.izquierdo != null) {
            nodo = nodo.izquierdo;
        }
        return nodo;
    }

    // ===================== RECORRIDOS =====================

    // INORDEN: izquierdo -> raíz -> derecho (resultado ordenado por cédula)
    public void recorridoInorden() {
        System.out.println("=== Recorrido Inorden ===");
        if (raiz == null) { System.out.println("Árbol vacío."); return; }
        inordenRecursivo(raiz);
    }

    private void inordenRecursivo(Nodo nodo) {
        if (nodo == null) return;
        inordenRecursivo(nodo.izquierdo);
        nodo.estudiante.mostrar();
        inordenRecursivo(nodo.derecho);
    }

    // PREORDEN: raíz -> izquierdo -> derecho
    public void recorridoPreorden() {
        System.out.println("=== Recorrido Preorden ===");
        if (raiz == null) { System.out.println("Árbol vacío."); return; }
        preordenRecursivo(raiz);
    }

    private void preordenRecursivo(Nodo nodo) {
        if (nodo == null) return;
        nodo.estudiante.mostrar();
        preordenRecursivo(nodo.izquierdo);
        preordenRecursivo(nodo.derecho);
    }

    // POSTORDEN: izquierdo -> derecho -> raíz
    public void recorridoPostorden() {
        System.out.println("=== Recorrido Postorden ===");
        if (raiz == null) { System.out.println("Árbol vacío."); return; }
        postordenRecursivo(raiz);
    }

    private void postordenRecursivo(Nodo nodo) {
        if (nodo == null) return;
        postordenRecursivo(nodo.izquierdo);
        postordenRecursivo(nodo.derecho);
        nodo.estudiante.mostrar();
    }

    // BFS / POR NIVELES: usamos una cola (Queue) para recorrer nivel por nivel
    public void recorridoPorNiveles() {
        System.out.println("=== Recorrido por Niveles (BFS) ===");
        if (raiz == null) { System.out.println("Árbol vacío."); return; }

        Queue<Nodo> cola = new LinkedList<>();
        cola.add(raiz); // empezamos desde la raíz

        while (!cola.isEmpty()) {
            Nodo actual = cola.poll(); // sacamos el primero de la cola
            actual.estudiante.mostrar();

            // Añadimos hijos a la cola para procesarlos después
            if (actual.izquierdo != null) cola.add(actual.izquierdo);
            if (actual.derecho != null) cola.add(actual.derecho);
        }
    }

    // ===================== FUNCIONES AVANZADAS =====================

    public void contarNodos() {
        System.out.println("Total de estudiantes: " + contarRecursivo(raiz));
    }

    private int contarRecursivo(Nodo nodo) {
        if (nodo == null) return 0;
        return 1 + contarRecursivo(nodo.izquierdo) + contarRecursivo(nodo.derecho);
    }

    public void calcularAltura() {
        System.out.println("Altura del árbol: " + alturaRecursiva(raiz));
    }

    private int alturaRecursiva(Nodo nodo) {
        if (nodo == null) return 0;
        int altIzq = alturaRecursiva(nodo.izquierdo);
        int altDer = alturaRecursiva(nodo.derecho);
        return 1 + Math.max(altIzq, altDer); // tomamos el camino más largo
    }

    public void buscarNotaMayor() {
        if (raiz == null) { System.out.println("Árbol vacío."); return; }
        // Usamos un arreglo de 1 elemento para poder modificarlo dentro del lambda
        Nodo[] mayor = { raiz };
        buscarMayorRecursivo(raiz, mayor);
        System.out.println("Estudiante con mayor nota:");
        mayor[0].estudiante.mostrar();
    }

    private void buscarMayorRecursivo(Nodo nodo, Nodo[] mayor) {
        if (nodo == null) return;
        if (nodo.estudiante.notaFinal > mayor[0].estudiante.notaFinal) {
            mayor[0] = nodo;
        }
        buscarMayorRecursivo(nodo.izquierdo, mayor);
        buscarMayorRecursivo(nodo.derecho, mayor);
    }

    public void buscarNotaMenor() {
        if (raiz == null) { System.out.println("Árbol vacío."); return; }
        Nodo[] menor = { raiz };
        buscarMenorRecursivo(raiz, menor);
        System.out.println("Estudiante con menor nota:");
        menor[0].estudiante.mostrar();
    }

    private void buscarMenorRecursivo(Nodo nodo, Nodo[] menor) {
        if (nodo == null) return;
        if (nodo.estudiante.notaFinal < menor[0].estudiante.notaFinal) {
            menor[0] = nodo;
        }
        buscarMenorRecursivo(nodo.izquierdo, menor);
        buscarMenorRecursivo(nodo.derecho, menor);
    }

    // Aprobado = nota >= 7 (escala sobre 10)
    public void mostrarAprobados() {
        System.out.println("=== Estudiantes Aprobados (nota >= 7) ===");
        mostrarPorCondicion(raiz, true);
    }

    public void mostrarReprobados() {
        System.out.println("=== Estudiantes Reprobados (nota < 7) ===");
        mostrarPorCondicion(raiz, false);
    }

    // Recorre todo el árbol y filtra según aprobado o no
    private void mostrarPorCondicion(Nodo nodo, boolean aprobado) {
        if (nodo == null) return;
        mostrarPorCondicion(nodo.izquierdo, aprobado);
        if (aprobado && nodo.estudiante.notaFinal >= 7) nodo.estudiante.mostrar();
        if (!aprobado && nodo.estudiante.notaFinal < 7) nodo.estudiante.mostrar();
        mostrarPorCondicion(nodo.derecho, aprobado);
    }
}