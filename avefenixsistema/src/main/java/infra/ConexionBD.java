package infra;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    private static Connection con;

    public static Connection getConexion() throws SQLException {
        if (con == null || con.isClosed()) {
            String url  = "jdbc:mysql://localhost:3306/avefenix?useSSL=false&serverTimezone=UTC";
            String user = "root";
            String pass = "";
            con = DriverManager.getConnection(url, user, pass);
        }
        return con;
    }
}
