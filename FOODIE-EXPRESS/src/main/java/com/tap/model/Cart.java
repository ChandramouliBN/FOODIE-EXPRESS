package com.tap.model;

import java.util.HashMap;
import java.util.Map;

public class Cart {
	private HashMap<Integer , CartItems> items= null;
	public Cart() {
		items = new HashMap<Integer, CartItems>();
	}
	public void addItem(CartItems cart) {
		int itemId = cart.getItemId();
		if(items.containsKey(itemId)) {
			CartItems cartItems = items.get(itemId);
			cartItems.setQuantity(cartItems.getQuantity()+ cart.getQuantity());
			
		}
		else {
			items.put(itemId, cart);
		}
	}
	public void removeItem(int itemId) {
	    items.remove(itemId);
	}

	public Map<Integer , CartItems> getItems() {
	    return items;
	}
	public void updateItem(int itemId , int quantity) {
		if(items.containsKey(itemId)) {
			if(quantity <= 0) {		
				removeItem(itemId);
			}
			else {
				CartItems c = items.get(itemId);
				c.setQuantity(quantity);

			}
			}
			
	}
	public void clear() {
	    items.clear();
	}

	
	
}
