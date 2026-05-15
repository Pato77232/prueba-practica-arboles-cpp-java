# prueba-practica-arboles-cpp-java

Sistema académico de gestión de estudiantes implementado con **Árboles Binarios de Búsqueda (BST)** en dos lenguajes: C++ y Java. Desarrollado como prueba práctica de la asignatura Estructura de Datos.

---

## Descripción del proyecto

El sistema permite gestionar estudiantes de la Universidad Técnica de Ambato mediante un árbol binario de búsqueda. Cada estudiante contiene: cédula, apellidos, nombres, nota final, carrera y nivel. La cédula actúa como clave de ordenamiento dentro del árbol.

Se implementaron todas las operaciones clásicas de un BST: inserción, búsqueda, eliminación y cuatro tipos de recorrido (Inorden, Preorden, Postorden y BFS). Además se incluyen funciones avanzadas como cálculo de altura, conteo de nodos y filtrado por nota.

---

## Estructura del repositorio
prueba-practica-arboles-cpp-java/
├── cpp/
│   ├── main.cpp
│   └── README_cpp.md
├── java/
│   ├── Estudiante.java
│   ├── Nodo.java
│   ├── ArbolBST.java
│   └── Main.java
├── evidencias/
│   └── (capturas de ejecución)
└── README.md
---

## Tecnologías utilizadas

| Lenguaje | Versión recomendada |
|----------|-------------------|
| C++ | C++17 o superior |
| Java | JDK 11 o superior |

---

## Compilación y ejecución

### Java

```bash
# Compilar (desde el directorio raiz/)
javac Estudiante.java Nodo.java ArbolBST.java Main.java

# Ejecutar
java Main
```

---

## Funciones implementadas

| Función | Descripción |
|--------|-------------|
| `insertarEstudiante()` | Inserta un nuevo estudiante en el árbol usando su cédula como clave |
| `buscarEstudiante()` | Busca un estudiante por cédula y muestra sus datos |
| `eliminarEstudiante()` | Elimina un nodo del árbol manejando los 3 casos del BST |
| `recorridoInorden()` | Recorre: izquierdo → raíz → derecho (resultado ordenado por cédula) |
| `recorridoPreorden()` | Recorre: raíz → izquierdo → derecho |
| `recorridoPostorden()` | Recorre: izquierdo → derecho → raíz |
| `recorridoPorNiveles()` | BFS usando una cola, recorre el árbol nivel por nivel |
| `contarNodos()` | Cuenta el total de estudiantes registrados |
| `calcularAltura()` | Calcula la altura máxima del árbol de forma recursiva |
| `buscarNotaMayor()` | Recorre todo el árbol y retorna el estudiante con la nota más alta |
| `buscarNotaMenor()` | Recorre todo el árbol y retorna el estudiante con la nota más baja |
| `mostrarAprobados()` | Muestra estudiantes con nota >= 7 |
| `mostrarReprobados()` | Muestra estudiantes con nota < 7 |

---

## Menú del sistema
===== SISTEMA DE GESTIÓN UTA =====

Insertar estudiante
Buscar estudiante por cédula
Eliminar estudiante
Recorrido Inorden
Recorrido Preorden
Recorrido Postorden
Recorrido por niveles (BFS)
Contar estudiantes
Calcular altura del árbol
Estudiante con mayor nota
Estudiante con menor nota
Mostrar aprobados
Mostrar reprobados
Salir
---

## Conceptos aplicados

- **Árbol Binario de Búsqueda (BST):** estructura donde los nodos menores van a la izquierda y los mayores a la derecha, permitiendo búsquedas eficientes.
- **Recursividad:** inserción, eliminación, recorridos y cálculo de altura se implementan de forma recursiva.
- **BFS (Breadth-First Search):** recorrido por niveles usando una cola (queue).
- **Punteros en C++ / Referencias en Java:** manejo dinámico de memoria para los nodos del árbol.
- **Programación orientada a objetos (Java):** clases `Estudiante`, `Nodo` y `ArbolBST` con responsabilidades separadas.
- **Validación de datos:** se valida que la nota esté en el rango 0–10 antes de insertar.

---

## Autor

- **Nombre:** Edwin Caraguay
- **Asignatura:** Estructura de Datos
- **Universidad:** Universidad Técnica de Ambato
- **Curso:** 3ro "B" Software

## Capturas de Ejecución
![alt text](image.png)
![alt text](image-1.png)
![alt text](image-2.png)