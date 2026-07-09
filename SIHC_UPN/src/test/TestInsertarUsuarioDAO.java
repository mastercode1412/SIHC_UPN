package test;

import dao.UsuarioDAO;
import modelo.Usuario;

public class TestInsertarUsuarioDAO {

    public static void main(String[] args) {

        // CREAR USUARIO
        
        Usuario usuario = new Usuario();

        usuario.setUsername("admin");

        usuario.setPassword("123456");

        usuario.setRol("Administrador");

        // INSERTAR USUARIO
        
        UsuarioDAO dao = new UsuarioDAO();

        boolean registrado = dao.insertar(usuario);

        //=========================================
        // RESULTADO
        //=========================================

        if (registrado) {

            System.out.println("==================================");
            System.out.println("USUARIO REGISTRADO");
            System.out.println("==================================");

        } else {

            System.out.println("==================================");
            System.out.println("NO SE PUDO REGISTRAR");
            System.out.println("==================================");

        }

    }

}