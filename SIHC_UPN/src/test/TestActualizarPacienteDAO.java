package test;

import java.time.LocalDate;

import dao.PacienteDAO;
import modelo.Paciente;

public class TestActualizarPacienteDAO {

    public static void main(String[] args) {

         // CREAR PACIENTE
        
        Paciente paciente = new Paciente();

        // IMPORTANTE:
        // Debe existir este ID en la BD
        paciente.setIdPaciente(21);

        paciente.setNombres("Juan Carlos");
        paciente.setApellidos("Perez Soto");
        paciente.setDni("74589632");
        paciente.setTelefono("999888777");
        paciente.setDireccion("Av. Javier Prado 1500");
        paciente.setFechaNacimiento(LocalDate.of(1998, 5, 10));
        paciente.setGenero("Masculino");

        // ACTUALIZAR
        
        PacienteDAO dao = new PacienteDAO();

        boolean actualizado = dao.actualizar(paciente);

        // RESULTADO
        
        if (actualizado) {

            System.out.println("===============================");
            System.out.println("PACIENTE ACTUALIZADO");
            System.out.println("===============================");

        } else {

            System.out.println("===============================");
            System.out.println("ERROR AL ACTUALIZAR");
            System.out.println("===============================");

        }

    }

}