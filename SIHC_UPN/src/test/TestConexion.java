package test;

import java.sql.Connection;
import conexion.ConexionBD;

public class TestConexion {

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("   PRUEBA DE CONEXIÓN A MYSQL");
        System.out.println("======================================");

        Connection conexion = ConexionBD.getConexion();

        if (conexion != null) {

            System.out.println();
            System.out.println("✓ La conexión se realizó correctamente.");

            ConexionBD.cerrarConexion(conexion);

        } else {

            System.out.println();
            System.out.println("✗ No fue posible conectar con la base de datos.");

        }

    }

}