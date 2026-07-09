package test;

import dao.EspecialidadDAO;
import modelo.Especialidad;

public class TestInsertarEspecialidadDAO {

    public static void main(String[] args) {

        // CREAR ESPECIALIDAD
        
        Especialidad especialidad = new Especialidad();

        especialidad.setNombreEspecialidad("Neurología");

        especialidad.setDescripcion(
                "Diagnóstico y tratamiento de enfermedades del sistema nervioso.");

        // INSERTAR
        
        EspecialidadDAO dao = new EspecialidadDAO();

        boolean registrado =
                dao.insertar(especialidad);

        // RESULTADO
        
        if (registrado) {

            System.out.println("==================================");

            System.out.println("ESPECIALIDAD REGISTRADA");

            System.out.println("==================================");

        } else {

            System.out.println("==================================");

            System.out.println("NO SE PUDO REGISTRAR");

            System.out.println("==================================");

        }

    }

}