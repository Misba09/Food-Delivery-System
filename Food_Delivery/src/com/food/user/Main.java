
package com.food.user;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== FOOD DELIVERY SYSTEM =====");
            System.out.println("1. Customer Signup");
            System.out.println("2. Customer Login");
            System.out.println("3. Admin Login");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {

            case 1:
                Signup.signup();
                break;


            case 2:
                Login.login();
                break;

            case 3:
//                AdminLogin.adminLogin();
                break;

            case 4:
                System.out.println("Thank you for using Food Delivery System!");
                sc.close();
                System.exit(0);
                break;

            default:
                System.out.println("Enter a valid choice.");
            }
        }
    }
}
