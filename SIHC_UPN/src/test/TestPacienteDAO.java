package test;

import java.time.LocalDate;

import dao.PacienteDAO;
import modelo.Paciente;

public class TestPacienteDAO {

    public static void main(String[] args) {

        // CREAR OBJETO PACIENTE
        
        Paciente paciente = new Paciente();

        paciente.setNombres("Juan");
        paciente.setApellidos("Perez");
        paciente.setDni("74589632");
        paciente.setTelefono("987654321");
        paciente.setDireccion("Av. Los Olivos 123");
        paciente.setFechaNacimiento(LocalDate.of(1998, 5, 10));
        paciente.setGenero("Masculino");

        // CREAR DAO
        
        PacienteDAO dao = new PacienteDAO();

        // INSERTAR
        
        boolean resultado = dao.insertar(paciente);

        // MOSTRAR RESULTADO
        
        if (resultado) {

            System.out.println("================================");
            System.out.println("PACIENTE REGISTRADO");
            System.out.println("================================");

        } else {

            System.out.println("================================");
            System.out.println("ERROR AL REGISTRAR PACIENTE");
            System.out.println("================================");

        }

    }

}