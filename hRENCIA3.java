// Clase derivada Estudiante
// Hereda de Persona y agrega atributos y métodos propios.

public class Estudiante extends Persona {
    private String carrera;

    // Constructor que reutiliza el constructor de la clase base con super()
    public Estudiante(String nombre, int edad, String carrera) {
        super(nombre, edad);
        this.carrera = carrera;
    }

    // Sobrescritura del método actividad()
    @Override
    public void actividad() {
        System.out.println(nombre + " está estudiando la carrera de " + carrera + ".");
    }

    // Método exclusivo de Estudiante
    public void estudiar() {
        System.out.println(nombre + " está repasando para sus exámenes.");
    }
}
