package com.food.connectors;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
	
	public static Connection getConnection() {
		String url = "jdbc:mysql://localhost:3306/food_delivery_db";
		String user = "root";
		String pass = "1234";
		Connection con = null;

		try {

			Class.forName("com.mysql.cj.jdbc.Driver");

			con = DriverManager.getConnection(url, user, pass);
			
			System.out.println("DB Connected Succesfully....S");

		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();

		}
		return con;
	}


}
