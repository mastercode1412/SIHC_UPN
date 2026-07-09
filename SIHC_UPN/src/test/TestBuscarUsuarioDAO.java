package test;

import dao.UsuarioDAO;
import modelo.Usuario;

public class TestBuscarUsuarioDAO {

    public static void main(String[] args) {

        UsuarioDAO dao = new UsuarioDAO();

        Usuario usuario = dao.buscar(1);

        if (usuario != null) {

            System.out.println("==================================");
            System.out.println("USUARIO ENCONTRADO");
            System.out.println("==================================");

            System.out.println("ID        : " + usuario.getIdUsuario());
            System.out.println("Usuario   : " + usuario.getUsername());
            System.out.println("Password  : " + usuario.getPassword());
            System.out.println("Rol       : " + usuario.getRol());

        } else {

            System.out.println("==================================");
            System.out.println("USUARIO NO ENCONTRADO");
            System.out.println("==================================");

        }

    }

}