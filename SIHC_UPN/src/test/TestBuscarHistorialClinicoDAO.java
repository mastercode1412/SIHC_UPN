package test;

import dao.HistorialClinicoDAO;
import modelo.HistorialClinico;

public class TestBuscarHistorialClinicoDAO {

    public static void main(String[] args) {

        HistorialClinicoDAO dao =
                new HistorialClinicoDAO();

        HistorialClinico historial =
                dao.buscar(1);

        System.out.println();

        System.out.println(
                "================================");

        if (historial != null) {

            System.out.println(
                    "ID : "
                    + historial.getIdHistorial());

            System.out.println(
                    "Paciente : "
                    + historial.getPaciente());

            System.out.println(
                    "Diagnóstico : "
                    + historial.getDiagnostico());

            System.out.println(
                    "Tratamiento : "
                    + historial.getTratamiento());

            System.out.println(
                    "Observaciones : "
                    + historial.getObservaciones());

        } else {

            System.out.println(
                    "NO EXISTE EL REGISTRO");

        }

        System.out.println(
                "================================");

    }

}