package Modelo;
import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionBD {

    public static Connection conectar() {

        try {

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Escuela",
                    "root",
                    "");

            System.out.println("Conexión exitosa");

            return con;

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

            return null;
        }
    }
}