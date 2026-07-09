package test;

import java.util.List;

import dao.HistorialClinicoDAO;
import modelo.HistorialClinico;

public class TestListarHistorialClinicoDAO {

    public static void main(String[] args) {

        HistorialClinicoDAO dao =
                new HistorialClinicoDAO();

        List<HistorialClinico> lista =
                dao.listar();

        System.out.println();

        System.out.println(
                "========= HISTORIALES =========");

        for (HistorialClinico historial : lista) {

            System.out.println();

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

        }

    }

}