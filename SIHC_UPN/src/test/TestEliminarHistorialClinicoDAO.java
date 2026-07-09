package test;

import dao.HistorialClinicoDAO;

public class TestEliminarHistorialClinicoDAO {

    public static void main(String[] args) {

        HistorialClinicoDAO dao =
                new HistorialClinicoDAO();

        boolean eliminado =
                dao.eliminar(1);

        System.out.println();

        System.out.println(
                "================================");

        if (eliminado) {

            System.out.println(
                    "ELIMINACIÓN CORRECTA");

        } else {

            System.out.println(
                    "NO SE PUDO ELIMINAR");

        }

        System.out.println(
                "================================");

    }

}