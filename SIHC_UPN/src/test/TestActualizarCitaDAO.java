package test;

import java.time.LocalDate;
import java.time.LocalTime;

import dao.CitaDAO;
import modelo.Cita;
import modelo.Medico;
import modelo.Paciente;

public class TestActualizarCitaDAO {

    public static void main(String[] args) {

        // CREAR PACIENTE
        
        Paciente paciente = new Paciente();

        paciente.setIdPaciente(22);

        // CREAR MÉDICO
        
        Medico medico = new Medico();

        medico.setIdMedico(1);

        // CREAR CITA
        
        Cita cita = new Cita();

        // Debe existir este ID
        cita.setIdCita(1);

        cita.setFecha(
                LocalDate.of(2026, 7, 20));

        cita.setHora(
                LocalTime.of(15, 0));

        cita.setEstado("REPROGRAMADA");

        cita.setPaciente(paciente);

        cita.setMedico(medico);

        // ACTUALIZAR CITA
        
        CitaDAO dao = new CitaDAO();

        boolean actualizado = dao.actualizar(cita);

        // RESULTADO
        
        if (actualizado) {

            System.out.println("==================================");
            System.out.println("CITA ACTUALIZADA");
            System.out.println("==================================");

        } else {

            System.out.println("==================================");
            System.out.println("NO SE PUDO ACTUALIZAR");
            System.out.println("==================================");

        }

    }

}