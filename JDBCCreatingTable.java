package Assignment4;

import java.sql.*;

public class JDBCCreatingTable {
	
	public static void main(String[] args) {
		Connection con = null;
		Statement stmt = null;
		ResultSet rs = null;
		
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			
		    con = DriverManager.getConnection("jdbc:mysql://localhost:3306/training" , "root" , "root@1234");
		    
		    stmt = con.createStatement();
		    
		    String createTable = 
		    "CREATE TABLE IF NOT EXISTS Students (" + 
		    "id INT PRIMARY KEY, " +
		    "name varchar(50), " + 
		    "marks INT)";
		    
		    stmt.executeUpdate(createTable);
		    System.out.println("Table Created Successfully..");
		    
		    String insertData1 = 
		    		"INSERT INTO Students VALUES(1, 'Khushi' , 76)";
		    String insertData2 = 
		    		"INSERT INTO Students VALUES(2, 'Shubhi' , 89)";
		    
		    stmt.executeUpdate(insertData1);
		    stmt.executeUpdate(insertData2);
		    
		    System.out.println("Records Inserted Successfully..");
		    
		    con.close();
		    
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}

}
