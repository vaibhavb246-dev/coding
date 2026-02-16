package jdbc2;

	import java.sql.Connection;
	import java.sql.DriverManager;
	import java.sql.PreparedStatement;
	import java.sql.ResultSet;
	import java.sql.SQLException;
	import java.sql.Statement;
	import java.util.Scanner;

	public class JDBCRUD {

		
			public static void main(String[] args) throws ClassNotFoundException, SQLException {
				 String url="jdbc:mysql://localhost:3306/studentsdb"; 
				 
				String user="root";
				String pass="Vaibhav@123";
				String query="select * from phone where id=?";
				String sql="update phone set brand=?where id=?";
		     // String sql1="insert into phone (164,'fdydfg',89),(16,'fdydfg',90),(1694,'fdydfg',52)";
				
				
				Class.forName("com.mysql.cj.jdbc.Driver");
				System.out.println("Driver load succesfully");
			
				
				

			
				
				  //Established the connection
				Connection con=DriverManager.getConnection(url, user, pass);
				System.out.println("Connection istablished succesfully");
				
				
				 PreparedStatement pst = con.prepareStatement(query);
				
				Scanner sc = new Scanner(System.in);
				System.out.println("Enter The id of Studentss :");
				int id = sc.nextInt();
				
				pst.setInt(1, id);
				  int a =pst.executeUpdate(query);
				ResultSet rs = pst.executeQuery();
				
			
				
				while (rs.next()) {
					System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getInt(3));
				}
				con.close();
				pst.close();
				sc.close();
	}
	}
	
	
	
	


