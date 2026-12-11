
package com.food.user;

import java.util.Scanner;

import com.food.dao.FoodDaoImp;

public class DeleteFood {

    public static void deleteFoodItem() {

        Scanner sc = new Scanner(System.in);

        System.out.println("\n===== DELETE FOOD ITEM =====");

        System.out.print("Enter Food ID to Delete: ");
        int foodId = sc.nextInt();

        FoodDaoImp dao = new FoodDaoImp();

        boolean status = dao.deleteFoodItem(foodId);

        if (status) {
            System.out.println("Food Item Deleted Successfully!");
        } else {
            System.out.println("Food Item Not Found or Unable to Delete!");
        }
    }
}
