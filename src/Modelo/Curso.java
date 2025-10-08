package Modelo;

public class Curso {

    private int idCurso;
    private String nombre;
    private double costo;

    public Curso(int idCurso, String nombre, double costo) {
        this.idCurso = idCurso;
        this.nombre = nombre;
        this.costo = costo;
    }

    public int getIdCurso() {
        return idCurso;
    }

    public String getNombre() {
        return nombre;
    }

    public double getCosto() {
        return costo;
    }

    public void mostrarDatosBasicos() {
        System.out.println(idCurso + " - " + nombre + " ($" + costo + ")");
    }


}
