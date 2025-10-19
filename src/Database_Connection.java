import java.sql.*;

public class Database_Connection {
    private static final String URL = "jdbc:mysql://localhost:3306/billling_system";
    private static final String USER = "root";     // your MySQL username
    private static final String PASSWORD = "54321navuY67890"; // your MySQL password


    public static Connection getcon() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
