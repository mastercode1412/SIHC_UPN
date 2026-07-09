package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

import conexion.ConexionBD;
import interfaces.CRUD;
import java.sql.ResultSet;
import java.util.ArrayList;
import modelo.Cita;
import modelo.Pago;

public class PagoDAO implements CRUD<Pago> {

    // ATRIBUTOS
    
    private Connection conexion;

    // CONSTRUCTOR
    
    public PagoDAO() {

    }

  // INSERTAR PAGO
 
 @Override
 public boolean insertar(Pago pago) {

     String sql =
             "INSERT INTO pago "
           + "(monto, fechaPago, metodoPago, idCita) "
           + "VALUES (?, ?, ?, ?)";

     PreparedStatement ps = null;

     try {

         // Obtener conexión

         conexion = ConexionBD.getConexion();

         // Preparar sentencia SQL

         ps = conexion.prepareStatement(sql);

         // Asignar parámetros

         ps.setDouble(
                 1,
                 pago.getMonto());

         ps.setDate(
                 2,
                 java.sql.Date.valueOf(
                         pago.getFechaPago()));

         ps.setString(
                 3,
                 pago.getMetodoPago());

         ps.setInt(
                 4,
                 pago.getCita().getIdCita());

         // Ejecutar INSERT

         int filas = ps.executeUpdate();

         if (filas > 0) {

             System.out.println("Pago registrado correctamente.");

             return true;

         }

         return false;

     } catch (SQLException e) {

         System.out.println("Error al insertar pago.");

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

//ACTUALIZAR PAGO

@Override
public boolean actualizar(Pago pago) {

  String sql =
          "UPDATE pago SET "
        + "monto=?, "
        + "fechaPago=?, "
        + "metodoPago=?, "
        + "idCita=? "
        + "WHERE idPago=?";

  PreparedStatement ps = null;

  try {

      // Obtener conexión

      conexion = ConexionBD.getConexion();

      // Preparar sentencia SQL

      ps = conexion.prepareStatement(sql);

      // Asignar parámetros

      ps.setDouble(
              1,
              pago.getMonto());

      ps.setDate(
              2,
              java.sql.Date.valueOf(
                      pago.getFechaPago()));

      ps.setString(
              3,
              pago.getMetodoPago());

      ps.setInt(
              4,
              pago.getCita().getIdCita());

      ps.setInt(
              5,
              pago.getIdPago());

      // Ejecutar UPDATE

      int filas = ps.executeUpdate();

      if (filas > 0) {

          System.out.println("Pago actualizado correctamente.");

          return true;

      }

      System.out.println("No existe un pago con ese ID.");

      return false;

  } catch (SQLException e) {

      System.out.println("Error al actualizar pago.");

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

//ELIMINAR PAGO

@Override
public boolean eliminar(int id) {

 String sql =
         "DELETE FROM pago WHERE idPago=?";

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

         System.out.println("Pago eliminado correctamente.");

         return true;

     }

     System.out.println("No existe un pago con ese ID.");

     return false;

 } catch (SQLException e) {

     System.out.println("Error al eliminar pago.");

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

 
 // BUSCAR PAGO
 
 @Override
 public Pago buscar(int id) {

	 String sql =
		        "SELECT p.*, "
		      + "c.fecha, "
		      + "c.hora "
		      + "FROM pago p "
		      + "INNER JOIN cita c "
		      + "ON p.idCita = c.idCita "
		      + "WHERE p.idPago=?";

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

             Pago pago = new Pago();

             pago.setIdPago(
                     rs.getInt("idPago"));

             pago.setMonto(
                     rs.getDouble("monto"));

             pago.setFechaPago(
                     rs.getDate("fechaPago").toLocalDate());

             pago.setMetodoPago(
                     rs.getString("metodoPago"));

             Cita cita = new Cita();

             cita.setIdCita(
                     rs.getInt("idCita"));

             cita.setFecha(
                     rs.getDate("fecha").toLocalDate());

             cita.setHora(
                     rs.getTime("hora").toLocalTime());

             pago.setCita(cita);

             return pago;

         }

         System.out.println("Pago no encontrado.");

     } catch (SQLException e) {

         System.out.println("Error al buscar pago.");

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

//LISTAR PAGOS

@Override
public List<Pago> listar() {

	String sql =
	        "SELECT p.*, "
	      + "c.fecha, "
	      + "c.hora "
	      + "FROM pago p "
	      + "INNER JOIN cita c "
	      + "ON p.idCita = c.idCita "
	      + "ORDER BY p.idPago";

  PreparedStatement ps = null;

  ResultSet rs = null;

  List<Pago> listaPagos = new ArrayList<>();

  try {

      // Obtener conexión

      conexion = ConexionBD.getConexion();

      // Preparar sentencia SQL

      ps = conexion.prepareStatement(sql);

      // Ejecutar consulta

      rs = ps.executeQuery();

      while (rs.next()) {

          Pago pago = new Pago();

          pago.setIdPago(
                  rs.getInt("idPago"));

          pago.setMonto(
                  rs.getDouble("monto"));

          pago.setFechaPago(
                  rs.getDate("fechaPago").toLocalDate());

          pago.setMetodoPago(
                  rs.getString("metodoPago"));

          Cita cita = new Cita();

          cita.setIdCita(
                  rs.getInt("idCita"));

          cita.setFecha(
                  rs.getDate("fecha").toLocalDate());

          cita.setHora(
                  rs.getTime("hora").toLocalTime());

          pago.setCita(cita);

          listaPagos.add(pago);

      }

  } catch (SQLException e) {

      System.out.println("Error al listar pagos.");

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

  return listaPagos;

}

}