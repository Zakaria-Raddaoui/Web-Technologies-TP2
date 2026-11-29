import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class TestJDBC {

    private static final String URL = "jdbc:mysql://localhost:3306/isimm_lab2";
    private static final String USER = "root";
    private static final String PASS = "";

    public static void main(String[] args) {
        Connection conn = null;
        Statement st = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("Connectee a isimm_lab2\n");

            System.out.println("tous les etudiants");
            st = conn.createStatement();
            rs = st.executeQuery("SELECT * FROM students");
            printResultSet(rs);
            rs.close();

            System.out.println("\n Section GL");
            ps = conn.prepareStatement("SELECT * FROM students WHERE section = ?");
            ps.setString(1, "GL");
            rs = ps.executeQuery();
            printResultSet(rs);
            rs.close();
            ps.close();

            System.out.println("\n INSERT ");
            ps = conn.prepareStatement("INSERT INTO students (name, section, grade) VALUES (?, ?, ?)");
            ps.setString(1, "Nour");
            ps.setString(2, "GL");
            ps.setDouble(3, 13.5);
            System.out.println("Rows affected: " + ps.executeUpdate());
            ps.close();

            System.out.println("\n UPDATE");
            ps = conn.prepareStatement("UPDATE students SET grade = ? WHERE name = ?");
            ps.setDouble(1, 16.0);
            ps.setString(2, "Nour");
            System.out.println("Rows affected: " + ps.executeUpdate());
            ps.close();

            System.out.println("\nTable apres INSERT + UPDATE");
            st.close();
            st = conn.createStatement();
            rs = st.executeQuery("SELECT * FROM students");
            printResultSet(rs);
            rs.close();

            // 4c. DELETE
            System.out.println("\nDELETE");
            ps = conn.prepareStatement("DELETE FROM students WHERE name = ?");
            ps.setString(1, "Nour");
            System.out.println("Rows affected: " + ps.executeUpdate());
            ps.close();

            System.out.println("\ntable final");
            rs = st.executeQuery("SELECT * FROM students");
            printResultSet(rs);

        } catch (ClassNotFoundException e) {
            System.err.println("MySQL driver error: " + e.getMessage());
        } catch (SQLException e) {
            System.err.println("SQL error: " + e.getMessage());
        } finally {
            try {
                if (rs != null)
                    rs.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
            try {
                if (st != null)
                    st.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
            try {
                if (ps != null)
                    ps.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
            try {
                if (conn != null)
                    conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    private static void printResultSet(ResultSet rs) throws SQLException {
        while (rs.next()) {
            int id = rs.getInt("id");
            String name = rs.getString("name");
            String section = rs.getString("section");
            double grade = rs.getDouble("grade");
            System.out.println(id + " | " + name + " | " + section + " | " + grade);
        }
    }
}
