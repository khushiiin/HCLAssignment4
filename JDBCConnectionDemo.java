package Assignment4;

import java.sql.*;

public class JDBCConnectionDemo {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/training",
                "root",
                "root@1234"
            );

            System.out.println("Connection Successful");

        } catch (Exception e) {
            System.out.println("Unable to connect");
            e.printStackTrace(); // IMPORTANT for error
        }
    }
}
