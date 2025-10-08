import Controlador.ControladorInscripcion;
import Modelo.Alumno;
import Modelo.Inscripcion;
import Vista.VistaInscripcion;

public class Main {
    public static void main(String[] args) {

        Alumno alumno = new Alumno(1, "Juan", "Pérez");
        Inscripcion inscripcion = new Inscripcion(1001, alumno);
        ControladorInscripcion controlador = new ControladorInscripcion(inscripcion);
        VistaInscripcion vista = new VistaInscripcion(controlador);

        vista.iniciar();


    }
}