package test;

import dao.CitaDAO;
import modelo.Cita;

public class TestBuscarCitaDAO {

    public static void main(String[] args) {

        CitaDAO dao = new CitaDAO();

        // Cambiar por un ID existente

        Cita cita = dao.buscar(1);

        if (cita != null) {

            System.out.println("==================================");
            System.out.println("CITA ENCONTRADA");
            System.out.println("==================================");

            System.out.println("ID Cita      : " + cita.getIdCita());
            System.out.println("Fecha        : " + cita.getFecha());
            System.out.println("Hora         : " + cita.getHora());
            System.out.println("Estado       : " + cita.getEstado());
            System.out.println("ID Paciente  : " + cita.getPaciente().getIdPaciente());
            System.out.println("ID Médico    : " + cita.getMedico().getIdMedico());

        } else {

            System.out.println("==================================");
            System.out.println("CITA NO ENCONTRADA");
            System.out.println("==================================");

        }

    }

}