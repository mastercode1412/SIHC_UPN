package test;

import dao.HistorialClinicoDAO;
import modelo.HistorialClinico;
import modelo.Paciente;

public class TestActualizarHistorialClinicoDAO {

    public static void main(String[] args) {

        Paciente paciente = new Paciente();

        paciente.setIdPaciente(1);

        HistorialClinico historial =
                new HistorialClinico();

        historial.setIdHistorial(1);

        historial.setDiagnostico(
                "Diabetes Mellitus Tipo II");

        historial.setTratamiento(
                "Metformina 850 mg");

        historial.setObservaciones(
                "Control mensual.");

        historial.setPaciente(paciente);

        HistorialClinicoDAO dao =
                new HistorialClinicoDAO();

        boolean actualizado =
                dao.actualizar(historial);

        System.out.println();

        System.out.println(
                "================================");

        if (actualizado) {

            System.out.println(
                    "ACTUALIZACIÓN CORRECTA");

        } else {

            System.out.println(
                    "NO SE PUDO ACTUALIZAR");

        }

        System.out.println(
                "================================");

    }

}