package jdbc4;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class JDBCTransaction1 {


	public static void main(String[] args) {
		//loding the Driver
		Connection con=null;
		String url ="jdbc:mysql://localhost:3306/studentsdb";
		String user="root";
		String pass="Vaibhav@123";
		String sql1="Update accounts set balance=balance-500 where accountNo=103";
		String sql2="Update accounts set balance=balance+500 where accountNo=101";
		
		
		
		Statement pst=null;    // use for incomplete query is completed "?"
		PreparedStatement pst2=null;    //first create and then execute
		Scanner sc=null;
		
		try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		
		
		//connection 
		 con= DriverManager.getConnection(url,user,pass);

		con.setAutoCommit(false);
		
		pst=con.createStatement();
		pst.addBatch(sql1);
		pst.addBatch(sql2);
		pst.executeBatch();
		
//		sc= new Scanner(System.in);
//		System.out.println("please enter  your account number");
//		int u_acc=sc.nextInt();
//		System.out.println("please enter  reciver account number");
//		int r_acc=sc.nextInt();
//		
//		System.out.println("please enter  amount to send");
//		double s_amount=sc.nextDouble();
		
		
//		pst1.setDouble(1, s_amount);   //1 is the position to set the balance, "?=1"
//		pst1.setInt(2, u_acc);
//		pst1.addBatch();
//		pst2=con.prepareStatement(sql2);
//
//		pst2.setDouble(1, s_amount);   //1 is the position to set the balance, "?=1"
//		pst2.setInt(2, r_acc);
//		pst1.addBatch();
//		pst1.executeBatch();
		con.commit();
		
		con.setAutoCommit(true);
		
		
		}catch (Exception e)
		{
			try {
				System.out.println("error occured,don't worry");
				con.rollback();
			}catch(SQLException e1)
			{
			e1.printStackTrace();
		}
			finally {
				try {
			
				sc.close();
				con.close();
				
				
			}catch(SQLException e1) {
				e1.printStackTrace();
			}
			}
		

	}

	}
}



