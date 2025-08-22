package colegioquipux;

public class Materia {
    private String nombre;
    private String codigo;
    private Profesor profesorEncargado;


    public Materia(String nombre, String codigo, Profesor profesorEncargado) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.profesorEncargado = profesorEncargado;
    }


    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Profesor getProfesorEncargado() {
        return profesorEncargado;
    }

    public void setProfesorEncargado(Profesor profesorEncargado) {
        this.profesorEncargado = profesorEncargado;
    }

    public void mostrarInformacion() {
        System.out.println("Materia: " + nombre + " | Código: " + codigo + " | Profesor: " + profesorEncargado.getNombre());
    }
}
