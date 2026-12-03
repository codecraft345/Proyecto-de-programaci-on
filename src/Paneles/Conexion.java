package Paneles;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

final class Conexion {

    private static final String URL = "jdbc:mysql://localhost:3306/supermercado?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String USUARIO = "root";
    private static final String CLAVE = "MiClave123";

    static Connection obtener() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }

    private Conexion() {}
    

}