//package jdbc3;
//
//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.PreparedStatement;
//import java.sql.SQLException;
//import java.util.Scanner;
//
//public class UpdateTable {
//
//    public static void main(String[] args) throws ClassNotFoundException, SQLException {
//
//        String url = "jdbc:mysql://localhost:3306/studentsdb";
//        String user = "root";
//        String pass = "Vaibhav@123";
//
//        // 1️⃣ Load Driver
//        Class.forName("com.mysql.cj.jdbc.Driver");
//
//        // 2️⃣ Create Connection
//        Connection con = DriverManager.getConnection(url, user, pass);
//
//        // 3️⃣ UPDATE Query (with WHERE clause)
//        String sql = "UPDATE watch SET brand=?, price=? WHERE id=?";
//
//        PreparedStatement pst = con.prepareStatement(sql);
//
//        Scanner sc = new Scanner(System.in);
//
//        System.out.println("Enter Watch ID to update:");
//        int id = sc.nextInt();
//
//        System.out.println("Enter New Brand:");
//        String brand = sc.next();
//
//        System.out.println("Enter New Price:");
//        int price = sc.nextInt();
//
//        // 4️⃣ Set values
//        pst.setString(1, brand);
//        pst.setInt(2, price);
//        pst.setInt(3, id);
//
//        // 5️⃣ Execute update
//        int rows = pst.executeUpdate();
//        System.out.println(rows + " Record Updated Successfully");
//
//        // 6️⃣ Close resources
//        pst.close();
//        con.close();
//        sc.close();
//    }
//}




package jdbc3;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class UpdateTable {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		String url="jdbc:mysql://localhost:3306/studentsdb";
		String user="root";
		String pass="Vaibhav@123";
		String sql="update watch set brand=?,price=? where id=?";
		
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection(url, user, pass);
		
		PreparedStatement pst=con.prepareStatement(sql);
		Scanner r= new Scanner(System.in);
		
		System.out.println("Enter the id");
		int id=r.nextInt();
		System.out.println("Enter new brand");
		String brand =r.next();
		System.out.println("Enter new price");
		int price= r.nextInt();
		
       
		pst.setString(1, brand);
		pst.setInt(2, price);
		pst.setInt(3,id);
		
		int row=pst.executeUpdate();
		System.out.println(row+"Record Update Successfully");
		con.close();
		pst.close();
		r.close();
		
		
		
		
	}

}
