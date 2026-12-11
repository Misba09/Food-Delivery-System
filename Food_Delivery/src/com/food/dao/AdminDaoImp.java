package com.food.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.food.connectors.DBConnection;
import com.food.dto.Admin;

public class AdminDaoImp implements AdminDao {

    Connection con = null;

    public AdminDaoImp() {
        this.con = DBConnection.getConnection();
    }

    @Override
    public Admin adminLogin(String username, String password) {

        String query = "SELECT * FROM admin WHERE username = ? AND password = ?";

        PreparedStatement ps = null;
        ResultSet rs = null;

        Admin a = null;

        try {

            ps = con.prepareStatement(query);

            ps.setString(1, username);
            ps.setString(2, password);

            rs = ps.executeQuery();

            if (rs.next()) { // to traverse

                a = new Admin();

                a.setAdminId(rs.getInt("admin_id"));
                a.setAdminName(rs.getString("admin_name"));
                a.setUsername(rs.getString("username"));
                a.setPassword(rs.getString("password"));

            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return a;
    }
}