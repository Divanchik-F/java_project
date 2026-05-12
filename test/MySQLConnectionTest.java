import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MySQLConnectionTest {
    // Update these with your MySQL settings
    private static final String URL = "jdbc:mysql://localhost:3306/online_shop";
    private static final String USERNAME = "root";  // or "javauser"
    private static final String PASSWORD = "root";
    
    public static void main(String[] args) {
        System.out.println("Testing MySQL connection...");
        
        // Try to connect
        try (Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD)) {
            System.out.println("Connected to MySQL database successfully!");
            System.out.println("Database: " + conn.getCatalog());
            System.out.println("MySQL Version: " + conn.getMetaData().getDatabaseProductVersion());
            
        } catch (SQLException e) {
            System.err.println("Connection failed!");
            System.err.println("Error Code: " + e.getErrorCode());
            System.err.println("Message: " + e.getMessage());
            e.printStackTrace();
        }
    }
}