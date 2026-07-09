package test;

import dao.CitaDAO;

public class TestEliminarCitaDAO {

    public static void main(String[] args) {

        CitaDAO dao = new CitaDAO();

        // La cita 22 no tiene pagos asociados
        boolean eliminado = dao.eliminar(22);

        if (eliminado) {

            System.out.println("==================================");
            System.out.println("CITA ELIMINADA");
            System.out.println("==================================");

        } else {

            System.out.println("==================================");
            System.out.println("NO SE PUDO ELIMINAR");
            System.out.println("==================================");

        }

    }

}