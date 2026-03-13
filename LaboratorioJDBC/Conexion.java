import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private String bd = "BaseDat";
    private String usuario = "root";
    private String password = "1234";
    private String url = "jdbc:mysql://localhost:3306/" + bd + "?useSSL=false&serverTimezone=UTC";
    Connection conn = null;

    public Conexion() {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            conn = DriverManager.getConnection(url, usuario, password);

            if (conn != null) {
                System.out.println("Conexion exitosa");
            }

        } catch (ClassNotFoundException e) {

            System.out.println("Error driver");

        } catch (SQLException e) {

            System.out.println("Error conexion " + e.getMessage());

        }
    }

    public Connection getConnection() {

        return conn;
    }
}