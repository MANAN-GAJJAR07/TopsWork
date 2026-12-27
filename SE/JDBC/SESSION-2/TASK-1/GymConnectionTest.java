//1.<p>Add the MySQL connector JAR to the build path of your 'GymJdbc' project, then write 'GymConnectionTest.java' that calls `DriverManager.getConnection
//(url, user, password)` with the URL from `GymConnectionInfo.buildUrl("localhost", 3306, "gym_db")` and your own MySQL user and password, prints 'Connected to gym_db'
//and closes the connection. Declare `main` with `throws SQLException`. Hint: If you get 'Public Key Retrieval is not allowed', 
//add `?allowPublicKeyRetrieval=true&useSSL=false` to the end of the URL. Constraint: Keep the user and password as constants in 
//'GymConnectionInfo.java', not inside `main`.</p>

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class GymConnectionTest {
	public static void main(String[] args) throws SQLException{
		String url = GymConnectionInfo.buildUrl("localhost", 3306, "gym_db");
		
		Connection con = DriverManager.getConnection(url,GymConnectionInfo.USER,GymConnectionInfo.PASSWORD);
		
		System.out.println("Connection to gym_db");
		
		con.close();
	}
}
