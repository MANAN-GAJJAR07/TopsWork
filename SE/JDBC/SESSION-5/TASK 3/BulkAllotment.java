
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BulkAllotment {

    static int getResidentCount() throws SQLException {

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            con = PgDb.getConnection();

            String sql = "SELECT COUNT(*) FROM residents";

            ps = con.prepareStatement(sql);

            rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1);
            }

            return 0;

        } finally {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
            if (con != null) con.close();
        }
    }

    static void insertResidents(boolean addInvalidName) {

        Connection con = null;
        PreparedStatement ps = null;

        try {
            con = PgDb.getConnection();

            con.setAutoCommit(false);

            String sql = "INSERT INTO residents "
                    + "(full_name, home_city, room_no) "
                    + "VALUES (?, ?, ?)";

            ps = con.prepareStatement(sql);

            String[] names = {
                "Amit Shah",
                "Neha Patel",
                "Raj Mehta",
                "Priya Desai",
                "Karan Joshi",
                "Riya Trivedi"
            };

            String[] cities = {
                "Ahmedabad",
                "Surat",
                "Rajkot",
                "Vadodara",
                "Mumbai",
                "Jaipur"
            };

            String[] rooms = {
                "R101", "R102", "R103",
                "R104", "R201", "R202"
            };

            for (int i = 0; i < names.length; i++) {

                ps.setString(1, names[i]);
                ps.setString(2, cities[i]);
                ps.setString(3, rooms[i]);

                ps.addBatch();
            }

            if (addInvalidName) {

                String longName ="ABCDEFGHIJKLMNOPQRSTUVWXYZABCDEFGHIJKLMNOPQRSTUVWXYZABCDEFGHIJKLMN";

                ps.setString(1, longName);
                ps.setString(2, "Delhi");
                ps.setString(3, "R203");

                ps.addBatch();
            }

            int[] results = ps.executeBatch();

            con.commit();

            System.out.println("Batch executed successfully.");
            System.out.println("Results returned: " + results.length);

        } catch (SQLException e) {

            System.out.println("Batch failed: " + e.getMessage());

            if (con != null) {
                try {
                    con.rollback();
                    System.out.println("Transaction rolled back.");
                } catch (SQLException ex) {
                    System.out.println(ex.getMessage());
                }
            }

        } finally {

            try {
                if (ps != null) ps.close();
                if (con != null) con.close();

            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static void main(String[] args) throws SQLException {

        System.out.println("===== FIRST RUN: 6 VALID RESIDENTS =====");

        System.out.println("Before: " + getResidentCount());

        insertResidents(false);

        System.out.println("After: " + getResidentCount());


        System.out.println("\n===== SECOND RUN: INVALID RESIDENT =====");

        System.out.println("Before: " + getResidentCount());

        insertResidents(true);

        System.out.println("After: " + getResidentCount());
    }
}
