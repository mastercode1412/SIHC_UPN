package test;

import dao.HistorialClinicoDAO;
import modelo.HistorialClinico;
import modelo.Paciente;

public class TestInsertarHistorialClinicoDAO {

    public static void main(String[] args) {

        // Crear paciente

        Paciente paciente = new Paciente();

        paciente.setIdPaciente(22);

        // Crear historial clínico

        HistorialClinico historial = new HistorialClinico();

        historial.setDiagnostico(
                "Hipertensión Arterial");

        historial.setTratamiento(
                "Losartán 50 mg cada 24 horas");

        historial.setObservaciones(
                "Paciente estable.");

        historial.setPaciente(paciente);

        // Registrar

        HistorialClinicoDAO dao =
                new HistorialClinicoDAO();

        boolean registrado =
                dao.insertar(historial);

        System.out.println();

        System.out.println(
                "================================");

        if (registrado) {

            System.out.println(
                    "REGISTRO CORRECTO");

        } else {

            System.out.println(
                    "NO SE PUDO REGISTRAR");

        }

        System.out.println(
                "================================");

    }

}