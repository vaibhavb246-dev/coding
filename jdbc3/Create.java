package jdbc3;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Create {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		 String url="jdbc:mysql://localhost:3306/studentsdb";  
			String user="root";
			String pass="Vaibhav@123";
			String sql="create table watch(id int primary key,brand varchar(20),price int)";
			
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver load succesfully");
			
			Connection con=DriverManager.getConnection(url, user, pass);
			System.out.println("Connection Established");
			
			//table creation
			PreparedStatement pst=con.prepareStatement(sql);
			pst.executeUpdate();
			System.out.println("Table create succesfully");
			
			// value insertion
			String sql1="insert into watch values(?,?,?)";
			PreparedStatement pst1=con.prepareStatement(sql1);
			
			Scanner r= new Scanner(System.in);
			System.out.println("enter the id");
			int id=r.nextInt();
			System.out.println("enter the brand name");
			String brand=r.next();
			System.out.println("Enter the price");
			int price=r.nextInt();
			
			pst1.setInt(1,id);
			pst1.setString(2,brand);
			pst1.setInt(3, price);
			
			int row= pst1.executeUpdate();
			
			System.out.println(row+"Record inserted succesfully");
			con.close();
			pst.close();
			pst1.close();
			r.close();
			
	}

}
