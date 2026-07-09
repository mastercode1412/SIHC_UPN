package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import conexion.ConexionBD;
import interfaces.CRUD;
import modelo.Paciente;


public class PacienteDAO implements CRUD<Paciente> {

    // ATRIBUTOS
    
    private Connection conexion;

    // CONSTRUCTOR
    
    public PacienteDAO() {

    }

    // INSERTAR PACIENTE
    
    @Override
    public boolean insertar(Paciente paciente) {

        String sql =
                "INSERT INTO paciente "
              + "(nombres, apellidos, dni, telefono, direccion, fechaNacimiento, genero) "
              + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        PreparedStatement ps = null;

        try {

            // Obtener conexión
            conexion = ConexionBD.getConexion();

            // Preparar sentencia SQL
            ps = conexion.prepareStatement(sql);

            // Asignar parámetros
            ps.setString(1, paciente.getNombres());
            ps.setString(2, paciente.getApellidos());
            ps.setString(3, paciente.getDni());
            ps.setString(4, paciente.getTelefono());
            ps.setString(5, paciente.getDireccion());

            ps.setDate(6,
                    java.sql.Date.valueOf(
                            paciente.getFechaNacimiento()));

            ps.setString(7, paciente.getGenero());

            // Ejecutar sentencia
            int filas = ps.executeUpdate();

            // Verificar resultado
            return filas > 0;

        } catch (SQLException e) {

            System.out.println("Error al insertar paciente.");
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

    // ACTUALIZAR PACIENTE
   
    @Override
    public boolean actualizar(Paciente paciente) {

        String sql =
                "UPDATE paciente SET "
              + "nombres=?, "
              + "apellidos=?, "
              + "dni=?, "
              + "telefono=?, "
              + "direccion=?, "
              + "fechaNacimiento=?, "
              + "genero=? "
              + "WHERE idPaciente=?";

        PreparedStatement ps = null;

        try {

            conexion = ConexionBD.getConexion();

            ps = conexion.prepareStatement(sql);

            ps.setString(1, paciente.getNombres());
            ps.setString(2, paciente.getApellidos());
            ps.setString(3, paciente.getDni());
            ps.setString(4, paciente.getTelefono());
            ps.setString(5, paciente.getDireccion());

            ps.setDate(
                    6,
                    java.sql.Date.valueOf(
                            paciente.getFechaNacimiento()));

            ps.setString(7, paciente.getGenero());

            ps.setInt(8, paciente.getIdPaciente());

            int filas = ps.executeUpdate();

            if (filas > 0) {

                System.out.println("Paciente actualizado correctamente.");

                return true;

            }

            System.out.println("No existe un paciente con ese ID.");

            return false;

        } catch (SQLException e) {

            System.out.println("Error al actualizar paciente.");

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

    // ELIMINAR PACIENTE
  
 @Override
 public boolean eliminar(int id) {

     String sql =
             "DELETE FROM paciente WHERE idPaciente=?";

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

             System.out.println("Paciente eliminado correctamente.");

             return true;

         }

         System.out.println("No existe un paciente con ese ID.");

         return false;

     } catch (SQLException e) {

         System.out.println("Error al eliminar paciente.");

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

    // BUSCAR PACIENTE

 @Override
 public Paciente buscar(int id) {

     String sql =
             "SELECT * FROM paciente WHERE idPaciente=?";

     PreparedStatement ps = null;

     ResultSet rs = null;

     try {

         conexion = ConexionBD.getConexion();

         ps = conexion.prepareStatement(sql);

         ps.setInt(1, id);

         rs = ps.executeQuery();

         if (rs.next()) {

             Paciente paciente = new Paciente();

             paciente.setIdPaciente(
                     rs.getInt("idPaciente"));

             paciente.setNombres(
                     rs.getString("nombres"));

             paciente.setApellidos(
                     rs.getString("apellidos"));

             paciente.setDni(
                     rs.getString("dni"));

             paciente.setTelefono(
                     rs.getString("telefono"));

             paciente.setDireccion(
                     rs.getString("direccion"));

             if (rs.getDate("fechaNacimiento") != null) {

                 paciente.setFechaNacimiento(
                         rs.getDate("fechaNacimiento").toLocalDate());

             }

             paciente.setGenero(
                     rs.getString("genero"));

             return paciente;

         }

         System.out.println("Paciente no encontrado.");

     } catch (SQLException e) {

         System.out.println("Error al buscar paciente.");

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

//LISTAR PACIENTES

@Override
public List<Paciente> listar() {

  String sql = "SELECT * FROM paciente";

  PreparedStatement ps = null;

  ResultSet rs = null;

  List<Paciente> listaPacientes = new ArrayList<>();

  try {

      // Obtener conexión
      conexion = ConexionBD.getConexion();

      // Preparar sentencia
      ps = conexion.prepareStatement(sql);

      // Ejecutar consulta
      rs = ps.executeQuery();

      while (rs.next()) {

          Paciente paciente = new Paciente();

          paciente.setIdPaciente(
                  rs.getInt("idPaciente"));

          paciente.setNombres(
                  rs.getString("nombres"));

          paciente.setApellidos(
                  rs.getString("apellidos"));

          paciente.setDni(
                  rs.getString("dni"));

          paciente.setTelefono(
                  rs.getString("telefono"));

          paciente.setDireccion(
                  rs.getString("direccion"));

          if (rs.getDate("fechaNacimiento") != null) {

              paciente.setFechaNacimiento(
                      rs.getDate("fechaNacimiento").toLocalDate());

          }

          paciente.setGenero(
                  rs.getString("genero"));

          listaPacientes.add(paciente);

      }

  } catch (SQLException e) {

      System.out.println("Error al listar pacientes.");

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

  return listaPacientes;

  }

}