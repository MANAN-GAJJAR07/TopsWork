
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.DatabaseMetaData;
import java.sql.SQLException;

public class DbInspector {

    static String url = "jdbc:mysql://localhost:3306/library_db";
    static String username = "root";
    static String password = "";

    public static void printQuery(String sql) {

        try (
            Connection con = DriverManager.getConnection(url, username, password);
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql)
        ) {

            ResultSetMetaData rsmd = rs.getMetaData();

            int columnCount = rsmd.getColumnCount();

            for (int i = 1; i <= columnCount; i++) {
                System.out.print(rsmd.getColumnLabel(i) + "\t");
            }

            System.out.println();

            while (rs.next()) {

                for (int i = 1; i <= columnCount; i++) {
                    System.out.print(rs.getString(i) + "\t");
                }

                System.out.println();
            }

        } catch (SQLException e) {
            System.out.println("Query Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        try (
            Connection con = DriverManager.getConnection(url, username, password)
        ) {

            DatabaseMetaData dbmd = con.getMetaData();

            System.out.println("Database Product: "
                    + dbmd.getDatabaseProductName());

            System.out.println("Driver Name: "
                    + dbmd.getDriverName());

        } catch (SQLException e) {
            System.out.println("Connection Error: " + e.getMessage());
        }

        System.out.println("\n===== All Books =====");

        printQuery("SELECT * FROM books");

        System.out.println("\n===== Available Books =====");

        printQuery("SELECT title, author FROM books WHERE copies_available > 0");
    }
}
