package Modelo;

public class Alumno {

    private int idEstudiante;
    private String nombre;
    private String apellido;

    public Alumno(int idEstudiante, String nombre, String apellido) {
        this.idEstudiante = idEstudiante;
        this.nombre = nombre;
        this.apellido = apellido;
    }

    public int getIdEstudiante() {
        return idEstudiante;
    }

    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }


}
