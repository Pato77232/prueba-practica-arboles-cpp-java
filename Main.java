import java.util.Scanner;

// Clase principal con el menú interactivo
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArbolBST arbol = new ArbolBST();
        int opcion;

        do {
            System.out.println("\n===== SISTEMA DE GESTIÓN UTA =====");
            System.out.println("1. Insertar estudiante");
            System.out.println("2. Buscar estudiante por cédula");
            System.out.println("3. Eliminar estudiante");
            System.out.println("4. Recorrido Inorden");
            System.out.println("5. Recorrido Preorden");
            System.out.println("6. Recorrido Postorden");
            System.out.println("7. Recorrido por niveles (BFS)");
            System.out.println("8. Contar estudiantes");
            System.out.println("9. Calcular altura del árbol");
            System.out.println("10. Estudiante con mayor nota");
            System.out.println("11. Estudiante con menor nota");
            System.out.println("12. Mostrar aprobados");
            System.out.println("13. Mostrar reprobados");
            System.out.println("14. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                    System.out.print("Cédula: ");
                    String cedula = sc.nextLine();
                    System.out.print("Apellidos: ");
                    String apellidos = sc.nextLine();
                    System.out.print("Nombres: ");
                    String nombres = sc.nextLine();
                    System.out.print("Nota final (0-10): ");
                    double nota = sc.nextDouble();
                    sc.nextLine();
                    // Validar que la nota esté en rango válido
                    if (nota < 0 || nota > 10) {
                        System.out.println("Nota inválida. Debe ser entre 0 y 10.");
                        break;
                    }
                    System.out.print("Carrera: ");
                    String carrera = sc.nextLine();
                    System.out.print("Nivel: ");
                    String nivel = sc.nextLine();
                    arbol.insertarEstudiante(new Estudiante(cedula, apellidos, nombres, nota, carrera, nivel));
                    System.out.println("Estudiante insertado.");
                    break;
                case 2:
                    System.out.print("Cédula a buscar: ");
                    arbol.buscarEstudiante(sc.nextLine());
                    break;
                case 3:
                    System.out.print("Cédula a eliminar: ");
                    arbol.eliminarEstudiante(sc.nextLine());
                    break;
                case 4: arbol.recorridoInorden(); break;
                case 5: arbol.recorridoPreorden(); break;
                case 6: arbol.recorridoPostorden(); break;
                case 7: arbol.recorridoPorNiveles(); break;
                case 8: arbol.contarNodos(); break;
                case 9: arbol.calcularAltura(); break;
                case 10: arbol.buscarNotaMayor(); break;
                case 11: arbol.buscarNotaMenor(); break;
                case 12: arbol.mostrarAprobados(); break;
                case 13: arbol.mostrarReprobados(); break;
                case 14: System.out.println("Hasta luego!"); break;
                default: System.out.println("Opción inválida.");
            }

        } while (opcion != 14);

        sc.close();
    }
}