package com.bank;
import java.sql.Connection;
import java.sql.DriverManager;
public class DBConnection {
	 static Connection getConnection() throws Exception {

	        Class.forName("com.mysql.cj.jdbc.Driver");

	        return DriverManager.getConnection(
	                "jdbc:mysql://localhost:3306/bankDB",
	                "root",
	                "root"
	        );
	    }

	 
}
