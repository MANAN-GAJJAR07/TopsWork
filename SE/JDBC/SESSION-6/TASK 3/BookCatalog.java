
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BookCatalog {

    static void listByCategory(String category) {

        String url = "jdbc:mysql://localhost:3306/library_db";
        String username = "root";
        String password = "";

        String sql = "SELECT * FROM books WHERE category = ?";

        try (
            Connection con = DriverManager.getConnection(url, username, password);
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, category);

            try (ResultSet rs = ps.executeQuery()) {

                System.out.println("\nBooks in category: " + category);
                System.out.println("--------------------------------");

                boolean found = false;

                while (rs.next()) {
                    found = true;

                    System.out.println("Book ID: " + rs.getInt("book_id"));
                    System.out.println("Title: " + rs.getString("title"));
                    System.out.println("Author: " + rs.getString("author"));
                    System.out.println("Category: " + rs.getString("category"));
                    System.out.println("Copies: " + rs.getInt("copies_available"));
                    System.out.println("--------------------------------");
                }

                if (!found) {
                    System.out.println("No books found in this category.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Could not read books: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        listByCategory("Science");

        listByCategory("Poetry");

    }
}
