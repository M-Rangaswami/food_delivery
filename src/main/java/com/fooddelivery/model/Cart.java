package com.fooddelivery.model;

import java.util.HashMap;
import java.util.Map;

public class Cart {
	Map<Integer,CartItem> items;

	public Cart() {
		items =new HashMap<Integer,CartItem>();
	}

	public Map<Integer, CartItem> getItems() {
		return items;
	}

	public void addItem(CartItem cartItem) {
		
		int menuID = cartItem.getMenuID();
		if(items.containsKey(menuID)) {
			CartItem existingCartItem = items.get(menuID);
			existingCartItem.setQty(existingCartItem.getQty()+1);
		}
		else {
			items.put(menuID, cartItem);
		}
	}

	public void updateItem(int menuID, int quantity) {
		if(items.containsKey(menuID)) {
			CartItem cartItem = items.get(menuID);
			if(quantity<1) {
				items.remove(menuID);
			}
			else {
				cartItem.setQty(quantity);
				items.put(menuID, cartItem);
			}
			
			
		}
		
	}

	public void remove(int menuID) {
		// TODO Auto-generated method stub
		items.remove(menuID);
		
	}


	
	
}
