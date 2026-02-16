package jdbc2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class JDBC {

	public static void main(String[] args) throws Exception  {
		String url="jdbc:mysql://localhost:3306/studentsdb";
		String user="root";
		String pass="Vaibhav@123";
		String query1="insert into phoness(id,brand,price) values(1000,'spice',3000)";
		String query2="insert into phoness(id,brand,price) values(1005,'oppo',7000)";
		String query3="insert into phoness(id,brand,price) values(1007,'moto',5000)";
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection con=DriverManager.getConnection(url, user, pass);
		
		Statement pst=con.createStatement();
		
		pst.addBatch(query1);
		pst.addBatch(query2);
		pst.addBatch(query3);
		pst.executeBatch();
		
		System.out.println("Data Added Succefully");
		System.out.println("Data Added Succefully");
		
		
		}

	public static Connection getConnection() {
		// TODO Auto-generated method stub
		return null;
	}

}
