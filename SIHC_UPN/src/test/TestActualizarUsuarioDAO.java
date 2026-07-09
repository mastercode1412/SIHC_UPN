package test;

import dao.UsuarioDAO;
import modelo.Usuario;

public class TestActualizarUsuarioDAO {

    public static void main(String[] args) {

        // CREAR OBJETO USUARIO
        
        Usuario usuario = new Usuario();

        // Usuario existente en la base de datos
        usuario.setIdUsuario(21);

        // Se mantiene el mismo username
        usuario.setUsername("admin");

        // Se modifica la contraseña
        usuario.setPassword("987654");

        // Se mantiene el rol
        usuario.setRol("Administrador");

        // ACTUALIZAR USUARIO
        
        UsuarioDAO dao = new UsuarioDAO();

        boolean actualizado = dao.actualizar(usuario);

        // RESULTADO
        
        if (actualizado) {

            System.out.println("==================================");
            System.out.println("USUARIO ACTUALIZADO");
            System.out.println("==================================");

        } else {

            System.out.println("==================================");
            System.out.println("NO SE PUDO ACTUALIZAR");
            System.out.println("==================================");

        }

    }

}