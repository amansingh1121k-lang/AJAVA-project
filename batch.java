import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;
public class batch{
    public static void main(String ar[]) throws Exception {
        Scanner sc=new Scanner(System.in);
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/advjava",
                "root",
                ""
        String  = "INSERT INTO learner VALUES (, , , , )";
        PreparedStatement ps = con.prepareStatement(query);
        System.out.println("Enter the no. of records u want to insert:");
        int n=sc.nextInt();
        for(int i=0;i<+n;i++) {
            System.out.println("Enter the ID:");
            int id = sc.nextInt();
            System.out.println("Enter the name:");
            String name = sc.next();
            System.out.println("Enter the age:");
            int age = sc.nextInt();
            System.out.println("Enter the salary:");
            double salary = sc.nextDouble();
            ps.setInt(1, id);
            ps.setString(2,name);
            ps.setInt(3,age);
            ps.setDouble(4,salary);
            ps.executeUpdate();
        }
        con.close();
    }
}