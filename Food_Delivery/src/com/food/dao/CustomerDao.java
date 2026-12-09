package com.food.dao;

import com.food.dto.Customer;

public interface CustomerDao {
	
	//Sign-up
    boolean registerCustomer(Customer customer);

    //Login
    Customer customerLogin(String email, String password);

}