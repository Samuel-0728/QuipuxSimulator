package colegioquipux;

import java.util.HashMap;
import java.util.Map;

public class Horario {
    private Map<String, String> horarioPorDia;

    public Horario() {
        horarioPorDia = new HashMap<>();
    }

    public void agregarClase(String dia, String materia) {
        horarioPorDia.put(dia, materia);
    }

    public void mostrarHorario() {
        System.out.println(" Horario de clases:");
        for (Map.Entry<String, String> entry : horarioPorDia.entrySet()) {
            System.out.println(" - " + entry.getKey() + ": " + entry.getValue());
        }
    }
}
