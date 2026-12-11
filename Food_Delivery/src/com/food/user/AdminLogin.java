package com.food.user;

import java.util.Scanner;

import com.food.dao.AdminDaoImp;
import com.food.dto.Admin;

public class AdminLogin {

    public static void adminLogin() {

        Scanner sc = new Scanner(System.in);

        System.out.println("\n===== ADMIN LOGIN =====");

        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        AdminDaoImp dao = new AdminDaoImp();

        Admin a = dao.adminLogin(username, password);

        if (a != null) {

            System.out.println("\nWelcome Admin, " + a.getAdminName() + "!");

            System.out.println("Admin Login Successful.");

        } else {

            System.out.println("Invalid Admin Username or Password!");

        }
    }
}