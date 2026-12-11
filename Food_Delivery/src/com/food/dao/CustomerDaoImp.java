
package com.food.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.food.connectors.DBConnection;
import com.food.dto.Customer;

public class CustomerDaoImp implements CustomerDao {

    Connection con = null;

    // Connection object creation during object creation
    public CustomerDaoImp() {
        this.con = DBConnection.getConnection();
    }

    // 1. Register a new customer
    @Override
    public boolean registerCustomer(Customer c) {

        String query = "INSERT INTO customers VALUES (0,?, ?, ?, ?, ?)";

        // interface 
        PreparedStatement ps = null;
        int res = 0;

        try {
            ps = con.prepareStatement(query);

            ps.setString(1, c.getName());
            ps.setString(2, c.getEmail());
            ps.setString(3, c.getPassword());
            ps.setString(4, String.valueOf(c.getPhone()));
            ps.setString(5, c.getAddress());

            res = ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        if (res > 0)
            return true;
        else
            return false;
    }

    // 2. Customer Login
    @Override
    public Customer customerLogin(String email, String password) {

        String query = "SELECT * FROM customers "
                + "WHERE email = ? AND password = ?";

        PreparedStatement ps = null;
        ResultSet rs = null;
        Customer c = null;

        try {
            ps = con.prepareStatement(query);

            ps.setString(1, email);
            ps.setString(2, password);

            rs = ps.executeQuery();

            if (rs.next()) {

                c = new Customer();

                c.setCustomerId(rs.getInt("customer_id"));
                c.setName(rs.getString("name"));
                c.setEmail(rs.getString("email"));
                c.setPhone(rs.getLong("phone"));
                c.setAddress(rs.getString("address"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return c;
    }

}
