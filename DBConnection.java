import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public static Connection getConnection() throws Exception{
        String url = "jdbc:mysql://localhost:3306/dataDB";
        String username = "root";
        String password = "Rajesh@Mysql@2004";
      

        return DriverManager.getConnection(url, username, password);
    }
}
