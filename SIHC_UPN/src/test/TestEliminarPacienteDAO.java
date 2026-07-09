package test;

import dao.PacienteDAO;

public class TestEliminarPacienteDAO {

    public static void main(String[] args) {

        // ID DEL PACIENTE A ELIMINAR
        
        int idPaciente = 21;

        // CREAR DAO
        
        PacienteDAO dao = new PacienteDAO();

        // ELIMINAR PACIENTE
        
        boolean eliminado = dao.eliminar(idPaciente);

        // RESULTADO
        

        if (eliminado) {

            System.out.println("===============================");
            System.out.println("PACIENTE ELIMINADO");
            System.out.println("===============================");

        } else {

            System.out.println("===============================");
            System.out.println("NO SE PUDO ELIMINAR");
            System.out.println("===============================");

        }

    }

}