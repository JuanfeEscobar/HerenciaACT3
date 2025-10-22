// Clase derivada Profesor
// Hereda de Persona y agrega atributos y métodos específicos.

public class Profesor extends Persona {
    private String materia;

    public Profesor(String nombre, int edad, String materia) {
        super(nombre, edad);
        this.materia = materia;
    }

    // Sobrescritura del método actividad()
    @Override
    public void actividad() {
        System.out.println(nombre + " está impartiendo la materia de " + materia + ".");
    }

    // Método exclusivo de Profesor
    public void calificar() {
        System.out.println(nombre + " está calificando exámenes.");
    }
}
