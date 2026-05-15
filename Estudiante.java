// Clase que representa a un estudiante en el árbol
public class Estudiante {
    String cedula;
    String apellidos;
    String nombres;
    double notaFinal;
    String carrera;
    String nivel;

    // Constructor para crear un estudiante con todos sus datos
    public Estudiante(String cedula, String apellidos, String nombres,
                      double notaFinal, String carrera, String nivel) {
        this.cedula = cedula;
        this.apellidos = apellidos;
        this.nombres = nombres;
        this.notaFinal = notaFinal;
        this.carrera = carrera;
        this.nivel = nivel;
    }

    // Muestra la info del estudiante de forma ordenada
    public void mostrar() {
        System.out.println("Cédula: " + cedula);
        System.out.println("Nombre: " + nombres + " " + apellidos);
        System.out.println("Nota: " + notaFinal);
        System.out.println("Carrera: " + carrera + " - Nivel: " + nivel);
        System.out.println("-------------------------------");
    }
}