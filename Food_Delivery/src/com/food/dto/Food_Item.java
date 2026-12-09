package com.food.dto;

import java.math.BigDecimal;

public class Food_Item {
	
	private int food_id;
	private String food_name;
	private String description;
	private BigDecimal price;
	private String category;
	private boolean availablity;
	
	public int getFood_id() {
		return food_id;
	}
	public void setFood_id(int food_id) {
		this.food_id = food_id;
	}
	public String getFood_name() {
		return food_name;
	}
	public void setFood_name(String food_name) {
		this.food_name = food_name;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public BigDecimal getPrice() {
		return price;
	}
	public void setPrice(BigDecimal price) {
		this.price = price;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public boolean isAvailablity() {
		return availablity;
	}
	public void setAvailablity(boolean availablity) {
		this.availablity = availablity;
	}
	@Override
	public String toString() {
		return "Food_Item [food_id=" + food_id + ", food_name=" + food_name + ", description=" + description
				+ ", price=" + price + ", category=" + category + ", availablity=" + availablity + "]";
	}
	
	
	
	
	
	

}
