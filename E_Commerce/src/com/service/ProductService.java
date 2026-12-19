package com.service;

import java.util.Scanner;

import com.model.Product;
import com.repository.ProductRepository;

public class ProductService {
	static int productIdNo = 111;

	public static void addProduct(Scanner sc) {
		int productId = productIdNo++;
		System.out.println("Enter Product Name");
		String productName = sc.next();
		System.out.println("Enter Product Category");
		String category = sc.next();
		System.out.println("Enter Product Price");
		int price = sc.nextInt();
		System.out.println("Enter the amount of stock you have");
		int quantity = sc.nextInt();
		System.out.println("Enter Brand Name");
		String brand = sc.next();
		ProductRepository.productList.add( new Product(productId, productName, category, price, quantity, brand));
		System.out.println("Product Got Added To The List");

	}
	public static void viewProducts() {
		ProductRepository.viewList();
	}
	public static void searchProduct(Scanner sc) {
		System.out.println("Enter ID of Product");
		int id = sc.nextInt();
		ProductRepository.searchList(id);
	}
	public static void updateProduct(Scanner sc) {
		System.out.println("Enter ID of Product");
		int id = sc.nextInt();
		System.out.println("Enter New Price");
		int price  = sc.nextInt();
		ProductRepository.updateList(id, price);
		
	}
	public static void deleteProduct(Scanner sc) {
		System.out.println("Enter Product ID");
		int id = sc.nextInt();
		ProductRepository.deleteList(id);
	}
}
