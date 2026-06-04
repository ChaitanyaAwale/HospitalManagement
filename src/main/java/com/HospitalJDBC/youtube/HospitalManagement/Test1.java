package com.HospitalJDBC.youtube.HospitalManagement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Test1 {
	public static void main(String args[]) throws ClassNotFoundException, SQLException {
		System.out.println("Hello worl");
	  String url="jdbc:mysql://127.0.0.1:3306/jpa";
      String user="root";
      String password="Pass@124";
   Class.forName("com.mysql.cj.jdbc.Driver");

   Connection connect=DriverManager.getConnection(url,user,password);
   Statement statement=connect.createStatement();
    String sql="Update Hospital Set name='aryan' where id='1'";
	int executed=statement.executeUpdate(sql);

	}
}
