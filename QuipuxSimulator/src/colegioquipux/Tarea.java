package colegioquipux;

public class Tarea {
    private String titulo;
    private String descripcion;

    public Tarea(String titulo, String descripcion) {
        this.titulo = titulo;
        this.descripcion = descripcion;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void mostrarTarea() {
        System.out.println(" Tarea: " + titulo);
        System.out.println("   Descripción: " + descripcion);
    }
}
