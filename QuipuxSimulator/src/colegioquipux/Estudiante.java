package colegioquipux;

import java.util.ArrayList;
import java.util.List;

public class Estudiante extends Persona {
    private List<Tarea> tareas;

    public Estudiante(String nombre, int edad) {
        super(nombre, edad);
        tareas = new ArrayList<>();
    }

    public void hacerTarea() {
        if (tareas.isEmpty()) {
            System.out.println(getNombre() + " no tiene tareas asignadas.");
        } else {
            System.out.println(getNombre() + " está haciendo sus tareas:");
            for (Tarea tarea : tareas) {
                tarea.mostrarTarea();
            }
            tareas.clear(); // Se asume que las hace todas
        }
    }

    public void estudiar() {
        System.out.println(getNombre() + " está repasando sus apuntes con dedicación.");
    }

    public void agregarTarea(Tarea tarea) {
        tareas.add(tarea);
        System.out.println(" Nueva tarea asignada a " + getNombre() + ": " + tarea.getTitulo());
    }

    @Override
    public void presentarse() {
        System.out.println("️ Estudiante " + getNombre() + ", edad " + getEdad());
    }
}
