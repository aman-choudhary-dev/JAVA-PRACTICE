package com.main;

import java.util.InputMismatchException;
import java.util.Scanner;

import com.exception.CustomerNotFoundException;
import com.exception.InsufficientStockException;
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
			System.out.println();
			System.out.println("+------------------------------------------------+");
			System.out.println("|                CUSTOMER PORTAL                 |");
			System.out.println("+------------------------------------------------+");
			System.out.println("|                 CUSTOMER MENU                  |");
			System.out.println("+------------------------------------------------+");
			System.out.println("|                                                |");
			System.out.println("|    [1]  Register                               |");
			System.out.println("|    [2]  Login                                  |");
			System.out.println("|    [3]  View Products                          |");
			System.out.println("|    [4]  Search Product                         |");
			System.out.println("|    [5]  Add Product to Cart                    |");
			System.out.println("|    [6]  View Cart                              |");
			System.out.println("|    [7]  Remove Product From Cart               |");
			System.out.println("|    [8]  Place Order                            |");
			System.out.println("|    [9]  View My Orders                         |");
			System.out.println("|    [10] Cancel Orders                          |");
			System.out.println("|    [11] Logout                                 |");
			System.out.println("|                                                |");
			System.out.println("+------------------------------------------------+");
			System.out.print("  Enter your choice : ");
			try {
				n = sc.nextInt();
				switch (n) {
				case 1:
					if (LOGGED_IN == false) {
						CustomerService.doRegister(sc);
					} else {
						System.out.println();
						System.out.println("+------------------------------------------------+");
						System.out.println("|                 ACCESS DENIED                 |");
						System.out.println("+------------------------------------------------+");
						System.out.println("|       Please logout first to continue!        |");
						System.out.println("+------------------------------------------------+");
					}
					break;
				case 2:
					if (LOGGED_IN == false) {
						try {
							CustomerService.login(sc);							
						}catch (CustomerNotFoundException e) {
							System.out.println();
					        System.out.println("+------------------------------------------------+");
					        System.out.println("|                  LOGIN FAILED                  |");
					        System.out.println("+------------------------------------------------+");
					        System.out.println("|       Invalid Customer ID or Customer Name.   |");
					        System.out.println("|              Please try again.                 |");
					        System.out.println("+------------------------------------------------+");
						}
					} else {
						System.out.println();
						System.out.println("+------------------------------------------------+");
						System.out.println("|                 ACCESS DENIED                 |");
						System.out.println("+------------------------------------------------+");
						System.out.println("|       Please logout first to continue!        |");
						System.out.println("+------------------------------------------------+");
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
						try {
						    CartService.addProduct(sc, CURRENT_CUSTOMER);
						} catch (InsufficientStockException e) {
						    System.out.println();
						    System.out.println("+------------------------------------------------+");
						    System.out.println("|              INSUFFICIENT STOCK                |");
						    System.out.println("+------------------------------------------------+");
						    System.out.println("|   Requested quantity exceeds available stock.  |");
						    System.out.println("|   Please enter a lower quantity.               |");
						    System.out.println("+------------------------------------------------+");
						} catch(InputMismatchException e) {
							System.out.println();
							System.out.println("+------------------------------------------------+");
							System.out.println("|                  INVALID INPUT                 |");
							System.out.println("+------------------------------------------------+");
						}
					} else {
						System.out.println();
						System.out.println("+------------------------------------------------+");
						System.out.println("|                 ACCESS DENIED                 |");
						System.out.println("+------------------------------------------------+");
						System.out.println("|       Please login first to continue!          |");
						System.out.println("+------------------------------------------------+");
					}
					break;
				case 6:
					if (LOGGED_IN == true) {
						CartService.viewCart(CURRENT_CUSTOMER);
					} else {
						System.out.println();
						System.out.println("+------------------------------------------------+");
						System.out.println("|                 ACCESS DENIED                 |");
						System.out.println("+------------------------------------------------+");
						System.out.println("|       Please login first to continue!          |");
						System.out.println("+------------------------------------------------+");
					}
					break;
				case 7:
					if (LOGGED_IN == true) {
						CartService.removeFromList(CURRENT_CUSTOMER, sc);
					} else {
						System.out.println();
						System.out.println("+------------------------------------------------+");
						System.out.println("|                 ACCESS DENIED                 |");
						System.out.println("+------------------------------------------------+");
						System.out.println("|       Please login first to continue!          |");
						System.out.println("+------------------------------------------------+");
					}
					break;
				case 8:
					if(LOGGED_IN == true) {
						OrderService.placeOrder(CURRENT_CUSTOMER);
					}else {
						System.out.println();
						System.out.println("+------------------------------------------------+");
						System.out.println("|                 ACCESS DENIED                 |");
						System.out.println("+------------------------------------------------+");
						System.out.println("|       Please login first to continue!          |");
						System.out.println("+------------------------------------------------+");
					}
					break;
				case 9: 
					if(LOGGED_IN == true) {
						OrderService.viewOrder(CURRENT_CUSTOMER);
					}else {
						System.out.println();
						System.out.println("+------------------------------------------------+");
						System.out.println("|                 ACCESS DENIED                 |");
						System.out.println("+------------------------------------------------+");
						System.out.println("|       Please login first to continue!          |");
						System.out.println("+------------------------------------------------+");
					}
					break;
				case 10: 
					if(LOGGED_IN == true) {
						OrderService.cancelOrder(CURRENT_CUSTOMER);
					}else {
						System.out.println();
						System.out.println("+------------------------------------------------+");
						System.out.println("|                 ACCESS DENIED                 |");
						System.out.println("+------------------------------------------------+");
						System.out.println("|       Please login first to continue!          |");
						System.out.println("+------------------------------------------------+");
					}
					break;
				case 11:
					LOGGED_IN = false;
					CURRENT_CUSTOMER = null;
					System.out.println();
					System.out.println("+------------------------------------------------+");
					System.out.println("|                  LOGGED OUT                    |");
					System.out.println("+------------------------------------------------+");
					System.out.println("|       You have successfully logged out.        |");
					System.out.println("|            Returning to Main Menu...           |");
					System.out.println("+------------------------------------------------+");
					break;
				default :
					System.out.println();
					System.out.println("+------------------------------------------------+");
					System.out.println("|                  INVALID INPUT                 |");
					System.out.println("+------------------------------------------------+");
					System.out.println("|       Please enter a valid menu option!        |");
					System.out.println("+------------------------------------------------+");
					break;
				}
			} catch (InputMismatchException e) {
				System.out.println();
				System.out.println("+------------------------------------------------+");
				System.out.println("|                  INVALID INPUT                 |");
				System.out.println("+------------------------------------------------+");
				System.out.println("|       Please enter a valid menu option!        |");
				System.out.println("+------------------------------------------------+");
				sc.next();
			}
		} while (n != 11);
	}
}
