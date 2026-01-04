package Assignment4;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class JDBCUpdatePercent {

	public static void main(String[] args) {
		Connection con = null;
		Statement stmt = null;
		ResultSet rs = null;
		
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			
		    con = DriverManager.getConnection("jdbc:mysql://localhost:3306/training" , "root" , "root@1234");
		    
		    stmt = con.createStatement();
		    
		    String updatePercent = 
		    	"UPDATE Students SET percentage = percentage + (percentage * 0.05) WHERE branch = 'CSE'";
		    
		    int rows = stmt.executeUpdate(updatePercent);
		    
		    System.out.println(rows + " records updated successfully");

            con.close();
		    
		    
		    
		    
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
}
