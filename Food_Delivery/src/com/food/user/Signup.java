
package com.food.user;

import java.util.Scanner;

import com.food.dao.CustomerDaoImp;
import com.food.dto.Customer;

public class Signup {

    public static void signup() {

        Scanner sc = new Scanner(System.in);

        System.out.println("\n===== CUSTOMER SIGNUP =====");

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        System.out.print("Enter Phone: ");
        long phone = sc.nextLong();
        sc.nextLine();

        System.out.print("Enter Address: ");
        String address = sc.nextLine();

        Customer c = new Customer();

        c.setName(name);
        c.setEmail(email);
        c.setPassword(password);
        c.setPhone(phone);
        c.setAddress(address);

        CustomerDaoImp dao = new CustomerDaoImp();

        boolean result = dao.registerCustomer(c);

        if (result) {
            System.out.println("Customer registered successfully!");
        } else {
            System.out.println("Customer registration failed!");
        }
    }
}
