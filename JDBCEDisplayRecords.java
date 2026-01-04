package Assignment4;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class JDBCEDisplayRecords {
	public static void main(String[] args) {
		Connection con = null;
		Statement stmt = null;
		ResultSet rs = null;
		
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			
		    con = DriverManager.getConnection("jdbc:mysql://localhost:3306/training" , "root" , "root@1234");
		    
		    stmt = con.createStatement();
		    
		    String displayRecord = 
		    	"SELECT * FROM Students WHERE branch = 'EC' AND sem = 7" ; 
		    
		   rs = stmt.executeQuery(displayRecord);

            System.out.println("ID\tName\tBranch\tSemester");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + "\t" +
                        rs.getString("name") + "\t" +
                        rs.getString("branch") + "\t" +
                        rs.getInt("sem") + "\t\t" 
                        
                );
            }
		    
		    con.close();
		    
		    
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
}
