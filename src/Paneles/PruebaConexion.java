package Paneles;



import java.sql.Connection;
import java.sql.SQLException;

public class PruebaConexion {
    public static void main(String[] args) {
        try (Connection con = Conexion.obtener()) {
            System.out.println("Conectado: " + !con.isClosed());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}