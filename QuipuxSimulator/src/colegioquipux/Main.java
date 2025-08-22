package colegioquipux;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Crear profesor y horario
        Profesor prof1 = new Profesor("Juan Pablo Arango", 31);
        Profesor prof2 = new Profesor("Eder Valencia", 40);
        Horario horario = new Horario();
        horario.agregarClase("Lunes", "Matemáticas");
        horario.agregarClase("Miércoles", "Física");
        horario.agregarClase("Viernes", "Química");

        // Crear estudiantes
        Estudiante est1 = new Estudiante("Samuel Orozco", 17);
        Estudiante est2 = new Estudiante("Cristobal Ocampo", 16);

        // Crear materias
        Materia mat1 = new Materia("Matemáticas", "MAT101", prof1);
        Materia mat2 = new Materia("Física", "FIS202", prof2);

        // Crear tareas
        Tarea tarea1 = new Tarea("Álgebra", "Resolver ejercicios del libro página 42.");
        Tarea tarea2 = new Tarea("Cinemática", "Hacer resumen de conceptos.");

        // Listas
        List<Estudiante> estudiantes = new ArrayList<>();
        estudiantes.add(est1);
        estudiantes.add(est2);

        List<Materia> materias = new ArrayList<>();
        materias.add(mat1);
        materias.add(mat2);

        int opcion;

        do {
            System.out.println("\n===== SISTEMA COLEGIO QUIPUX =====");
            System.out.println("1. Ver presentación de profesores");
            System.out.println("2. Ver presentación de estudiantes");
            System.out.println("3. Ver materias disponibles");
            System.out.println("4. Ver horario");
            System.out.println("5. Asignar tarea a todos los estudiantes");
            System.out.println("6. Estudiantes hacen tareas");
            System.out.println("7. Profesor enseña y evalúa");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1 -> prof1.presentarse();

                case 2 -> {
                    for (Estudiante e : estudiantes) {
                        e.presentarse();
                    }
                }

                case 3 -> {
                    for (Materia m : materias) {
                        m.mostrarInformacion();
                    }
                }

                case 4 -> horario.mostrarHorario();

                case 5 -> {
                    for (Estudiante e : estudiantes) {
                        e.agregarTarea(tarea1);
                        e.agregarTarea(tarea2);
                    }
                }

                case 6 -> {
                    for (Estudiante e : estudiantes) {
                        e.hacerTarea();
                    }
                }

                case 7 -> {
                    prof1.enseñar();
                    prof1.evaluar();
                }

                case 0 -> System.out.println("Saliendo del sistema...");

                default -> System.out.println("Opción inválida.");
            }

        } while (opcion != 0);

        sc.close();
    }
}
