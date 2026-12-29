import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DeleteMember {

    // Task 4: Delete Member
    static int deleteMember(int memberId) throws SQLException {

        Connection con = null;
        PreparedStatement ps = null;

        try {
            con = GymDb.getConnection();

            String sql = "DELETE FROM members WHERE member_id=?";

            ps = con.prepareStatement(sql);

            ps.setInt(1, memberId);

            return ps.executeUpdate();

        } finally {
            if (ps != null) {
                ps.close();
            }

            if (con != null) {
                con.close();
            }
        }
    }

    public static void main(String[] args) throws SQLException {

        int result1 = deleteMember(10);

        if (result1 > 0) {
            System.out.println("Member with id 10 deleted");
        } else {
            System.out.println("No member found with id 10");
        }

        int result2 = deleteMember(999);

        if (result2 > 0) {
            System.out.println("Member with id 999 deleted");
        } else {
            System.out.println("No member found with id 999");
        }
    }
}