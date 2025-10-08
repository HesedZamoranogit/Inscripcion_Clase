package Controlador;

import Modelo.Curso;
import Modelo.Inscripcion;

import java.util.ArrayList;
import java.util.List;

public class ControladorInscripcion {

    private List<Curso> cursosDisponibles;
    public Inscripcion inscripcion;

    public ControladorInscripcion(Inscripcion inscripcion) {
        this.inscripcion = inscripcion;
        this.cursosDisponibles = new ArrayList<>();

        // Cursos de ejemplo cargados al iniciar
        cursosDisponibles.add(new Curso(1, "Arquitectura de Sw", 500));
        cursosDisponibles.add(new Curso(2, "Calculo", 400));
        cursosDisponibles.add(new Curso(3, "Programación", 800));
        cursosDisponibles.add(new Curso(4, "Salud y Desarrollo", 300));
    }

    public List<Curso> obtenerCursosDisponibles() {
        return cursosDisponibles;
    }

    public void agregarCursoInscripcion(int idCurso) {
        Curso curso = buscarCursoPorId(idCurso);
        if (curso != null) {
            inscripcion.agregarCurso(curso);
            cursosDisponibles.remove(curso);
        } else {
            System.out.println("Curso no encontrado.");
        }
    }

    public void eliminarCursoInscripcion(int idCurso) {
        Curso curso = buscarCursoEnInscritos(idCurso);
        if (curso != null) {
            inscripcion.eliminarCurso(idCurso);
            cursosDisponibles.add(curso);
        } else {
            System.out.println("Curso no encontrado en inscritos.");
        }
    }

    public double calcularTotal() {
        inscripcion.calcularTotalPagar();
        return inscripcion.getTotalPagar();
    }

    public void generarFichaPago() {
        inscripcion.generarFichaPago();
    }

    private Curso buscarCursoPorId(int idCurso) {
        for (Curso c : cursosDisponibles) {
            if (c.getIdCurso() == idCurso) return c;
        }
        return null;
    }

    private Curso buscarCursoEnInscritos(int idCurso) {
        for (Curso c : inscripcion.getCursosSeleccionados()) {
            if (c.getIdCurso() == idCurso) return c;
        }
        return null;
    }


}
