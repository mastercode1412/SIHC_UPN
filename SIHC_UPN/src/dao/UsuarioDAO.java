package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import conexion.ConexionBD;
import interfaces.CRUD;
import modelo.Usuario;

public class UsuarioDAO implements CRUD<Usuario> {

    // ATRIBUTOS
    
    private Connection conexion;

    // CONSTRUCTOR
    
    public UsuarioDAO() {

    }

  //=========================================
 // INSERTAR USUARIO
 //=========================================

 @Override
 public boolean insertar(Usuario usuario) {

     String sql =
             "INSERT INTO usuario "
           + "(username, password, rol) "
           + "VALUES (?, ?, ?)";

     PreparedStatement ps = null;

     try {

         // Verificar si el usuario ya existe

         if (existeUsuario(usuario.getUsername())) {

             System.out.println("El nombre de usuario ya existe.");

             return false;

         }

         // Obtener conexión

         conexion = ConexionBD.getConexion();

         // Preparar sentencia SQL

         ps = conexion.prepareStatement(sql);

         // Asignar parámetros

         ps.setString(1, usuario.getUsername());

         ps.setString(2, usuario.getPassword());

         ps.setString(3, usuario.getRol());

         // Ejecutar sentencia

         int filas = ps.executeUpdate();

         if (filas > 0) {

             System.out.println("Usuario registrado correctamente.");

             return true;

         }

         return false;

     } catch (SQLException e) {

         System.out.println("Error al insertar usuario.");

         e.printStackTrace();

         return false;

     } finally {

         try {

             if (ps != null) {

                 ps.close();

             }

             ConexionBD.cerrarConexion(conexion);

         } catch (SQLException e) {

             e.printStackTrace();

         }

     }

 }
 
//ACTUALIZAR USUARIO

@Override
public boolean actualizar(Usuario usuario) {

  String sql =
          "UPDATE usuario SET "
        + "username=?, "
        + "password=?, "
        + "rol=? "
        + "WHERE idUsuario=?";

  PreparedStatement ps = null;

  try {

      conexion = ConexionBD.getConexion();

      ps = conexion.prepareStatement(sql);

      ps.setString(1, usuario.getUsername());

      ps.setString(2, usuario.getPassword());

      ps.setString(3, usuario.getRol());

      ps.setInt(4, usuario.getIdUsuario());

      int filas = ps.executeUpdate();

      if (filas > 0) {

          System.out.println("Usuario actualizado correctamente.");

          return true;

      }

      System.out.println("No existe un usuario con ese ID.");

      return false;

  } catch (SQLException e) {

      System.out.println("Error al actualizar usuario.");

      e.printStackTrace();

      return false;

  } finally {

      try {

          if (ps != null) {

              ps.close();

          }

          ConexionBD.cerrarConexion(conexion);

      } catch (SQLException e) {

          e.printStackTrace();

      }

  }

}

//ELIMINAR USUARIO

@Override
public boolean eliminar(int id) {

 String sql =
         "DELETE FROM usuario WHERE idUsuario=?";

 PreparedStatement ps = null;

 try {

     conexion = ConexionBD.getConexion();

     ps = conexion.prepareStatement(sql);

     ps.setInt(1, id);

     int filas = ps.executeUpdate();

     if (filas > 0) {

         System.out.println("Usuario eliminado correctamente.");

         return true;

     }

     System.out.println("No existe un usuario con ese ID.");

     return false;

 } catch (SQLException e) {

     System.out.println("Error al eliminar usuario.");

     e.printStackTrace();

     return false;

 } finally {

     try {

         if (ps != null) {

             ps.close();

         }

         ConexionBD.cerrarConexion(conexion);

     } catch (SQLException e) {

         e.printStackTrace();

     }

 }

}

  // BUSCAR USUARIO
 
