
package com.food.user;

import java.util.Scanner;

import com.food.dao.CustomerDaoImp;
import com.food.dao.CustomerDao;
import com.food.dto.Customer;

public class Signup {

    public static void signup() {
    	
    	Customer c = new Customer();

        Scanner sc = new Scanner(System.in);

        System.out.println("\n>>> CUSTOMER SIGNUP <<<");

        System.out.print("Enter Name: ");
        c.setName(sc.next());

        System.out.print("Enter Email: ");
        c.setEmail(sc.next());

        System.out.print("Enter Password: ");
        c.setPassword(sc.next());

        System.out.print("Enter Phone: ");
        c.setPhone(sc.nextLong());
        sc.nextLine();

        System.out.print("Enter Address: ");
        c.setAddress(sc.nextLine());

        CustomerDao dao = new CustomerDaoImp();

        boolean result = dao.registerCustomer(c);

        if (result) {
            System.out.println("Customer registered successfully!");
        } else {
            System.out.println("Customer registration failed!");
        }
    }
}
