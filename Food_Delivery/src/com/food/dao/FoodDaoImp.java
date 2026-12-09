package com.food.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.food.connectors.DBConnection;
import com.food.dto.Food_Item;

public class FoodDaoImp implements FoodDao {

    Connection con = null;

    public FoodDaoImp() {
        this.con = DBConnection.getConnection();
    }

    @Override
    public ArrayList<Food_Item> getAllAvailableFood() {

        String query = "SELECT * FROM food_items WHERE availability = true";

        PreparedStatement ps = null;
        ResultSet rs = null;

        ArrayList<Food_Item> foodList = new ArrayList<>();

        try {

            ps = con.prepareStatement(query);

            rs = ps.executeQuery();

            while (rs.next()) {

                Food_Item f = new Food_Item();

                f.setFood_id(rs.getInt("food_id"));
                f.setFood_name(rs.getString("food_name"));
                f.setDescription(rs.getString("description"));
                f.setPrice(rs.getBigDecimal("price"));
                f.setCategory(rs.getString("category"));
                f.setAvailablity(rs.getBoolean("availability"));

                foodList.add(f);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return foodList;
    }
}