package jdbc4;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class JDBCTransaction2 {
	public static void main(String[] args) {
		Connection con=null;
		String url="jdbc:mysql://localhost:3306/studentsdb";
		String user="root";
		String pass="Vaibhav@123";
		String sql1="INSERT INTO orderdetails (order_id, product_id, quantity) VALUES (?, ?, ?)";
		String sql2="Update product set quantity=quantity-? where product_id=?";
		PreparedStatement pst1=null;
		PreparedStatement pst2=null;
		Scanner sc=null;
		try {

			//Loading Driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			//Create Connection
			con=DriverManager.getConnection(url,user,pass);
			
			//Prepared Statement
			con.setAutoCommit(false);
			pst1=con.prepareStatement(sql1);
			pst2=con.prepareStatement(sql2);
			
			sc=new Scanner(System.in);
			System.out.println("please eneter your Order_ID ");
			int order_id=sc.nextInt();
			System.out.println("please eneter  Product_ID ");
			int product_id=sc.nextInt();
			System.out.println("please eneter quantity to add ");
			int quantity=sc.nextInt();
			
			 pst1.setInt(1, order_id);
	            pst1.setInt(2, product_id);
	            pst1.setInt(3, quantity);

	         
	            pst2.setInt(1, quantity);
	            pst2.setInt(2, product_id);
			
	            int row1 = pst1.executeUpdate();
	            int row2 = pst2.executeUpdate();

	            if(row1 > 0 && row2 > 0) {
	                con.commit();
	                System.out.println("Order Placed Successfully");
	            } else {
	                con.rollback();
	                System.out.println("Order Failed");
	            }
			con.commit();
			con.setAutoCommit(true);
			
		} catch (Exception e) {
		try {
			System.out.println("Error occured. ");
			con.rollback();
		} catch (SQLException e1) {
			e1.printStackTrace();
		}
		finally {
			
			try {
				sc.close();
				con.close();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
			
		}
		}
		

	}

}