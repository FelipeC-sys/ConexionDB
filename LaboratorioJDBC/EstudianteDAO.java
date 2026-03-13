import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class EstudianteDAO {

    Conexion conexion = new Conexion();
    Connection conn;
    PreparedStatement ps;

    public String registrar(EstudianteVO est) {

        String sql = "INSERT INTO estudiante VALUES(?,?,?)";

        try {

            conn = conexion.getConnection();
            ps = conn.prepareStatement(sql);

            ps.setString(1, est.getDocumento());
            ps.setString(2, est.getNombre());
            ps.setInt(3, est.getNota());

            ps.executeUpdate();

            return "ok";

        } catch (SQLException e) {

            return "error";
        }
    }
}