package com.food.dao;

import java.util.ArrayList;
import com.food.dto.Food_Item;

public interface FoodDao {

    ArrayList<Food_Item> getAllAvailableFood();
    
    boolean addFoodItem(Food_Item f);

    boolean deleteFoodItem(int foodId);
}