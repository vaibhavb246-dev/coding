package jdbc3;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class jdbcDemo {

	public static void main(String[] args) throws Exception {
		String url="jdbc:mysql://localhost:3306/Studentdb";
		String user="root";
		String pass="Vaibhav@123";
		String sql="select * from Studentss";
		//Loding Driver
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("Driver Loaded Successfully");
		
		//Connection
		Connection con=DriverManager.getConnection(url, user, pass);
		System.out.println("Connection established");
		
		//create Statement
		Statement pst=con.createStatement();
		
		//Result set
		ResultSet rs=pst.executeQuery(sql);
		while(rs.next())
		{
			System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getString(4));
		}
		
		

	}

}
