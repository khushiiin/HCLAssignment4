package Assignment4;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class JDBCDeleteRecords {
	public static void main(String[] args) {
		Connection con = null;
		Statement stmt = null;
		ResultSet rs = null;
		
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			
		    con = DriverManager.getConnection("jdbc:mysql://localhost:3306/training" , "root" , "root@1234");
		    
		    stmt = con.createStatement();
		    
		    String deleteRecord = 
		    		"DELETE FROM Students WHERE year_passing = 2024 AND branch = 'Civil'";
		    
		    int rows = stmt.executeUpdate(deleteRecord);
		    
		    
		    System.out.println(rows + " records deleted successfully");
		    
		    con.close();
		    
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
}
