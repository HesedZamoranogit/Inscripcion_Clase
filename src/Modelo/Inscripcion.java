package Modelo;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Inscripcion {

    private int idInscripcion;
    private Date fechaInscripcion;
    private List<Curso> cursosSeleccionados;
    private double totalPagar;
    private Alumno alumno;

    public Inscripcion(int idInscripcion, Alumno alumno) {
        this.idInscripcion = idInscripcion;
        this.alumno = alumno;
        this.fechaInscripcion = new Date();
        this.cursosSeleccionados = new ArrayList<>();
        this.totalPagar = 0;
    }

    public void agregarCurso(Curso curso) {
        cursosSeleccionados.add(curso);
        calcularTotalPagar();
    }

    public void eliminarCurso(int idCurso) {
        cursosSeleccionados.removeIf(c -> c.getIdCurso() == idCurso);
        calcularTotalPagar();
    }

    public void calcularTotalPagar() {
        totalPagar = 0;
        for (Curso c : cursosSeleccionados) {
            totalPagar += c.getCosto();
        }
    }

    public double getTotalPagar() {
        return totalPagar;
    }

    public List<Curso> getCursosSeleccionados() {
        return cursosSeleccionados;
    }

    public void generarFichaPago() {
        System.out.println("=== FICHA DE PAGO ===");
        System.out.println("Alumno: " + alumno.getNombreCompleto());
        System.out.println("Fecha: " + fechaInscripcion);
        System.out.println("Cursos inscritos:");
        for (Curso c : cursosSeleccionados) {
            System.out.println(" - " + c.getNombre() + " ($" + c.getCosto() + ")");
        }
        System.out.println("TOTAL A PAGAR: $" + totalPagar);
        System.out.println("=====================");
    }



}
