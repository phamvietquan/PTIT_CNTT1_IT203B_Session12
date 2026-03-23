package b1;
import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        String url = "jdbc:mysql://localhost:3306/hospitaldb";
        String user = "root";
        String password = "quan2908";

        return DriverManager.getConnection(url, user, password);
    }
}