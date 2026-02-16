package jdbc;

	import java.sql.Connection;
			import java.sql.DriverManager;
			import java.sql.Statement;
//import java.sql.DriverManager;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//import java.sql.SQLException;
//import java.sql.Statement;
//import java.util.Scanner;

public class CreateTable {


			    public static void main(String[] args) throws Exception {

			        // 1. Load Driver (optional in new JDBC, but good practice)
			        Class.forName("com.mysql.cj.jdbc.Driver");

			        // 2. Create Connection
			        String url = "jdbc:mysql://localhost:3306/Studentsdb";
			        String username = "root";
			        String password = "Vaibhav@123";   // change if your password is different

			        Connection con = DriverManager.getConnection(url, username, password);

			        // 3. Create Statement
			        Statement st = con.createStatement();

			        // 4. SQL Query to create table
			        String query = "CREATE TABLE IF NOT EXISTS STUDENTSSSS ("
			                + "id INT PRIMARY KEY AUTO_INCREMENT, "
			                + "name VARCHAR(50), "
			                + "age INT, "
			                + "city VARCHAR(50)"
			                + ")";

			        // 5. Execute Query
			        st.executeUpdate(query);
			        System.out.println("Table created successfully!");

			        // 6. Close Resources (Correct Order)
			        st.close();
			        con.close();
			    }
			}

//			 String url="jdbc:mysql://localhost:3306/studentsdb"; 
//			// String url1="oracle:jdbc:thin:@localhost:1521:xe";  
//			String user="root";
//			String pass="Vaibhav@123";
//			String sql="create table phone(id int primary key,brand varchar(20),price int)";
//			String sql1="insert into phone values(164,'fdydfg',89),(16,'fdydfg',90),(1694,'fdydfg',52)";
//			
//			
//			Class.forName("com.mysql.cj.jdbc.Driver");
//			System.out.println("Driver load succesfully");
//		
//			
//		
//		
//			
//			  //Established the connection
//			Connection con=DriverManager.getConnection(url, user, pass);
//			System.out.println("Connection istablished succesfully");
//			
//			
//			PreparedStatement pst = con.prepareStatement(sql);
//			Scanner sc = new Scanner(System.in);
//			System.out.println("Enter The id of Studentss :");
//			int id = sc.nextInt();
//			
//			pst.setInt(1, id);
//			ResultSet rs = pst.executeQuery();
//			
//			//create statement
////			Statement st =con.createStatement();
////			int i =st.executeUpdate(sql1);
////			
////			System.out.println(i+" row affected");
////	
//
//			
//			while (rs.next()) {
//				System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getInt(3) + " " + rs.getString(4));
//			}
//			con.close();
//			pst.close();
//			sc.close();


