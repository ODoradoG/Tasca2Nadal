package dam.uf2.acces;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public final class App {
    private App() {
    }

    public static void main(String[] args) {
        String url = "jdbc:postgresql://localhost:5433/sports";
        String user = "postgres";
        String password = "1234";
        String query = "SELECT d.COD, dp.nombre AS deportista, d.nombre AS deporte FROM DEPORTES d LEFT JOIN DEPORTISTAS dp ON d.COD = dp.COD_Deporte";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                String deportista = rs.getString("deportista");
                String deporte = rs.getString("deporte");
                System.out.printf("Deportista: %s, Deporte: %s%n", deportista, deporte);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
