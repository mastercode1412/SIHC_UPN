package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import conexion.ConexionBD;
import interfaces.CRUD;
import modelo.Cita;
import modelo.Medico;
import modelo.Paciente;

public class CitaDAO implements CRUD<Cita> {

    // ATRIBUTOS
    
    private Connection conexion;

    // CONSTRUCTOR
    
    public CitaDAO() {

    }

 //INSERTAR CITA
 
 @Override
 public boolean insertar(Cita cita) {

     String sql =
             "INSERT INTO cita "
           + "(fecha, hora, estado, idPaciente, idMedico) "
           + "VALUES (?, ?, ?, ?, ?)";

     PreparedStatement ps = null;

     try {

         // Obtener conexión

         conexion = ConexionBD.getConexion();

         // Preparar sentencia SQL

         ps = conexion.prepareStatement(sql);

         // Asignar parámetros

         ps.setDate(
                 1,
                 java.sql.Date.valueOf(
                         cita.getFecha()));

         ps.setTime(
                 2,
                 java.sql.Time.valueOf(
                         cita.getHora()));

         ps.setString(
                 3,
                 cita.getEstado());

         ps.setInt(
                 4,
                 cita.getPaciente().getIdPaciente());

         ps.setInt(
                 5,
                 cita.getMedico().getIdMedico());

         // Ejecutar sentencia

         int filas = ps.executeUpdate();

         if (filas > 0) {

             System.out.println("Cita registrada correctamente.");

             return true;

         }

         return false;

     } catch (SQLException e) {

         System.out.println("Error al insertar cita.");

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

//ACTUALIZAR CITA

@Override
public boolean actualizar(Cita cita) {

  String sql =
          "UPDATE cita SET "
        + "fecha=?, "
        + "hora=?, "
        + "estado=?, "
        + "idPaciente=?, "
        + "idMedico=? "
        + "WHERE idCita=?";

  PreparedStatement ps = null;

  try {

      // Obtener conexión

      conexion = ConexionBD.getConexion();

      // Preparar sentencia SQL

      ps = conexion.prepareStatement(sql);

      // Asignar parámetros

      ps.setDate(
              1,
              java.sql.Date.valueOf(
                      cita.getFecha()));

      ps.setTime(
              2,
              java.sql.Time.valueOf(
                      cita.getHora()));

      ps.setString(
              3,
              cita.getEstado());

      ps.setInt(
              4,
              cita.getPaciente().getIdPaciente());

      ps.setInt(
              5,
              cita.getMedico().getIdMedico());

      ps.setInt(
              6,
              cita.getIdCita());

      // Ejecutar UPDATE

      int filas = ps.executeUpdate();

      if (filas > 0) {

          System.out.println("Cita actualizada correctamente.");

          return true;

      }

      System.out.println("No existe una cita con ese ID.");

      return false;

  } catch (SQLException e) {

      System.out.println("Error al actualizar cita.");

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

//ELIMINAR CITA

@Override
public boolean eliminar(int id) {

 String sql =
         "DELETE FROM cita WHERE idCita=?";

 PreparedStatement ps = null;

 try {

     // Obtener conexión

     conexion = ConexionBD.getConexion();

     // Preparar sentencia SQL

     ps = conexion.prepareStatement(sql);

     // Asignar parámetro

     ps.setInt(1, id);

     // Ejecutar DELETE

     int filas = ps.executeUpdate();

     if (filas > 0) {

         System.out.println("Cita eliminada correctamente.");

         return true;

     }

     System.out.println("No existe una cita con ese ID.");

     return false;

 } catch (SQLException e) {

     System.out.println("Error al eliminar cita.");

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
  
 // BUSCAR CITA
 
 @Override
 public Cita buscar(int id) {

	 String sql =
		        "SELECT c.*, "
		      + "p.nombres AS nombresPaciente, "
		      + "p.apellidos AS apellidosPaciente, "
		      + "m.nombres AS nombresMedico, "
		      + "m.apellidos AS apellidosMedico "
		      + "FROM cita c "
		      + "INNER JOIN paciente p "
		      + "ON c.idPaciente = p.idPaciente "
		      + "INNER JOIN medico m "
		      + "ON c.idMedico = m.idMedico "
		      + "WHERE c.idCita=?";

     PreparedStatement ps = null;

     ResultSet rs = null;

     try {

         // Obtener conexión

         conexion = ConexionBD.getConexion();

         // Preparar sentencia SQL

         ps = conexion.prepareStatement(sql);

         // Asignar parámetro

         ps.setInt(1, id);

         // Ejecutar consulta

         rs = ps.executeQuery();

         if (rs.next()) {

             Cita cita = new Cita();

             cita.setIdCita(
                     rs.getInt("idCita"));

             cita.setFecha(
                     rs.getDate("fecha").toLocalDate());

             cita.setHora(
                     rs.getTime("hora").toLocalTime());

             cita.setEstado(
                     rs.getString("estado"));

             Paciente paciente = new Paciente();

             paciente.setIdPaciente(
                     rs.getInt("idPaciente"));

             paciente.setNombres(
                     rs.getString("nombresPaciente"));

             paciente.setApellidos(
                     rs.getString("apellidosPaciente"));

             cita.setPaciente(paciente);

             Medico medico = new Medico();

             medico.setIdMedico(
                     rs.getInt("idMedico"));

             medico.setNombres(
                     rs.getString("nombresMedico"));

             medico.setApellidos(
                     rs.getString("apellidosMedico"));

             cita.setMedico(medico);

             return cita;

         }

         System.out.println("Cita no encontrada.");

     } catch (SQLException e) {

         System.out.println("Error al buscar cita.");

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

//LISTAR CITAS

@Override
public List<Cita> listar() {

	String sql =
	        "SELECT c.*, "
	      + "p.nombres AS nombresPaciente, "
	      + "p.apellidos AS apellidosPaciente, "
	      + "m.nombres AS nombresMedico, "
	      + "m.apellidos AS apellidosMedico "
	      + "FROM cita c "
	      + "INNER JOIN paciente p "
	      + "ON c.idPaciente = p.idPaciente "
	      + "INNER JOIN medico m "
	      + "ON c.idMedico = m.idMedico";

  PreparedStatement ps = null;

  ResultSet rs = null;

  List<Cita> listaCitas = new ArrayList<>();

  try {

      // Obtener conexión

      conexion = ConexionBD.getConexion();

      // Preparar sentencia

      ps = conexion.prepareStatement(sql);

      // Ejecutar consulta

      rs = ps.executeQuery();

      while (rs.next()) {

          Cita cita = new Cita();

          cita.setIdCita(
                  rs.getInt("idCita"));

          cita.setFecha(
                  rs.getDate("fecha").toLocalDate());

          cita.setHora(
                  rs.getTime("hora").toLocalTime());

          cita.setEstado(
                  rs.getString("estado"));

          Paciente paciente = new Paciente();

          paciente.setIdPaciente(
                  rs.getInt("idPaciente"));

          paciente.setNombres(
                  rs.getString("nombresPaciente"));

          paciente.setApellidos(
                  rs.getString("apellidosPaciente"));

          cita.setPaciente(paciente);

          Medico medico = new Medico();

          medico.setIdMedico(
                  rs.getInt("idMedico"));

          medico.setNombres(
                  rs.getString("nombresMedico"));

          medico.setApellidos(
                  rs.getString("apellidosMedico"));

          cita.setMedico(medico);

          listaCitas.add(cita);

      }

  } catch (SQLException e) {

      System.out.println("Error al listar citas.");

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

  return listaCitas;

}

}