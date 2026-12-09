package com.food.user;

import java.sql.Connection;
import java.util.Scanner;

import com.food.connectors.DBConnection;

public class Main {
	
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		
		Connection con = DBConnection.getConnection();
		
		if(con != null) {
			System.out.println("DB is ready...");
		}else {
			System.out.println("DB Connection if failed...");
		}
	}

}
