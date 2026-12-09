package com.food.dto;

import java.math.BigDecimal;

public class Order_Item {
	
	private int order_item_id;
	private int order_id;
	private int food_id;
	private int quantity;
	private BigDecimal price;
	private BigDecimal subtotal;
	public int getOrder_item_id() {
		return order_item_id;
	}
	public void setOrder_item_id(int order_item_id) {
		this.order_item_id = order_item_id;
	}
	public int getOrder_id() {
		return order_id;
	}
	public void setOrder_id(int order_id) {
		this.order_id = order_id;
	}
	public int getFood_id() {
		return food_id;
	}
	public void setFood_id(int food_id) {
		this.food_id = food_id;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public BigDecimal getPrice() {
		return price;
	}
	public void setPrice(BigDecimal price) {
		this.price = price;
	}
	public BigDecimal getSubtotal() {
		return subtotal;
	}
	public void setSubtotal(BigDecimal subtotal) {
		this.subtotal = subtotal;
	}
	@Override
	public String toString() {
		return "Order_Item [order_item_id=" + order_item_id + ", order_id=" + order_id + ", food_id=" + food_id
				+ ", quantity=" + quantity + ", price=" + price + ", subtotal=" + subtotal + "]";
	}
	
	
	

}
