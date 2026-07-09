package test;

import java.time.LocalDate;
import java.time.LocalTime;

import dao.CitaDAO;
import modelo.Cita;
import modelo.Medico;
import modelo.Paciente;

public class TestInsertarCitaDAO {

    public static void main(String[] args) {

        // CREAR PACIENTE
        
        Paciente paciente = new Paciente();

        // Debe existir en la tabla paciente
        paciente.setIdPaciente(22);

        // CREAR MÉDICO
        
        Medico medico = new Medico();

        // Debe existir en la tabla medico
        medico.setIdMedico(1);

        // CREAR CITA
        
        Cita cita = new Cita();

        cita.setFecha(
                LocalDate.of(2026, 7, 15));

        cita.setHora(
                LocalTime.of(10, 30));

        cita.setEstado("Programada");

        cita.setPaciente(paciente);

        cita.setMedico(medico);

        // INSERTAR CITA
        
        CitaDAO dao = new CitaDAO();

        boolean registrado = dao.insertar(cita);

        // RESULTADO
        
        if (registrado) {

            System.out.println("==================================");
            System.out.println("CITA REGISTRADA");
            System.out.println("==================================");

        } else {

            System.out.println("==================================");
            System.out.println("NO SE PUDO REGISTRAR");
            System.out.println("==================================");

        }

    }

}