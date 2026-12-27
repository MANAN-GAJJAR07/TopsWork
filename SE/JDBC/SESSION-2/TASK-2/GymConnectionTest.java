//2.<p>Extend 'GymConnectionTest.java' with `static boolean tryConnect(String url, String user, String password)` that returns true when the connection opens
//and false when it fails, catching `SQLException` and printing `getMessage()`, `getSQLState()` and `getErrorCode()` in one friendly line. Call it from `main`
//for correct details, a wrong password and the database name 'gym_dbx'. Hint: `close()` also throws `SQLException`, so give it its own try/catch inside `finally`.
//Constraint: Close the connection in `finally` with a null check; do not use try-with-resources.</p>

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class GymConnectionTest {

    static boolean tryConnect(String url, String user, String password) {

        Connection con = null;

        try {
            con = DriverManager.getConnection(url, user, password);
            System.out.println("Connected successfully!");
            return true;
        } catch (SQLException e) {
            System.out.println("Connection failed: " + e.getMessage()
                    + " | SQLState: " + e.getSQLState()
                    + " | ErrorCode: " + e.getErrorCode());
            return false;
        } finally {
            if (con != null) {
                try {
                    con.close();
                } catch (SQLException e) {
                    System.out.println("Closing error: " + e.getMessage());
                }
            }
        }
    }

    public static void main(String[] args) {
        String url = GymConnectionInfo.buildUrl("localhost", 3306, "gym_db");
        
        System.out.println("1. Correct details:");
        tryConnect(url, GymConnectionInfo.USER,GymConnectionInfo.PASSWORD);
        
        System.out.println("\n2. Wrong password:");
        tryConnect(url, GymConnectionInfo.USER,"wrong_password");
        
        System.out.println("\n3. Wrong database:");
        String wrongUrl = GymConnectionInfo.buildUrl("localhost", 3306, "gym_dbx");
        
        tryConnect(wrongUrl, GymConnectionInfo.USER,GymConnectionInfo.PASSWORD);
    }
}
