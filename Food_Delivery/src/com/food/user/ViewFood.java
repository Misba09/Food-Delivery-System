package com.food.user;

import java.util.ArrayList;

import com.food.dao.FoodDao;
import com.food.dao.FoodDaoImp;
import com.food.dto.Food_Item;

public class ViewFood {

    public static void viewFood() {

        FoodDao dao = new FoodDaoImp();

        ArrayList<Food_Item> foodList = dao.getAllAvailableFood(); // List of food item it will return

        System.out.println("\n>>> AVAILABLE FOOD ITEMS <<<");

        if (foodList.isEmpty()) {

            System.out.println("No food items available.");

        } else {

            for (Food_Item f : foodList) {

                System.out.println("..................................");
                System.out.println("Food ID     : " + f.getFood_id());
                System.out.println("Food Name   : " + f.getFood_name());
                System.out.println("Description : " + f.getDescription());
                System.out.println("Price       : " + f.getPrice());
                System.out.println("Category    : " + f.getCategory());

            }

            System.out.println("..................................");
        }
    }
}