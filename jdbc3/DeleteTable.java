package jdbc3;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class DeleteTable {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
		String url="jdbc:mysql://localhost:3306/studentsdb";
		String user="root";
		String pass="Vaibhav@123";
		String sql="delete from watch where id=?";
		
		Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con=DriverManager.getConnection(url, user, pass);
        
        PreparedStatement pst=con.prepareStatement(sql);
        Scanner r= new Scanner(System.in);
        System.out.println("Enter id to delete");
         int id=r.nextInt();
         
         pst.setInt(1,id);
         pst.executeUpdate();
        
         con.close();
         r.close();
         pst.close();
         System.out.println("table data deleted seccessfully");
        

	}

}
