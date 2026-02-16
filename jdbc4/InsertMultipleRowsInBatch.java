package jdbc4;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class InsertMultipleRowsInBatch {

	public static void main(String[] args) {
		Connection con=null;
		String url ="jdbc:mysql://localhost:3306/studentsdb";
		String user="root";
		String pass="Vaibhav@123";
		String sql1="insert into accounts values(?,?,?,?)";
		
		
		PreparedStatement pst=null;    // use for incomplete query is completed "?"
		
		Scanner sc=null;
		
		try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		
		
		//connection 
		 con= DriverManager.getConnection(url,user,pass);
		 
		 sc=new Scanner(System.in);
		 System.out.println("how many row you want to insert");
		 int a=sc.nextInt();
		 pst=con.prepareStatement(sql1);

	//while(a>0)
		 for(int i=0;i<a;i++)
	{
	
		System.out.println("please enter  your account number");
		int u_acc=sc.nextInt();
		System.out.println("please enter  account holder name ");
		sc.nextLine();
		String u_name=sc.nextLine();
		System.out.println("please enter  your amount");
		double u_amount=sc.nextDouble();
		System.out.println("please enter  account pass ");
		String u_pass=sc.next();
		
		
		pst.setInt(1, u_acc);   
		pst.setString(2, u_name);
		pst.setDouble(3, u_amount);
		pst.setString(4, u_pass);  
		pst.addBatch();
		//a--;     for while loop
	}
	int arr[]=pst.executeBatch();
	System.out.println(arr.length+"row affected");
		}catch (Exception e)
		{
//			try {
//				System.out.println("error occured,don't worry");
//				con.rollback();
//			}catch(SQLException e1)
//			{
//			e1.printStackTrace();
//		}
//			finally {
//				try {
//			
//				sc.close();
//				con.close();
//				
//			}catch(SQLException e1) {
//				e1.printStackTrace();
			}
			}
		

	

	



	}


