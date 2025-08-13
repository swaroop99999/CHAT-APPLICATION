package chatting_application;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConn {
    private static final String URL = "jdbc:mysql://localhost:3306/chat_app";
    private static final String USER = "root"; // change to your DB username
    private static final String PASSWORD = "swaroop@124!"; // change to your DB password

    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
