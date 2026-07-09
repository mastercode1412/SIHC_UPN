package test;

import dao.MedicoDAO;
import modelo.Especialidad;
import modelo.Medico;

public class TestActualizarMedicoDAO {

    public static void main(String[] args) {

        Especialidad especialidad = new Especialidad();

        especialidad.setIdEspecialidad(1);

        Medico medico = new Medico();

        // Debe existir este ID en la tabla
        medico.setIdMedico(21);

        medico.setNombres("Carlos Alberto");

        medico.setApellidos("Ramirez Soto");

        medico.setColegiatura("CMP999999");

        medico.setEspecialidad(especialidad);

        MedicoDAO dao = new MedicoDAO();

        boolean actualizado = dao.actualizar(medico);

        if (actualizado) {

            System.out.println("==================================");
            System.out.println("MÉDICO ACTUALIZADO");
            System.out.println("==================================");

        } else {

            System.out.println("==================================");
            System.out.println("NO SE PUDO ACTUALIZAR");
            System.out.println("==================================");

        }

    }

}