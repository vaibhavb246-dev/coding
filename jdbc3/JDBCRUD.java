package jdbc3;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class JDBCRUD {

	public static void main(String[] args) throws Exception {
		String url="jdbc:mysql://localhost:3306/Studentsdb";
		String user="root";
		String pass="Vaibhav@123";
		String query="Select * from phones";
		
		//Driver loaded
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("Driver loaded sucessfully");
		
		//Connection istablished
		Connection con = DriverManager.getConnection(url, user, pass);
		System.out.println("Connection established");
		// Create Statement 
		Statement pst=con.createStatement();
		
		//Result set
		ResultSet rs=pst.executeQuery(query);
		while(rs.next())
		{
			System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getInt(3));
		}

	}

}
