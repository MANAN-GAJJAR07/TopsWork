import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class MemberOps {

	static ArrayList<Member> getAllMembers() throws SQLException {

		ArrayList<Member> members = new ArrayList<>();

		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;

		try {

			con = GymDb.getConnection();

			String sql = "SELECT member_id, full_name, city, plan, monthly_fee " + "FROM members ORDER BY full_name";

			ps = con.prepareStatement(sql);

			rs = ps.executeQuery();

			while (rs.next()) {

				Member m = new Member(rs.getInt("member_id"), rs.getString("full_name"), rs.getString("city"),
						rs.getString("plan"), rs.getDouble("monthly_fee"));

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

		ArrayList<Member> list = getAllMembers();

		System.out.println("\nTotal Members: " + list.size());

		for (Member m : list) {
			System.out.println(m.toString());
		}

	}
}
