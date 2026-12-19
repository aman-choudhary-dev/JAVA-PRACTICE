package com.main;

import java.util.InputMismatchException;
import java.util.Scanner;

import com.model.Customer;
import com.service.CartService;
import com.service.CustomerService;
import com.service.OrderService;
import com.service.ProductService;

public class CustomerMenu {
	public static boolean LOGGED_IN = false;
	public static Customer CURRENT_CUSTOMER;

	static void customerMenu(Scanner sc) {
		int n = 0;
		do {
			System.out.println("=======================");
			System.out.println("=== CUSTOMER MENU  ====");
			System.out.println("=======================");
			System.out.println("1. Register\n" + "2. Login\n" + "3. View Product\n" + "4. Search Product\n"
					+ "5. Add Product to Cart\n" + "6. View Cart\n" + "7. Remove Product FromCart\n"
					+ "8. Place Order\n" + "9. View My Orders\n" + "10. Cancel Orders\n" + "11. LogOut");
			try {
				n = sc.nextInt();
				switch (n) {
				case 1:
					if (LOGGED_IN == false) {
						CustomerService.doRegister(sc);
					} else {
						System.out.println("LogOut First");
					}
					break;
				case 2:
					if (LOGGED_IN == false) {
						CustomerService.login(sc);
					} else {
						System.out.println("LogOut First");
					}
					break;
				case 3:
					ProductService.viewProducts();
					break;
				case 4:
					ProductService.searchProduct(sc);
					break;
				case 5:
					if (LOGGED_IN == true) {
						CartService.addProduct(sc, CURRENT_CUSTOMER);
					} else {
						System.out.println("LogIn First");
					}
					break;
				case 6:
					if (LOGGED_IN == true) {
						CartService.viewCart(CURRENT_CUSTOMER);
					} else {
						System.out.println("LogIn First");
					}
					break;
				case 7:
					if (LOGGED_IN == true) {
						CartService.removeFromList(CURRENT_CUSTOMER, sc);
					} else {
						System.out.println("LogIn First");
					}
					break;
				case 8:
					if(LOGGED_IN == true) {
						OrderService.placeOrder(CURRENT_CUSTOMER);
					}else {
						System.out.println("Log In First");
					}
					break;
				case 9: 
					if(LOGGED_IN == true) {
						System.out.println("Customer ID: " + CURRENT_CUSTOMER.getCustomerId());
					    System.out.println("Cart size: " + CURRENT_CUSTOMER.inCart.size());
						OrderService.viewOrder(CURRENT_CUSTOMER);
					}else {
						System.out.println("Log In First");
					}
					break;
				case 11:
					LOGGED_IN = false;
					CURRENT_CUSTOMER = null;
					System.out.println("          LOGGED OUT        ");
					System.out.println("=== Exiting Customer Menu ===");
					break;
				}
			} catch (InputMismatchException e) {
				System.out.println("Enter valid no");
				sc.next();
			}
		} while (n != 11);
	}
}
