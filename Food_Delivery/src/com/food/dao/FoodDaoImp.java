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
        Food_Item f = null;

        ArrayList<Food_Item> foodList = new ArrayList<>();

        try {

            ps = con.prepareStatement(query);

            rs = ps.executeQuery();

            while (rs.next()) {

                 f = new Food_Item();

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

    @Override
    public boolean addFoodItem(Food_Item f) {

        boolean status = false;

        try {
            String query = "INSERT INTO food_items "
                    + "(food_name, description, price, category, availability) "
                    + "VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, f.getFood_name());
            ps.setString(2, f.getDescription());
            ps.setBigDecimal(3, f.getPrice());
            ps.setString(4, f.getCategory());
            ps.setBoolean(5, f.isAvailablity());

            int i = ps.executeUpdate();

            if (i > 0) {
                status = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    @Override
    public boolean deleteFoodItem(int foodId) {

        boolean status = false;

        try {
            String query = "DELETE FROM food_items WHERE food_id = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, foodId);

            int i = ps.executeUpdate();

            if (i > 0) {
                status = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }
}