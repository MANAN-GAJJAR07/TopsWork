
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RoomLoader {

    public static void main(String[] args) {

        String[] roomNumbers = {
            "R101", "R102", "R103", "R104",
            "R201", "R202", "R203", "R204"
        };

        int[] capacities = {
            2, 3, 2, 3,
            2, 3, 2, 3
        };

        double[] rents = {
            4000, 4500, 5000, 5500,
            6000, 6500, 7000, 7500
        };

        Connection con = null;
        PreparedStatement ps = null;

        try {

            con = PgDb.getConnection();

            String sql = "INSERT INTO rooms (room_no, capacity, monthly_rent) VALUES (?, ?, ?)";

            ps = con.prepareStatement(sql);


            for (int i = 0; i < roomNumbers.length; i++) {

                ps.setString(1, roomNumbers[i]);
                ps.setInt(2, capacities[i]);
                ps.setDouble(3, rents[i]);

                ps.addBatch();
            }

            int[] results = ps.executeBatch();

            System.out.println("Total rooms inserted: "+ results.length);

            System.out.println("Batch processing completed!");

        } catch (SQLException e) {

            System.out.println("Database Error: "
                    + e.getMessage());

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
}
