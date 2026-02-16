package jdbc2;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class GetDataPrepareSt {

		public static void main(String[] args) throws Exception {
			

			String url = "jdbc:mysql://localhost:3306/Studentdb";
			String user = "root";
			String password = "Vaibhav@123";
			String query = "Select * from Studentss";


			
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver Loaded Successfull");

			Connection con = DriverManager.getConnection(url, user, password);
			System.out.println("Connection Established Successfuly");
			Statement pst=con.createStatement();
			ResultSet rs = pst.executeQuery(query);

			while (rs.next()) {
				System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getString(3) + " " + rs.getString(4));
			}
			con.close();
			pst.close();
			

		}

	}

