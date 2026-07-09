package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    // DATOS DE CONEXIÓN
    
    private static final String HOST = "127.0.0.1";
    private static final String PUERTO = "3306";
    private static final String BASE_DATOS = "upn_clinica";

    private static final String URL =
            "jdbc:mysql://" + HOST + ":" + PUERTO + "/" + BASE_DATOS
            + "?serverTimezone=America/Lima"
            + "&useSSL=false"
            + "&allowPublicKeyRetrieval=true";

    private static final String USUARIO = "root";

    private static final String PASSWORD = "..Andr0med@2026";

    // CONSTRUCTOR PRIVADO
    
    private ConexionBD() {

    }

    // OBTENER CONEXIÓN
    
    public static Connection getConexion() {

        Connection conexion = null;

        try {

            conexion = DriverManager.getConnection(
                    URL,
                    USUARIO,
                    PASSWORD);

            System.out.println("========================================");
            System.out.println("        CONEXIÓN EXITOSA");
            System.out.println("========================================");
            System.out.println(" Base de Datos : " + BASE_DATOS);
            System.out.println(" Servidor      : " + HOST);
            System.out.println(" Puerto        : " + PUERTO);
            System.out.println(" Usuario       : " + USUARIO);
            System.out.println("========================================");

        } catch (SQLException e) {

            System.err.println("========================================");
            System.err.println(" ERROR AL CONECTAR CON MYSQL");
            System.err.println("========================================");
            System.err.println(" Código  : " + e.getErrorCode());
            System.err.println(" Estado  : " + e.getSQLState());
            System.err.println(" Mensaje : " + e.getMessage());
            System.err.println("========================================");

        }

        return conexion;

    }

    // CERRAR CONEXIÓN
    
    public static void cerrarConexion(Connection conexion) {

        try {

            if (conexion != null && !conexion.isClosed()) {

                conexion.close();

                System.out.println("Conexión cerrada correctamente.");

            }

        } catch (SQLException e) {

            System.err.println("Error al cerrar la conexión.");
            System.err.println(e.getMessage());

        }

    }

}