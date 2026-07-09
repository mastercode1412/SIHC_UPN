package test;

import dao.EspecialidadDAO;
import modelo.Especialidad;

public class TestBuscarEspecialidadDAO {

    public static void main(String[] args) {

        // ID A BUSCAR
        
        int idEspecialidad = 1;

        // BUSCAR ESPECIALIDAD
        
        EspecialidadDAO dao = new EspecialidadDAO();

        Especialidad especialidad =
                dao.buscar(idEspecialidad);

        // RESULTADO
        
        if (especialidad != null) {

            System.out.println("==================================");
            System.out.println("ESPECIALIDAD ENCONTRADA");
            System.out.println("==================================");

            System.out.println("ID              : "
                    + especialidad.getIdEspecialidad());

            System.out.println("Nombre          : "
                    + especialidad.getNombreEspecialidad());

            System.out.println("Descripción     : "
                    + especialidad.getDescripcion());

        } else {

            System.out.println("==================================");
            System.out.println("ESPECIALIDAD NO ENCONTRADA");
            System.out.println("==================================");

        }

    }

}