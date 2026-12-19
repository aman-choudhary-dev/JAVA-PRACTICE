package com.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.model.CartItem;
import com.model.Customer;
import com.model.Product;
import com.repository.CartRepository;
import com.repository.ProductRepository;

public class CartService {
	public static void addProduct(Scanner sc , Customer customer) {
		List<CartItem> list = new ArrayList<CartItem>();
		int n = 0;
		do {
			System.out.println("============================");
			System.out.println("     Adding Product         ");
			System.out.println("1. Add Product \n2. Exit");
			n = sc.nextInt();
			switch (n) {
			case 1: addInList(list ,sc);
				break;
			case 2:System.out.println("Prodcts Got Added To The Cart");
				break;
			default : System.out.println("enter valid no");
				break;
			}
		}while(n!= 2);
		CartRepository.cartItems.put(customer.getCustomerId(), list);
	}

	static void addInList(List<CartItem> list , Scanner sc) {
		System.out.println("Enter Product ID");
		int id = sc.nextInt();
		for(Product p : ProductRepository.productList) {
			if(p.getProductId() == id) {
				System.out.println("Enter no. of quantity");
				int quantity = sc.nextInt();
				list.add(new CartItem(p.getProductId(), p.getProductName(), p.getPrice(), quantity, quantity*p.getPrice()));
			}
		}
	}

	public static void viewCart(Customer customer) {
		CartRepository.viewCart(customer);
	}

	public static void removeFromList(Customer customer  , Scanner sc) {
		System.out.println("      CART ITEMS       ");
		viewCart(customer);
		System.out.println("Enter ID of product you want to remove ");
		int id = sc.nextInt();
		CartRepository.removeProduct(id ,  customer);
		System.out.println("      CART ITEMS          ");
		viewCart(customer);
	
	}
	
}
