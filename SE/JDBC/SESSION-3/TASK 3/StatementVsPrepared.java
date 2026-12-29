
import java.sql.Connection;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class StatementVsPrepared {

    // Unsafe method using Statement
    static int deactivateUnsafe(String name) throws SQLException {

        Connection con = null;
        Statement st = null;

        try {

            con = GymDb.getConnection();

            st = con.createStatement();

            String sql = "UPDATE members SET status='INACTIVE' "
                    + "WHERE full_name='" + name + "'";

            return st.executeUpdate(sql);

        } finally {

            if (st != null) {
                try {
                    st.close();
                } catch (SQLException e) {
                    System.out.println(e.getMessage());
                }
            }

            if (con != null) {
                try {
                    con.close();
                } catch (SQLException e) {
                    System.out.println(e.getMessage());
                }
            }
        }
    }

    // Safe method using PreparedStatement
    static int deactivateSafe(String name) throws SQLException {

        Connection con = null;
        PreparedStatement ps = null;

        try {

            con = GymDb.getConnection();

            String sql = "UPDATE members SET status='INACTIVE' "
                    + "WHERE full_name=?";

            ps = con.prepareStatement(sql);

            ps.setString(1, name);

            return ps.executeUpdate();

        } finally {

            if (ps != null) {
                try {
                    ps.close();
                } catch (SQLException e) {
                    System.out.println(e.getMessage());
                }
            }

            if (con != null) {
                try {
                    con.close();
                } catch (SQLException e) {
                    System.out.println(e.getMessage());
                }
            }
        }
    }

    public static void main(String[] args) throws SQLException {

        System.out.println("Normal name:");

        System.out.println("Unsafe rows: "
                + deactivateUnsafe("Rahul Patel"));

        System.out.println("Safe rows: "
                + deactivateSafe("Rahul Patel"));

        System.out.println("\nSQL Injection test:");

        System.out.println("Unsafe rows: "
                + deactivateUnsafe("x' OR '1'='1"));

        System.out.println("Safe rows: "
                + deactivateSafe("x' OR '1'='1"));
    }
}
