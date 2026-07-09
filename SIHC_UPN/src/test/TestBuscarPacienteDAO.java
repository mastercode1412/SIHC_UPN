package test;

import dao.PacienteDAO;
import modelo.Paciente;

public class TestBuscarPacienteDAO {

    public static void main(String[] args) {

        PacienteDAO dao = new PacienteDAO();

        Paciente paciente = dao.buscar(20);

        if (paciente != null) {

            System.out.println("==============================");
            System.out.println("PACIENTE ENCONTRADO");
            System.out.println("==============================");

            paciente.mostrarDatos();

        } else {

            System.out.println("==============================");
            System.out.println("PACIENTE NO ENCONTRADO");
            System.out.println("==============================");

        }

    }

}