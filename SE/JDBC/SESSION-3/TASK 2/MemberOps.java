
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class MemberOps {

	static int addMember(String fullName, String city, String plan, double monthlyFee) throws SQLException {

		Connection con = null;
		PreparedStatement ps = null;

		try {

			con = GymDb.getConnection();

			String sql = "INSERT INTO members " + "(full_name, city, plan, monthly_fee) " + "VALUES (?, ?, ?, ?)";

			ps = con.prepareStatement(sql);

			ps.setString(1, fullName);
			ps.setString(2, city);
			ps.setString(3, plan);
			ps.setDouble(4, monthlyFee);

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

	static int renewPlan(int memberId, String newPlan, double newFee) throws SQLException {

		Connection con = null;
		PreparedStatement ps = null;

		try {

			con = GymDb.getConnection();

			String sql = "UPDATE members SET plan=?, monthly_fee=? " + "WHERE member_id=?";

			ps = con.prepareStatement(sql);

			ps.setString(1, newPlan);
			ps.setDouble(2, newFee);
			ps.setInt(3, memberId);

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

		int result1 = addMember("Aarav Patel", "Ahmedabad", "MONTHLY", 1200);
		int result2 = addMember("Priya Shah", "Surat", "QUARTERLY", 1800);
		int result3 = addMember("Rahul Mehta", "Rajkot", "ANNUAL", 2400);

		System.out.println("Member 1 rows inserted: " + result1);
		System.out.println("Member 2 rows inserted: " + result2);
		System.out.println("Member 3 rows inserted: " + result3);
		
		int update = renewPlan(2, "ANNUAL", 2500);

		if (update > 0) {
		    System.out.println("Plan renewed");
		} else {
		    System.out.println("No member found with id 2");
		}

		int update2 = renewPlan(999, "MONTHLY", 1200);

		if (update2 == 0) {
		    System.out.println("No member found with id 999");
		}
	}
}
