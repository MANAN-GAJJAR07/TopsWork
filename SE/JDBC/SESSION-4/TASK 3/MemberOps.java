import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class MemberOps {


static ArrayList<Member> getMembersPage(
        int pageNumber, int pageSize, String sortColumn)
        throws SQLException {

    ArrayList<Member> members = new ArrayList<>();

    Connection con = null;
    PreparedStatement ps = null;
    ResultSet rs = null;

    try {

        con = GymDb.getConnection();

        // Allow only selected sorting columns
        if (sortColumn.equals("full_name")) {
            sortColumn = "full_name";
        } else if (sortColumn.equals("city")) {
            sortColumn = "city";
        } else if (sortColumn.equals("monthly_fee")) {
            sortColumn = "monthly_fee";
        } else {
            sortColumn = "member_id";
        }

        // Calculate OFFSET
        int offset = (pageNumber - 1) * pageSize;

        String sql = "SELECT member_id, full_name, city, plan, monthly_fee "
                   + "FROM members ORDER BY " + sortColumn
                   + " LIMIT ? OFFSET ?";

        ps = con.prepareStatement(sql);

        ps.setInt(1, pageSize);
        ps.setInt(2, offset);

        rs = ps.executeQuery();

        while (rs.next()) {

            Member m = new Member(
                    rs.getInt("member_id"),
                    rs.getString("full_name"),
                    rs.getString("city"),
                    rs.getString("plan"),
                    rs.getDouble("monthly_fee")
            );

            members.add(m);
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

    return members;
}


	public static void main(String[] args) throws SQLException {


		// Page 1
		System.out.println("\n===== PAGE 1 =====");

		ArrayList<Member> page1 =
		        getMembersPage(1, 4, "monthly_fee");

		for (Member m : page1) {
		    System.out.println(m);
		}

		// Page 2
		System.out.println("\n===== PAGE 2 =====");

		ArrayList<Member> page2 =
		        getMembersPage(2, 4, "monthly_fee");

		for (Member m : page2) {
		    System.out.println(m);
		}

		// Invalid sorting column
		System.out.println("\n===== INVALID SORT COLUMN =====");

		ArrayList<Member> page3 =
		        getMembersPage(1, 4, "password");

		for (Member m : page3) {
		    System.out.println(m);
		}


	}
}
