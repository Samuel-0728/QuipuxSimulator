package colegioquipux;

public class Profesor extends Persona {

    public Profesor(String nombre, int edad) {
        super(nombre, edad);
    }

    public void enseñar() {
        System.out.println(getNombre() + " está enseñando la clase.");
    }

    public void evaluar() {
        System.out.println(getNombre() + " está evaluando a los estudiantes.");
    }

    @Override
    public void presentarse() {
        System.out.println("Hola, soy el profesor " + getNombre() + ", tengo " + getEdad() + " años.");
    }
}
