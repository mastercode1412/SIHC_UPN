package test;

import dao.EspecialidadDAO;
import modelo.Especialidad;

public class TestActualizarEspecialidadDAO {

    public static void main(String[] args) {

        // CREAR ESPECIALIDAD
        
        Especialidad especialidad = new Especialidad();

        // Debe existir este ID en la BD

        especialidad.setIdEspecialidad(1);

        especialidad.setNombreEspecialidad("Cardiología Clínica");

        especialidad.setDescripcion(
                "Diagnóstico, tratamiento y prevención de enfermedades cardiovasculares.");

        // ACTUALIZAR
        
        EspecialidadDAO dao = new EspecialidadDAO();

        boolean actualizado =
                dao.actualizar(especialidad);

        // RESULTADO
        
        if (actualizado) {

            System.out.println("==================================");

            System.out.println("ESPECIALIDAD ACTUALIZADA");

            System.out.println("==================================");

        } else {

            System.out.println("==================================");

            System.out.println("NO SE PUDO ACTUALIZAR");

            System.out.println("==================================");

        }

    }

}