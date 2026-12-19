package com.repository;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import com.model.CartItem;
import com.model.Customer;

public class CartRepository {
	/**
	 * Integer storing customerID 
	 * list is storing the all the items in that particular Id cart
	 */
	public static Map<Integer, List<CartItem>> cartItems = new HashMap<Integer, List<CartItem>>();

	public static void viewCart(Customer customer) {
		Iterator<Map.Entry<Integer, List<CartItem>>> itr = cartItems.entrySet().iterator();
		while (itr.hasNext()) {
			Map.Entry<Integer, List<CartItem>> entry = itr.next();
			for(CartItem cartItem : entry.getValue()) {
				System.out.println(cartItem);
			}
		}
	}

	public static void removeProduct(int id, Customer customer) {
		Iterator<Map.Entry<Integer, List<CartItem>>> itr = cartItems.entrySet().iterator();
		while (itr.hasNext()) {
			Map.Entry<Integer, List<CartItem>> entry = itr.next();
			for(int i = 0 ; i < entry.getValue().size() ; i++) {
				if(entry.getValue().get(i).getProductId() == id) {
					entry.getValue().remove(i);
				}
			}
		}
		
	}
}