 @Override
 public Usuario buscar(int id) {

     String sql =
             "SELECT * FROM usuario WHERE idUsuario=?";

     PreparedStatement ps = null;

     ResultSet rs = null;

     try {

         conexion = ConexionBD.getConexion();

         ps = conexion.prepareStatement(sql);

         ps.setInt(1, id);

         rs = ps.executeQuery();

         if (rs.next()) {

             Usuario usuario = new Usuario();

             usuario.setIdUsuario(
                     rs.getInt("idUsuario"));

             usuario.setUsername(
                     rs.getString("username"));

             usuario.setPassword(
                     rs.getString("password"));

             usuario.setRol(
                     rs.getString("rol"));

             return usuario;

         }

         System.out.println("Usuario no encontrado.");

     } catch (SQLException e) {

         System.out.println("Error al buscar usuario.");

         e.printStackTrace();

     } finally {

         try {

             if (rs != null) {

                 rs.close();

             }

             if (ps != null) {

                 ps.close();

             }

             ConexionBD.cerrarConexion(conexion);

         } catch (SQLException e) {

             e.printStackTrace();

         }

     }

     return null;

 }

//LISTAR USUARIOS

@Override
public List<Usuario> listar() {

	String sql =
	        "SELECT * "
	      + "FROM usuario "
	      + "ORDER BY username";

  PreparedStatement ps = null;

  ResultSet rs = null;

  List<Usuario> listaUsuarios = new ArrayList<>();

  try {

      conexion = ConexionBD.getConexion();

      ps = conexion.prepareStatement(sql);

      rs = ps.executeQuery();

      while (rs.next()) {

          Usuario usuario = new Usuario();

          usuario.setIdUsuario(
                  rs.getInt("idUsuario"));

          usuario.setUsername(
                  rs.getString("username"));

          usuario.setPassword(
                  rs.getString("password"));

          usuario.setRol(
                  rs.getString("rol"));

          listaUsuarios.add(usuario);

      }

  } catch (SQLException e) {

      System.out.println("Error al listar usuarios.");

      e.printStackTrace();

  } finally {

      try {

          if (rs != null) {

              rs.close();

          }

          if (ps != null) {

              ps.close();

          }

          ConexionBD.cerrarConexion(conexion);

      } catch (SQLException e) {

          e.printStackTrace();

      }

  }

  return listaUsuarios;

}
//VALIDAR LOGIN

public Usuario validarLogin(String username, String password) {

 String sql =
         "SELECT * "
       + "FROM usuario "
       + "WHERE username=? "
       + "AND password=?";

 PreparedStatement ps = null;

 ResultSet rs = null;

 try {

     conexion = ConexionBD.getConexion();

     ps = conexion.prepareStatement(sql);

     ps.setString(1, username);

     ps.setString(2, password);

     rs = ps.executeQuery();

     if (rs.next()) {

         Usuario usuario = new Usuario();

         usuario.setIdUsuario(
                 rs.getInt("idUsuario"));

         usuario.setUsername(
                 rs.getString("username"));

         usuario.setPassword(
                 rs.getString("password"));

         usuario.setRol(
                 rs.getString("rol"));

         return usuario;

     }

 } catch (SQLException e) {

     e.printStackTrace();

 } finally {

     try {

         if (rs != null)
             rs.close();

         if (ps != null)
             ps.close();

         ConexionBD.cerrarConexion(conexion);

     } catch (SQLException e) {

         e.printStackTrace();

     }

 }

 return null;

}

//=========================================
//VERIFICAR SI EL USUARIO EXISTE
//=========================================

public boolean existeUsuario(String username) {

 String sql =
         "SELECT COUNT(*) "
       + "FROM usuario "
       + "WHERE username=?";

 PreparedStatement ps = null;

 ResultSet rs = null;

 try {

     conexion = ConexionBD.getConexion();

     ps = conexion.prepareStatement(sql);

     ps.setString(1, username);

     rs = ps.executeQuery();

     if (rs.next()) {

         return rs.getInt(1) > 0;

     }

 } catch (SQLException e) {

     e.printStackTrace();

 } finally {

     try {

         if (rs != null) {

             rs.close();

         }

         if (ps != null) {

             ps.close();

         }

         ConexionBD.cerrarConexion(conexion);

     } catch (SQLException e) {

         e.printStackTrace();

     }

 }

 return false;

}


}