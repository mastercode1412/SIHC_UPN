package test;

import dao.PagoDAO;

public class TestEliminarPagoDAO {

    public static void main(String[] args) {

        PagoDAO dao = new PagoDAO();

        // Debe existir este ID
        boolean eliminado = dao.eliminar(22);

        if (eliminado) {

            System.out.println("==================================");
            System.out.println("PAGO ELIMINADO");
            System.out.println("==================================");

        } else {

            System.out.println("==================================");
            System.out.println("NO SE PUDO ELIMINAR");
            System.out.println("==================================");

        }

    }

}