package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.sql.ResultSet;
import java.util.List;

import conexion.ConexionBD;
import interfaces.CRUD;
import modelo.Especialidad;

public class EspecialidadDAO implements CRUD<Especialidad> {

    // ATRIBUTOS
    
    private Connection conexion;

    // CONSTRUCTOR
    
    public EspecialidadDAO() {

    }

    // INSERTAR ESPECIALIDAD
    
    @Override
    public boolean insertar(Especialidad especialidad) {

        String sql =
                "INSERT INTO especialidad "
              + "(nombreEspecialidad, descripcion) "
              + "VALUES (?, ?)";

        PreparedStatement ps = null;

        try {

            // Obtener conexión
            conexion = ConexionBD.getConexion();

            // Preparar sentencia
            ps = conexion.prepareStatement(sql);

            // Asignar parámetros
            ps.setString(
                    1,
                    especialidad.getNombreEspecialidad());

            ps.setString(
                    2,
                    especialidad.getDescripcion());

            // Ejecutar sentencia
            int filas = ps.executeUpdate();

            return filas > 0;

        } catch (SQLException e) {

            System.out.println("Error al insertar especialidad.");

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

    // ACTUALIZAR ESPECIALIDAD
    
    @Override
    public boolean actualizar(Especialidad especialidad) {

        String sql =
                "UPDATE especialidad SET "
              + "nombreEspecialidad=?, "
              + "descripcion=? "
              + "WHERE idEspecialidad=?";

        PreparedStatement ps = null;

        try {

            conexion = ConexionBD.getConexion();

            ps = conexion.prepareStatement(sql);

            ps.setString(
                    1,
                    especialidad.getNombreEspecialidad());

            ps.setString(
                    2,
                    especialidad.getDescripcion());

            ps.setInt(
                    3,
                    especialidad.getIdEspecialidad());

            int filas = ps.executeUpdate();

            if (filas > 0) {

                System.out.println("Especialidad actualizada correctamente.");

                return true;

            }

            System.out.println("No existe una especialidad con ese ID.");

            return false;

        } catch (SQLException e) {

            System.out.println("Error al actualizar especialidad.");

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

    // ELIMINAR ESPECIALIDAD
    
    @Override
    public boolean eliminar(int id) {

        String sql =
                "DELETE FROM especialidad WHERE idEspecialidad=?";

        PreparedStatement ps = null;

        try {

            conexion = ConexionBD.getConexion();

            ps = conexion.prepareStatement(sql);

            ps.setInt(1, id);

            int filas = ps.executeUpdate();

            if (filas > 0) {

                System.out.println("Especialidad eliminada correctamente.");

                return true;

            }

            System.out.println("No existe una especialidad con ese ID.");

            return false;

        } catch (SQLException e) {

            System.out.println("Error al eliminar especialidad.");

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

    // BUSCAR ESPECIALIDAD
    
    @Override
    public Especialidad buscar(int id) {

        String sql =
                "SELECT * FROM especialidad WHERE idEspecialidad=?";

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

                especialidad.setDescripcion(
                        rs.getString("descripcion"));

                return especialidad;

            }

            System.out.println("Especialidad no encontrada.");

        } catch (SQLException e) {

            System.out.println("Error al buscar especialidad.");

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

    // LISTAR ESPECIALIDADES
    
    @Override
    public List<Especialidad> listar() {

        String sql = "SELECT * FROM especialidad";

        PreparedStatement ps = null;

        ResultSet rs = null;

        List<Especialidad> listaEspecialidades =
                new ArrayList<>();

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

                especialidad.setDescripcion(
                        rs.getString("descripcion"));

                listaEspecialidades.add(especialidad);

            }

        } catch (SQLException e) {

            System.out.println("Error al listar especialidades.");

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

        return listaEspecialidades;

    }

}