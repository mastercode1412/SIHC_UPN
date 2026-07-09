package test;

import dao.EspecialidadDAO;

public class TestEliminarEspecialidadDAO {

    public static void main(String[] args) {

        // ID DE LA ESPECIALIDAD
        
        // Debe existir este ID en la base de datos

        int idEspecialidad = 21;

        // ELIMINAR ESPECIALIDAD
        
        EspecialidadDAO dao = new EspecialidadDAO();

        boolean eliminado = dao.eliminar(idEspecialidad);

        // RESULTADO
        
        if (eliminado) {

            System.out.println("==================================");

            System.out.println("ESPECIALIDAD ELIMINADA");

            System.out.println("==================================");

        } else {

            System.out.println("==================================");

            System.out.println("NO SE PUDO ELIMINAR");

            System.out.println("==================================");

        }

    }

}