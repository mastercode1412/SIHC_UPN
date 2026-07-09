package test;

import dao.UsuarioDAO;

public class TestEliminarUsuarioDAO {

    public static void main(String[] args) {

        UsuarioDAO dao = new UsuarioDAO();

        // Cambiar por un ID existente
        boolean eliminado = dao.eliminar(2);

        if (eliminado) {

            System.out.println("==================================");
            System.out.println("USUARIO ELIMINADO");
            System.out.println("==================================");

        } else {

            System.out.println("==================================");
            System.out.println("NO SE PUDO ELIMINAR");
            System.out.println("==================================");

        }

    }

}