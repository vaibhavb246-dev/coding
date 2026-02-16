package jdbc3;
import java.sql.Statement;

import jdbc2.JDBC;

import java.sql.Connection;
import java.sql.*;
import java.sql.ResultSet;

public class CRUD { 
	public void insertStudent(student s) throws Exception{
	      Connection con = JDBC.getConnection();
	      String sql="INSERT INTO student(name,email) VALUES (?,?)";
	      PreparedStatement pst =con.prepareStatement(sql);
	      pst.setString(1, s.name);
	      pst.setString(2, s.email);
	      pst.executeUpdate();
	      con.close();
	        System.out.println("Student Inserted");
	}
	public void getAllStudent() throws Exception{
		  Connection con = JDBC.getConnection();
		  String sql="SELECT * FROM student";
		  Statement st = con.createStatement();
	        ResultSet rs = st.executeQuery(sql);
	        System.out.println("ID"+"| "+"Name"+"  | "+"Email");
	        while(rs.next()) {
	        	System.out.println(rs.getInt("id")+" | "+rs.getString("name")+" | "+rs.getString("email"));
	        }
	        con.close();
	}
	public void updateStudent(int id,String name) throws Exception {
		  Connection con = JDBC.getConnection();
		  String sql="UPDATE student SET name=? WHERE id=?";
		  PreparedStatement pst = con.prepareStatement(sql);
		  pst.setString(1, name);
		  pst.setInt(2, id);
		  pst.executeUpdate();
		  con.close();
		  System.out.println("Student Updated");
	}
	public void deleteStudent(int id) throws Exception{
		 Connection con = JDBC.getConnection();
		 String sql="DELETE FROM student WHERE id=?";
		  PreparedStatement pst = con.prepareStatement(sql);
		  pst.setInt(1, id);
		  pst.executeUpdate();
	        con.close();
	        System.out.println("Student Deleted");
	}

}

