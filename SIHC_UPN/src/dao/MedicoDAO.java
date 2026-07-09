package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import conexion.ConexionBD;
import interfaces.CRUD;
import modelo.Especialidad;
import modelo.Medico;

public class MedicoDAO implements CRUD<Medico> {

    // ATRIBUTOS
    
    private Connection conexion;

    // CONSTRUCTOR
    
    public MedicoDAO() {

    }

  // INSERTAR MÉDICO
 
 @Override
 public boolean insertar(Medico medico) {

     String sql =
             "INSERT INTO medico "
           + "(nombres, apellidos, colegiatura, idEspecialidad) "
           + "VALUES (?, ?, ?, ?)";

     PreparedStatement ps = null;

     try {

         // Obtener conexión

         conexion = ConexionBD.getConexion();

         // Preparar sentencia SQL

         ps = conexion.prepareStatement(sql);

         // Asignar parámetros

         ps.setString(1, medico.getNombres());

         ps.setString(2, medico.getApellidos());

         ps.setString(3, medico.getColegiatura());

         ps.setInt(
                 4,
                 medico.getEspecialidad().getIdEspecialidad());

         // Ejecutar sentencia

         int filas = ps.executeUpdate();

         // Verificar resultado

         if (filas > 0) {

             System.out.println("Médico registrado correctamente.");

             return true;

         }

         return false;

     } catch (SQLException e) {

         System.out.println("Error al insertar médico.");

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

//ACTUALIZAR MÉDICO

@Override
public boolean actualizar(Medico medico) {

  String sql =
          "UPDATE medico SET "
        + "nombres=?, "
        + "apellidos=?, "
        + "colegiatura=?, "
        + "idEspecialidad=? "
        + "WHERE idMedico=?";

  PreparedStatement ps = null;

  try {

      conexion = ConexionBD.getConexion();

      ps = conexion.prepareStatement(sql);

      ps.setString(1, medico.getNombres());

      ps.setString(2, medico.getApellidos());

      ps.setString(3, medico.getColegiatura());

      ps.setInt(
              4,
              medico.getEspecialidad().getIdEspecialidad());

      ps.setInt(5, medico.getIdMedico());

      int filas = ps.executeUpdate();

      if (filas > 0) {

          System.out.println("Médico actualizado correctamente.");

          return true;

      }

      System.out.println("No existe un médico con ese ID.");

      return false;

  } catch (SQLException e) {

      System.out.println("Error al actualizar médico.");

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

//=========================================
//BUSCAR MÉDICO
//=========================================

@Override
public Medico buscar(int id) {

 String sql =
         "SELECT m.*, e.nombreEspecialidad "
       + "FROM medico m "
       + "INNER JOIN especialidad e "
       + "ON m.idEspecialidad = e.idEspecialidad "
       + "WHERE m.idMedico=?";

 PreparedStatement ps = null;

 ResultSet rs = null;

 try {

     conexion = ConexionBD.getConexion();

     ps = conexion.prepareStatement(sql);

     ps.setInt(1, id);

     rs = ps.executeQuery();

     if (rs.next()) {

         Especialidad especialidad = new Especialidad();

         especialidad.setIdEspecialidad(
                 rs.getInt("idEspecialidad"));

         especialidad.setNombreEspecialidad(
                 rs.getString("nombreEspecialidad"));

         Medico medico = new Medico();

         medico.setIdMedico(
                 rs.getInt("idMedico"));

         medico.setNombres(
                 rs.getString("nombres"));

         medico.setApellidos(
                 rs.getString("apellidos"));

         medico.setColegiatura(
                 rs.getString("colegiatura"));

         medico.setEspecialidad(especialidad);

         return medico;

     }

     System.out.println("Médico no encontrado.");

 } catch (SQLException e) {

     System.out.println("Error al buscar médico.");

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

//=========================================
//LISTAR MÉDICOS
//=========================================

@Override
public List<Medico> listar() {

 String sql =
         "SELECT m.*, e.nombreEspecialidad "
       + "FROM medico m "
       + "INNER JOIN especialidad e "
       + "ON m.idEspecialidad = e.idEspecialidad "
       + "ORDER BY m.idMedico";

 PreparedStatement ps = null;

 ResultSet rs = null;

 List<Medico> listaMedicos = new ArrayList<>();

 try {

     conexion = ConexionBD.getConexion();

     ps = conexion.prepareStatement(sql);

     rs = ps.executeQuery();

     while (rs.next()) {

         Especialidad especialidad = new Especialidad();

         especialidad.setIdEspecialidad(
                 rs.getInt("idEspecialidad"));

         especialidad.setNombreEspecialidad(
                 rs.getString("nombreEspecialidad"));

         Medico medico = new Medico();

         medico.setIdMedico(
                 rs.getInt("idMedico"));

         medico.setNombres(
                 rs.getString("nombres"));

         medico.setApellidos(
                 rs.getString("apellidos"));

         medico.setColegiatura(
                 rs.getString("colegiatura"));

         medico.setEspecialidad(especialidad);

         listaMedicos.add(medico);

     }

 } catch (SQLException e) {

     System.out.println("Error al listar médicos.");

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

 return listaMedicos;

}
    
//ELIMINAR MÉDICO

@Override
public boolean eliminar(int id) {

 String sql =
         "DELETE FROM medico WHERE idMedico=?";

 PreparedStatement ps = null;

 try {

     conexion = ConexionBD.getConexion();

     ps = conexion.prepareStatement(sql);

     ps.setInt(1, id);

     int filas = ps.executeUpdate();

     if (filas > 0) {

         System.out.println("Médico eliminado correctamente.");

         return true;

     }

     System.out.println("No existe un médico con ese ID.");

     return false;

 } catch (SQLException e) {

     System.out.println("Error al eliminar médico.");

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

}