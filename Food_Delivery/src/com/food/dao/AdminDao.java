package com.food.dao;

import com.food.dto.Admin;

public interface AdminDao {

    Admin adminLogin(String username, String password);
}