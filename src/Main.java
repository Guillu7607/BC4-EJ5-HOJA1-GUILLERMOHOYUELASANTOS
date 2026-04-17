import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Main  {
    public static void main(String[] args) throws SQLException {
        String url ="jdbc:oracle:thin:@localhost:1521:xe";
        String user ="RIBERA";
        String password ="ribera";
        try (Connection conexion = DriverManager.getConnection(url, user, password)) {
            String query = "UPDATE empleado SET salario =? WHERE nombre =?";
            PreparedStatement ps = conexion.prepareStatement(query);
            ps.setDouble(1, 4000.0);
            ps.setString(2, "Victor");
            ps.executeUpdate();
            System.out.println("salario actualizado");
        }
    }
}