import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class MemberOps {

	static void showMembersByCity(String city) throws SQLException {

		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;

		try {
			con = GymDb.getConnection();

			String sql = "SELECT member_id, full_name, plan, monthly_fee FROM members WHERE city = ?";

			ps = con.prepareStatement(sql);

			ps.setString(1, city);

			rs = ps.executeQuery();

			boolean found = false;

			System.out.println("\nMembers from: " + city);

			System.out.printf("%-10s %-20s %-15s %-12s%n", "ID", "NAME", "PLAN", "MONTHLY FEE");

			System.out.println("-----------------------------------------------");

			while (rs.next()) {

				found = true;

				int id = rs.getInt("member_id");
				String name = rs.getString("full_name");
				String plan = rs.getString("plan");
				double fee = rs.getDouble("monthly_fee");

				System.out.printf("%-10d %-20s %-15s %-12.2f%n", id, name, plan, fee);
			}

			if (!found) {
				System.out.println("No members found in " + city);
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

		showMembersByCity("Ahmedabad");

		showMembersByCity("Shimla");
		
	}
}
