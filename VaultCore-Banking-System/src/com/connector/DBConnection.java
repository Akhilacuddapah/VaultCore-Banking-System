package com.connector;

import java.sql.*;

public class DBConnection {
	static Connection con=null;
	public final static String url="jdbc:mysql://localhost:3306/Account";
	public final static String username="root";
	public final static String pwd="root";
	static public  Connection getConnection() throws Exception{
		Class.forName("com.mysql.cj.jdbc.Driver");
		con= DriverManager.getConnection(url,username,pwd);
		return con;
	}
	
}
