// Programa principal para probar la herencia y la sobrescritura de métodos.

public class Principal {
    public static void main(String[] args) {
        // Instancia de la clase base
        Persona persona1 = new Persona("Ana", 30);
        persona1.mostrarInformacion();
        persona1.actividad();

        System.out.println("-------------------------");

        // Instancia de la subclase Estudiante
        Estudiante estudiante1 = new Estudiante("Carlos", 20, "Ingeniería en Sistemas");
        estudiante1.mostrarInformacion();
        estudiante1.actividad(); // Método sobrescrito
        estudiante1.estudiar();

        System.out.println("-------------------------");

        // Instancia de la subclase Profesor
        Profesor profesor1 = new Profesor("Laura", 45, "Programación");
        profesor1.mostrarInformacion();
        profesor1.actividad(); // Método sobrescrito
        profesor1.calificar();
    }
}
