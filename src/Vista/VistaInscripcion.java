package Vista;

import Controlador.ControladorInscripcion;
import Modelo.Curso;

import java.util.List;
import java.util.Scanner;

public class VistaInscripcion {

    private ControladorInscripcion controlador;
    private Scanner scanner;

    public VistaInscripcion(ControladorInscripcion controlador) {
        this.controlador = controlador;
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {
        int opcion;
        do {
            System.out.println("\n=== MENU INSCRIPCION ===");
            System.out.println("ID -> 1. Mostrar cursos disponibles");
            System.out.println("2. Mostrar cursos inscritos y total");
            System.out.println("3. Agregar curso a inscripción");
            System.out.println("4. Generar ficha de pago");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1 -> mostrarCursosDisponibles();
                case 2 -> mostrarCursosInscritos();
                case 3 -> agregarCurso();
                case 4 -> controlador.generarFichaPago();
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción inválida");
            }

        } while (opcion != 0);
    }

    public void mostrarCursosDisponibles() {
        List<Curso> cursos = controlador.obtenerCursosDisponibles();
        System.out.println("\n=== CURSOS DISPONIBLES ===");
        if (cursos.isEmpty()) {
            System.out.println("No hay cursos disponibles.");
        } else {
            for (Curso c : cursos) {
                c.mostrarDatosBasicos();
            }
        }
    }

    public void agregarCurso() {
        mostrarCursosDisponibles();
        System.out.print("Ingrese el ID del curso a inscribir: ");
        int id = scanner.nextInt();
        controlador.agregarCursoInscripcion(id);
    }

    public void eliminarCurso() {
        mostrarCursosInscritos();
        System.out.print("Ingrese el ID del curso a eliminar: ");
        int id = scanner.nextInt();
        controlador.eliminarCursoInscripcion(id);
    }

    public void mostrarCursosInscritos() {
        System.out.println("\n=== CURSOS INSCRITOS ===");
        var inscritos = controlador.inscripcion.getCursosSeleccionados();
        if (inscritos.isEmpty()) {
            System.out.println("No hay cursos inscritos.");
        } else {
            for (Curso c : inscritos) {
                c.mostrarDatosBasicos();
            }
            System.out.println("TOTAL A PAGAR: $" + controlador.calcularTotal());
        }
    }


}
