package jdbc2;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class oraclejdbc {

	public class Demojdbc {

		public static void main(String[] args) throws ClassNotFoundException, SQLException {
			 String url="jdbc:mysql://localhost:3306/studentsdb"; 
			// String url1="oracle:jdbc:thin:@localhost:1521:xe";   
			String user="root";
			String pass="Vaibhav@123";
			String sql="Select* from students";
		
			
			Class.forName("com.oracle.cj.jdbc.Driver");
			System.out.println("vaibhav");
		
			
			
//			try {
//				Class.forName("com.mysql.cj.jdbc.Driver");
//				System.out.println("vaibhav");
//			} catch (ClassNotFoundException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}
//			
			
			  //Established the connection
			Connection con=DriverManager.getConnection(url, user, pass);
			System.out.println("Connection istablished succesfully");
			
			//create statement
			Statement st =con.createStatement();
			ResultSet rs=st.executeQuery(sql);
			
			while(rs.next())
			{
				System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getString(4)+" "+rs.getDouble(5)+" "+rs.getString(6)+" "+rs.getString(7)+" "+rs.getString(8));
			}

		}

	}


}
