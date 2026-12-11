
package com.food.user;

import java.util.Scanner;

import com.food.dao.CustomerDao;
import com.food.dao.CustomerDaoImp;
import com.food.dto.Customer;

public class Login {

    public static void login() {
    	
    	 CustomerDao dao = new CustomerDaoImp();

        Scanner sc = new Scanner(System.in);

        System.out.println("\n>>> CUSTOMER LOGIN <<<");

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        Customer c = dao.customerLogin(email, password);

        if (c != null) {

            System.out.println("\nWelcome, " + c.getName() + "!");
            
            while (true) {

                System.out.println("\n>>> CUSTOMER MENU <<<");
                System.out.println("\n >>> CUSTOMER MENU <<<");
                System.out.println("1. View Food Items");
                System.out.println("2. Logout");

                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();

                switch (choice) {

                case 1:
                    ViewFood.viewFood();
                    break;

                case 2:
                    System.out.println("Customer logged out successfully.");
                    return;

                default:
                    System.out.println("Enter a valid choice.");
                }
            }

        } else {
            System.out.println("Invalid email or password!");
        }
    }
}
