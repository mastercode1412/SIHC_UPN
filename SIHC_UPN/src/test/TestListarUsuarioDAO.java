package test;

import java.util.List;

import dao.UsuarioDAO;
import modelo.Usuario;

public class TestListarUsuarioDAO {

    public static void main(String[] args) {

        UsuarioDAO dao = new UsuarioDAO();

        List<Usuario> lista = dao.listar();

        System.out.println("====================================");
        System.out.println("LISTA DE USUARIOS");
        System.out.println("====================================");

        for (Usuario usuario : lista) {

            System.out.println("ID        : " + usuario.getIdUsuario());
            System.out.println("Usuario   : " + usuario.getUsername());
            System.out.println("Password  : " + usuario.getPassword());
            System.out.println("Rol       : " + usuario.getRol());

            System.out.println("------------------------------------");

        }

    }

}