import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class MemberReport {

    public static void main(String[] args) throws SQLException {

        System.out.println("======================================");
        System.out.println("          GYM MEMBERS REPORT");
        System.out.println("======================================");

        int pageNumber = 1;
        int pageSize = 5;

        int totalMembers = 0;
        double totalFee = 0;

        while (true) {

            ArrayList<Member> members =
                    MemberOps.getMembersPage(
                            pageNumber, pageSize, "monthly_fee");

            if (members.isEmpty()) {
                break;
            }

            System.out.println("\n---------- PAGE " + pageNumber + " ----------");

            for (Member m : members) {
                System.out.println(m);
            }

            pageNumber++;
        }

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {

            con = GymDb.getConnection();

            String sql = "SELECT COUNT(*), SUM(monthly_fee) FROM members";

            ps = con.prepareStatement(sql);

            rs = ps.executeQuery();

            if (rs.next()) {

                totalMembers = rs.getInt(1);
                totalFee = rs.getDouble(2);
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

        System.out.println("\n======================================");

        System.out.println("Total members: " + totalMembers
                + ", Monthly fee total: ₹" + totalFee);

        System.out.println("======================================");
    }
}
