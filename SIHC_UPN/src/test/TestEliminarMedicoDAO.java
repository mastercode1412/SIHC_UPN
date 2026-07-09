package test;

import dao.MedicoDAO;

public class TestEliminarMedicoDAO {

    public static void main(String[] args) {

        MedicoDAO dao = new MedicoDAO();

        // Cambiar por un ID existente
        boolean eliminado = dao.eliminar(21);

        if (eliminado) {

            System.out.println("==================================");
            System.out.println("MÉDICO ELIMINADO");
            System.out.println("==================================");

        } else {

            System.out.println("==================================");
            System.out.println("NO SE PUDO ELIMINAR");
            System.out.println("==================================");

        }

    }

}