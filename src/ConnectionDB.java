import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionDB {
    public static Connection connect() {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/quiz?useLegacyDatetimeCode=false&serverTimezone=Asia/Yerevan", "root", "admin");
        }
        catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Connected!!!");
        return connection;
    }


}
