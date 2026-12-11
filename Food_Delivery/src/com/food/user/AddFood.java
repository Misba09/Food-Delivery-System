
package com.food.user;

import java.math.BigDecimal;
import java.util.Scanner;

import com.food.dao.FoodDaoImp;
import com.food.dto.Food_Item;

public class AddFood {

    public static void addFoodItem() {

        Scanner sc = new Scanner(System.in);

        System.out.println("\n===== ADD FOOD ITEM =====");

        System.out.print("Enter Food Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Description: ");
        String description = sc.nextLine();

        System.out.print("Enter Price: ");
        BigDecimal price = sc.nextBigDecimal();
        sc.nextLine();

        System.out.print("Enter Category: ");
        String category = sc.nextLine();

        Food_Item f = new Food_Item();

        f.setFood_name(name);
        f.setDescription(description);
        f.setPrice(price);
        f.setCategory(category);
        f.setAvailablity(true);

        FoodDaoImp dao = new FoodDaoImp();

        // Call your DAO insert method here
        boolean status = dao.addFoodItem(f);

        if (status) {
            System.out.println("Food Item Added Successfully!");
        } else {
            System.out.println("Unable to Add Food Item!");
        }
    }
}
