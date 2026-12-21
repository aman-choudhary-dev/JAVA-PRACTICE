package com.repository;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import com.exception.ProductNotFoundException;
import com.model.*;

public class ProductRepository {
	public static List<Product> productList = new ArrayList<Product>();

	static {
		productList.add(new Product(101, "iPhone 15", "Electronics", 65000, 10, "Apple"));
		productList.add(new Product(102, "Galaxy S24", "Electronics", 72000, 15, "Samsung"));
		productList.add(new Product(103, "MacBook Air", "Laptop", 95000, 5, "Apple"));
		productList.add(new Product(104, "ThinkPad E14", "Laptop", 68000, 8, "Lenovo"));
		productList.add(new Product(105, "Sony WH-1000XM5", "Headphones", 25000, 20, "Sony"));
		productList.add(new Product(106, "AirPods Pro", "Accessories", 22000, 12, "Apple"));
		productList.add(new Product(107, "Dell Monitor", "Monitor", 18000, 7, "Dell"));
		productList.add(new Product(108, "Logitech MX Master 3S", "Accessories", 9500, 25, "Logitech"));
		productList.add(new Product(109, "Canon EOS R50", "Camera", 75000, 4, "Canon"));
		productList.add(new Product(110, "Samsung T7 SSD", "Storage", 8500, 30, "Samsung"));
	}

	public static void viewList() {
		Iterator<Product> itr = productList.iterator();
		while (itr.hasNext()) {
			System.out.println(itr.next());
		}
	}

	public static void searchList(int id) throws ProductNotFoundException {
		Iterator<Product> itr = productList.iterator();
		while (itr.hasNext()) {
			if (itr.next().getProductId() == id) {
				System.out.println(itr.next());
			}
		}
//		for(Product p : productList) {
//			if(p.getProductId() == id) {
//				System.out.println(p);
//				
//			}else {
//				throw new ProductNotFoundException("Product not found! Please check the Product ID."); // will throw an exception called method need to handle it
//			}
//		}

	}

	public static void updateList(int id, int price) throws ProductNotFoundException {
		boolean ifFound = false;
		Iterator<Product> itr = productList.iterator();
		while (itr.hasNext()) {
			Product p = itr.next();
			if (p.getProductId() == id) {
			    p.setPrice(price);

			    System.out.println();
			    System.out.println("+------------------------------------------------+");
			    System.out.println("|              PRODUCT UPDATED                   |");
			    System.out.println("+------------------------------------------------+");
			    System.out.println("|       Product price updated successfully!      |");
			    System.out.println("+------------------------------------------------+");

			    ifFound = true;
			}
		}
		if (ifFound == false) {
			throw new ProductNotFoundException("Product not found! Please check the Product ID.");
		}
	}

	public static void deleteList(int id) throws ProductNotFoundException {
		boolean ifFound = false;
		Iterator<Product> itr = productList.iterator();
		while (itr.hasNext()) {
			Product p = itr.next();
			if (p.getProductId() == id) {
				itr.remove();
				System.out.println("Removed From the Product list");
				ifFound = true;
			}
		}
		if(!ifFound) {
			throw new ProductNotFoundException("Product not found! Please check the Product ID.");

		}
	}

	public static void searchList(String name) {
	
		Iterator<Product> itr = productList.iterator();
		while (itr.hasNext()) {
			Product p = itr.next();
			if (p.getProductName().equals(name)) {
				System.out.println();
			}
		}
	}
}
