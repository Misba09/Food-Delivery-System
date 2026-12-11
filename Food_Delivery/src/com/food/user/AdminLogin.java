
package com.food.user;

import java.util.Scanner;

import com.food.dao.AdminDao;
import com.food.dao.AdminDaoImp;
import com.food.dto.Admin;

public class AdminLogin {

    public static void adminLogin() {

        Scanner sc = new Scanner(System.in);

        System.out.println("\n >>> ADMIN LOGIN <<<");

        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        AdminDao dao = new AdminDaoImp();

        Admin a = dao.adminLogin(username, password);

        if (a != null) {

            System.out.println("\nWelcome Admin, " + a.getAdminName() + "!");
            System.out.println("Admin Login Successful.");

            while (true) {

                System.out.println("\n >>> ADMIN MENU <<<");
                System.out.println("1. View All Food Items");
                System.out.println("2. Add Food Items");
                System.out.println("3. Delete Food Item");
                System.out.println("4. Logout");

                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        ViewFood.viewFood();
                        break;

                    case 2:
                        AddFood.addFoodItem();
                        break;

                    case 3:
                        DeleteFood.deleteFoodItem();
                        break;

                    case 4:
                        System.out.println("Admin Logged Out Successfully!");
                        return;

                    default:
                        System.out.println("Invalid Choice! Try Again.");
                }
            }

        } else {
            System.out.println("Invalid Admin Username or Password!");
        }
    }
}
