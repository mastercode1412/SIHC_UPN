package test;

import java.util.List;

import dao.CitaDAO;
import modelo.Cita;

public class TestListarCitaDAO {

    public static void main(String[] args) {

        CitaDAO dao = new CitaDAO();

        List<Cita> lista = dao.listar();

        System.out.println("====================================");
        System.out.println("LISTA DE CITAS");
        System.out.println("====================================");

        for (Cita cita : lista) {

            System.out.println("ID Cita      : " + cita.getIdCita());
            System.out.println("Fecha        : " + cita.getFecha());
            System.out.println("Hora         : " + cita.getHora());
            System.out.println("Estado       : " + cita.getEstado());
            System.out.println("ID Paciente  : " + cita.getPaciente().getIdPaciente());
            System.out.println("ID Médico    : " + cita.getMedico().getIdMedico());

            System.out.println("------------------------------------");

        }

    }

}