package com.food.user;

import java.util.Scanner;

import com.food.dao.FoodDao;
import com.food.dao.FoodDaoImp;
import com.food.dto.Food_Item;

public class AddFood {

    public static void addFoodItem() {
    	
    	Food_Item f = new Food_Item();
    	
    	 FoodDao dao = new FoodDaoImp();

        Scanner sc = new Scanner(System.in);

        System.out.println("\n>>> ADD FOOD ITEM <<<");

        System.out.print("Enter Food Name: ");
        f.setFood_name(sc.nextLine());

        System.out.print("Enter Description: ");
        f.setDescription(sc.nextLine());

        System.out.print("Enter Price: ");
        f.setPrice(sc.nextBigDecimal());
        sc.nextLine();

        System.out.print("Enter Category: ");
        f.setCategory(sc.nextLine());
       
        f.setAvailablity(true);

        // Call your DAO insert method here
        boolean status = dao.addFoodItem(f);

        if (status) {
            System.out.println("Food Item Added Successfully");
        } else {
            System.out.println("Unable to Add Food Item");
        }
    }
}
