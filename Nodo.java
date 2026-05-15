// Nodo del árbol binario - guarda un estudiante y apunta a sus hijos
public class Nodo {
    Estudiante estudiante;
    Nodo izquierdo; // hijo izquierdo (cédulas menores)
    Nodo derecho;   // hijo derecho (cédulas mayores)

    public Nodo(Estudiante estudiante) {
        this.estudiante = estudiante;
        this.izquierdo = null;
        this.derecho = null;
    }
}