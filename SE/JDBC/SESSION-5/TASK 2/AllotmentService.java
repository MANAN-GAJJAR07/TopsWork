
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AllotmentService {

    static boolean allotRoom(String fullName,String homeCity, String roomNo) {

        Connection con = null;
        PreparedStatement ps = null;

        try {

            con = PgDb.getConnection();

            con.setAutoCommit(false);

            String updateSql ="UPDATE rooms SET occupied = occupied + 1 WHERE room_no = ? AND occupied < capacity";

            ps = con.prepareStatement(updateSql);

            ps.setString(1, roomNo);

            int updated = ps.executeUpdate();

            ps.close();
            ps = null;

            if (updated == 0) {

                con.rollback();

                System.out.println("Room " + roomNo + " is not available.");

                return false;
            }

            String insertSql =
                    "INSERT INTO residents (full_name, home_city, room_no)VALUES (?, ?, ?)";

            ps = con.prepareStatement(insertSql);

            ps.setString(1, fullName);
            ps.setString(2, homeCity);
            ps.setString(3, roomNo);

            ps.executeUpdate();

            con.commit();

            System.out.println(fullName+ " allotted to room " + roomNo);

            return true;

        } catch (SQLException e) {

            System.out.println("Allotment failed: "+ e.getMessage());

            if (con != null) {
                try {
                    con.rollback();
                    System.out.println("Transaction rolled back.");
                } catch (SQLException ex) {
                    System.out.println(ex.getMessage());
                }
            }

            return false;

        } finally {

            try {
                if (ps != null) {
                    ps.close();
                }

                if (con != null) {
                    con.close();
                }

            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    static void showRoomStatus(String roomNo) throws SQLException {

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {

            con = PgDb.getConnection();

            String sql ="SELECT occupied, capacity FROM rooms WHERE room_no = ?";

            ps = con.prepareStatement(sql);
            ps.setString(1, roomNo);

            rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Room " + roomNo + " occupancy: " + rs.getInt("occupied") + "/"+ rs.getInt("capacity"));
            }

        } finally {

            if (rs != null) {
                rs.close();
            }

            if (ps != null) {
                ps.close();
            }

            if (con != null) {
                con.close();
            }
        }
    }

    public static void main(String[] args) throws SQLException {

        System.out.println("===== ROOM ALLOTMENT TEST =====");

        allotRoom("Aarav Patel", "Ahmedabad", "R101");
        allotRoom("Priya Shah", "Surat", "R101");
        allotRoom("Rahul Mehta", "Rajkot", "R101");
        allotRoom("Neha Shah", "Vadodara", "R999");

        String longName ="ABCDEFGHIJKLMNOPQRSTUVWXYZABCDEFGHIJKLMNOPQRSTUVWXYZABCDEFGHIJKLMN";

        allotRoom(longName, "Mumbai", "R102");

        System.out.println("\n===== ROOM STATUS =====");

        showRoomStatus("R101");
        showRoomStatus("R102");
    }
}
