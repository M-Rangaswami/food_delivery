package com.fooddelivery.model;

import java.math.BigDecimal;

public class CartItem {
	private int menuID;
	private int restaurantID;
	private String itemName;
	private BigDecimal price;
	private int qty;
	
	
	public CartItem() {
		
	}

	public CartItem(int menuID, int restaurantID, String itemName, BigDecimal price, int qty) {
		super();
		this.menuID = menuID;
		this.restaurantID = restaurantID;
		this.itemName = itemName;
		this.price = price;
		this.qty = qty;
	}

	public int getMenuID() {
		return menuID;
	}

	public void setMenuID(int menuID) {
		this.menuID = menuID;
	}

	public int getRestaurantID() {
		return restaurantID;
	}

	public void setRestaurantID(int restaurantID) {
		this.restaurantID = restaurantID;
	}

	public String getItemName() {
		return itemName;
	}

	public void setItemName(String itemName) {
		this.itemName = itemName;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}


	public int getQty() {
		return qty;
	}


	public void setQty(int qty) {
		this.qty = qty;
	}


	@Override
	public String toString() {
		return "CartItem [menuID=" + menuID + ", restaurantID=" + restaurantID + ", itemName=" + itemName + ", price="
				+ price + ", qty=" + qty + "]";
	}
	
	public BigDecimal getTotalPrice()
	{
		return BigDecimal.valueOf(qty).multiply(price);
	}
}
