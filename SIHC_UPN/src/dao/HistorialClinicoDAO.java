package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import conexion.ConexionBD;
import interfaces.CRUD;
import modelo.HistorialClinico;
import modelo.Paciente;

public class HistorialClinicoDAO implements CRUD<HistorialClinico> {

    // ATRIBUTOS

    private Connection conexion;

    // CONSTRUCTOR

    public HistorialClinicoDAO() {

    }

    // INSERTAR HISTORIAL CLÍNICO

    @Override
    public boolean insertar(HistorialClinico historial) {

        String sql =
                "INSERT INTO historial_clinico "
              + "(diagnostico, tratamiento, observaciones, idPaciente) "
              + "VALUES (?, ?, ?, ?)";

        PreparedStatement ps = null;

        try {

            // Obtener conexión

            conexion = ConexionBD.getConexion();

            // Preparar sentencia SQL

            ps = conexion.prepareStatement(sql);

            // Asignar parámetros

            ps.setString(
                    1,
                    historial.getDiagnostico());

            ps.setString(
                    2,
                    historial.getTratamiento());

            ps.setString(
                    3,
                    historial.getObservaciones());

            ps.setInt(
                    4,
                    historial.getPaciente().getIdPaciente());

            // Ejecutar sentencia

            int filas = ps.executeUpdate();

            if (filas > 0) {

                System.out.println(
                        "Historial clínico registrado correctamente.");

                return true;

            }

            return false;

        } catch (SQLException e) {

            System.out.println(
                    "Error al insertar historial clínico.");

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

    // ACTUALIZAR HISTORIAL CLÍNICO

    @Override
    public boolean actualizar(HistorialClinico historial) {

        String sql =
                "UPDATE historial_clinico SET "
              + "diagnostico=?, "
              + "tratamiento=?, "
              + "observaciones=?, "
              + "idPaciente=? "
              + "WHERE idHistorial=?";

        PreparedStatement ps = null;

        try {

            // Obtener conexión

            conexion = ConexionBD.getConexion();

            // Preparar sentencia SQL

            ps = conexion.prepareStatement(sql);

            // Asignar parámetros

            ps.setString(
                    1,
                    historial.getDiagnostico());

            ps.setString(
                    2,
                    historial.getTratamiento());

            ps.setString(
                    3,
                    historial.getObservaciones());

            ps.setInt(
                    4,
                    historial.getPaciente().getIdPaciente());

            ps.setInt(
                    5,
                    historial.getIdHistorial());

            // Ejecutar UPDATE

            int filas = ps.executeUpdate();

            if (filas > 0) {

                System.out.println(
                        "Historial clínico actualizado correctamente.");

                return true;

            }

            System.out.println(
                    "No existe un historial clínico con ese ID.");

            return false;

        } catch (SQLException e) {

            System.out.println(
                    "Error al actualizar historial clínico.");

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
        
        // ELIMINAR HISTORIAL CLÍNICO

        @Override
        public boolean eliminar(int id) {

            String sql =
                    "DELETE FROM historial_clinico WHERE idHistorial=?";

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

                    System.out.println("Historial clínico eliminado correctamente.");

                    return true;

                }

                System.out.println("No existe un historial clínico con ese ID.");

                return false;

            } catch (SQLException e) {

                System.out.println("Error al eliminar historial clínico.");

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

        // BUSCAR HISTORIAL CLÍNICO

        @Override
        public HistorialClinico buscar(int id) {

            String sql =
                    "SELECT h.*, "
                  + "p.nombres, "
                  + "p.apellidos "
                  + "FROM historial_clinico h "
                  + "INNER JOIN paciente p "
                  + "ON h.idPaciente = p.idPaciente "
                  + "WHERE h.idHistorial=?";

            PreparedStatement ps = null;

            ResultSet rs = null;

            try {

                conexion = ConexionBD.getConexion();

                ps = conexion.prepareStatement(sql);

                ps.setInt(1, id);

                rs = ps.executeQuery();

                if (rs.next()) {

                    HistorialClinico historial = new HistorialClinico();

                    historial.setIdHistorial(
                            rs.getInt("idHistorial"));

                    historial.setDiagnostico(
                            rs.getString("diagnostico"));

                    historial.setTratamiento(
                            rs.getString("tratamiento"));

                    historial.setObservaciones(
                            rs.getString("observaciones"));

                    Paciente paciente = new Paciente();

                    paciente.setIdPaciente(
                            rs.getInt("idPaciente"));

                    paciente.setNombres(
                            rs.getString("nombres"));

                    paciente.setApellidos(
                            rs.getString("apellidos"));

                    historial.setPaciente(paciente);

                    return historial;

                }

                System.out.println("Historial clínico no encontrado.");

            } catch (SQLException e) {

                System.out.println("Error al buscar historial clínico.");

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

        // LISTAR HISTORIALES CLÍNICOS

        @Override
        public List<HistorialClinico> listar() {

            String sql =
                    "SELECT h.*, "
                  + "p.nombres, "
                  + "p.apellidos "
                  + "FROM historial_clinico h "
                  + "INNER JOIN paciente p "
                  + "ON h.idPaciente = p.idPaciente "
                  + "ORDER BY h.idHistorial";

            PreparedStatement ps = null;

            ResultSet rs = null;

            List<HistorialClinico> listaHistoriales = new ArrayList<>();

            try {

                conexion = ConexionBD.getConexion();

                ps = conexion.prepareStatement(sql);

                rs = ps.executeQuery();

                while (rs.next()) {

                    HistorialClinico historial = new HistorialClinico();

                    historial.setIdHistorial(
                            rs.getInt("idHistorial"));

                    historial.setDiagnostico(
                            rs.getString("diagnostico"));

                    historial.setTratamiento(
                            rs.getString("tratamiento"));

                    historial.setObservaciones(
                            rs.getString("observaciones"));

                    Paciente paciente = new Paciente();

                    paciente.setIdPaciente(
                            rs.getInt("idPaciente"));

                    paciente.setNombres(
                            rs.getString("nombres"));

                    paciente.setApellidos(
                            rs.getString("apellidos"));

                    historial.setPaciente(paciente);

                    listaHistoriales.add(historial);

                }

            } catch (SQLException e) {

                System.out.println("Error al listar historiales clínicos.");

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

            return listaHistoriales;

        }

    }
