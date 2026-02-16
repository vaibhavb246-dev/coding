package jdbc3;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class jdbcCreateTable {

	public static void main(String[] args) throws Exception {
		String url ="jdbc:mysql://localhost:3306/studentsdb";
		String user="root";
		String pass="Vaibhav@123";
		String sql="create table phoness(id int primary key,brand varchar(20),price long)";
		String sql1="insert into phoness values(1001,'redmi',10000),(1002,'samsung',20000),(1003,'lenevo',15000)";

		// Driver loaded
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("Driver loaded");
		
		//Connection  Established
		Connection con=DriverManager.getConnection(url, user, pass);
		System.out.println("Connectin Established");
		
		PreparedStatement pst=con.prepareStatement(sql);
		int i=pst.executeUpdate();
		System.out.println("table is created");
	}

}
