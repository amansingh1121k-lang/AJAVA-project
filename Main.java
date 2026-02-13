import java.sql.Connection;
import java.sql.DriverManager;

public class Main {
    public static void main(String[] args) {

        try {
            String url = "jdbc:mysql://localhost:3306/mysql";
            String user = "root";
            String password = "aman1121k";

            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("✅ MySQL JDBC Connected Successfully!");

        } catch (Exception e)


        }
    }
}