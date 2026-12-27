//3.<p>Create a helper class 'GymDb.java' with `public static Connection getConnection() throws SQLException` that reuses the constants from 'GymConnectionInfo.java',
//and 'GymDbCheck.java' that gets a connection from it, prints the database name using `getCatalog()`, prints `isValid(2)`, closes the connection and then prints `
//isClosed()`. The three printed values must be gym_db, true and true. Submit the whole 'GymJdbc' folder.</p>

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class GymDb {

    public static Connection getConnection() throws SQLException {

        String url = GymConnectionInfo.buildUrl("localhost", 3306, "gym_db");

        return DriverManager.getConnection(url,GymConnectionInfo.USER,GymConnectionInfo.PASSWORD
        );
    }
}
