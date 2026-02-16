package jdbc4;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class JDBCTransactions {

	public static void main(String[] args) {
		//loding the Driver
		Connection con=null;
		String url ="jdbc:mysql://localhost:3306/studentsdb";
		String user="root";
		String pass="Vaibhav@123";
		String sql1="Update accounts set balance=balance-? where accountNo=?";
		String sql2="Update accounts set balance=balance+? where accountNo=?";
		
		PreparedStatement pst1=null;    // use for incomplete query is completed "?"
		PreparedStatement pst2=null;    //first create and then execute
		Scanner sc=null;
		
		try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		
		
		//connection 
		 con= DriverManager.getConnection(url,user,pass);

		con.setAutoCommit(false);
		
		pst1=con.prepareStatement(sql1);
		pst2=con.prepareStatement(sql2);
		
		sc= new Scanner(System.in);
		System.out.println("please enter  your account number");
		int u_acc=sc.nextInt();
		System.out.println("please enter  reciver account number");
		int r_acc=sc.nextInt();
		
		System.out.println("please enter  amount to send");
		double s_amount=sc.nextDouble();
		
		
		pst1.setDouble(1, s_amount);   //1 is the position to set the balance, "?=1"
		pst1.setInt(2, u_acc);
		
		pst2.setDouble(1, s_amount);   //1 is the position to set the balance, "?=1"
		pst2.setInt(2, r_acc);
		
		pst1.executeUpdate();
		pst2.executeUpdate();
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
