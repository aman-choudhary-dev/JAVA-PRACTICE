package com.service;

import java.util.Scanner;

import com.exception.InvalidQuantityException;
import com.exception.ProductNotFoundException;
import com.model.Product;
import com.repository.ProductRepository;

public class ProductService {

	static int productIdNo = 111;

	public static void addProduct(Scanner sc) {

		int productId = productIdNo++;

		System.out.println();
		System.out.println("+------------------------------------------------+");
		System.out.println("|                  ADD PRODUCT                   |");
		System.out.println("+------------------------------------------------+");

		System.out.print("  Enter Product Name       : ");
		String productName = sc.next();

		System.out.print("  Enter Product Category   : ");
		String category = sc.next();

		System.out.print("  Enter Product Price      : ");
		int price = sc.nextInt();

		System.out.print("  Enter Available Stock    : ");
		int quantity = sc.nextInt();
		if(quantity < 1) {
			throw new InvalidQuantityException("Giving Negative Numbers ");
		}

		System.out.print("  Enter Brand Name         : ");
		String brand = sc.next();

		ProductRepository.productList.add(new Product(productId, productName, category, price, quantity, brand));

		System.out.println();
		System.out.println("+------------------------------------------------+");
		System.out.println("|             PRODUCT ADDED SUCCESSFULLY         |");
		System.out.println("+------------------------------------------------+");
		System.out.println("|  Product ID : " + productId);
		System.out.println("|  Product Name : " + productName);
		System.out.println("+------------------------------------------------+");
	}

	public static void viewProducts() {

		System.out.println();
		System.out.println("+------------------------------------------------+");
		System.out.println("|                  PRODUCT LIST                  |");
		System.out.println("+------------------------------------------------+");

		ProductRepository.viewList();
	}

	public static void searchProduct(Scanner sc) {

		System.out.println();
		System.out.println("+------------------------------------------------+");
		System.out.println("|                 SEARCH PRODUCT                 |");
		System.out.println("+------------------------------------------------+");

		System.out.print("  Enter Product ID : ");
		int id = sc.nextInt();
		try {
		    ProductRepository.searchList(id);
		} catch (ProductNotFoundException e) {
			System.out.println();
		    System.out.println("+------------------------------------------------+");
		    System.out.println("|               PRODUCT NOT FOUND               |");
		    System.out.println("+------------------------------------------------+");
		    System.out.println("|     Please check the Product ID and try again. |");
		    System.out.println("+------------------------------------------------+");
		}finally {
			System.out.println();
			System.out.println("+------------------------------------------------+");
			System.out.println("|                 SEARCH COMPLETED              |");
			System.out.println("+------------------------------------------------+");
		}
	}

	public static void updateProduct(Scanner sc) {

		System.out.println();
		System.out.println("+------------------------------------------------+");
		System.out.println("|                 UPDATE PRODUCT                 |");
		System.out.println("+------------------------------------------------+");

		System.out.print("  Enter Product ID : ");
		int id = sc.nextInt();

		System.out.print("  Enter New Price  : ");
		int price = sc.nextInt();
		try {
			ProductRepository.updateList(id, price);
		} catch (ProductNotFoundException e) {
			System.out.println();
		    System.out.println("+------------------------------------------------+");
		    System.out.println("|               PRODUCT NOT FOUND               |");
		    System.out.println("+------------------------------------------------+");
		    System.out.println("|     Please check the Product ID and try again. |");
		    System.out.println("+------------------------------------------------+");
		}
	}

	public static void deleteProduct(Scanner sc) {

		System.out.println();
		System.out.println("+------------------------------------------------+");
		System.out.println("|                 DELETE PRODUCT                 |");
		System.out.println("+------------------------------------------------+");

		System.out.print("  Enter Product ID : ");
		int id = sc.nextInt();
		try {
			ProductRepository.deleteList(id);
		} catch (ProductNotFoundException e) {
			System.out.println();
		    System.out.println("+------------------------------------------------+");
		    System.out.println("|               PRODUCT NOT FOUND               |");
		    System.out.println("+------------------------------------------------+");
		    System.out.println("|     Please check the Product ID and try again. |");
		    System.out.println("+------------------------------------------------+");
		}
		
	}
}