import java.sql.*;

public class DatabaseConfig {
    static final String URL = "jdbc:mysql://bytexldb.com:5051/db_4422q9tzh";
    static final String USER = "user_4422q9tzh";
    static final String PASSWORD = "p4422q9tzh";
    
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}