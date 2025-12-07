package DB;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/university?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";    // <-- adapte si besoin
    private static final String PASSWORD = "";    // <-- adapte si besoin

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
