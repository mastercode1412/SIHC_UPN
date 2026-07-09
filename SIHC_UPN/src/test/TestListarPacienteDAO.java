package test;

import java.util.List;

import dao.PacienteDAO;
import modelo.Paciente;

public class TestListarPacienteDAO {

    public static void main(String[] args) {

        PacienteDAO dao = new PacienteDAO();

        List<Paciente> lista = dao.listar();

        System.out.println("========================================");
        System.out.println("LISTA DE PACIENTES");
        System.out.println("========================================");

        if (lista.isEmpty()) {

            System.out.println("No existen pacientes registrados.");

        } else {

            for (Paciente paciente : lista) {

                paciente.mostrarDatos();

                System.out.println("----------------------------------------");

            }

        }

    }

}