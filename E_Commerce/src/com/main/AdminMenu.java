package com.main;
import java.util.InputMismatchException;
import java.util.Scanner;

import com.exception.InvalidQuantityException;
import com.service.CustomerService;
import com.service.OrderService;
import com.service.ProductService;

public class AdminMenu {
	static void menu(Scanner sc) {
		int n = 0;
		do {
			System.out.println();
			System.out.println("+------------------------------------------------+");
			System.out.println("|                  ADMIN PORTAL                  |");
			System.out.println("+------------------------------------------------+");
			System.out.println("|                   ADMIN MENU                   |");
			System.out.println("+------------------------------------------------+");
			System.out.println("|                                                |");
			System.out.println("|    [1]  Add Product                            |");
			System.out.println("|    [2]  View Products                          |");
			System.out.println("|    [3]  Search Product                         |");
			System.out.println("|    [4]  Update Product                         |");
			System.out.println("|    [5]  Delete Product                         |");
			System.out.println("|    [6]  View Customers                         |");
			System.out.println("|    [7]  View All Orders                        |");
			System.out.println("|    [8]  Exit                                   |");
			System.out.println("|                                                |");
			System.out.println("+------------------------------------------------+");
			System.out.print("  Enter your choice : ");
			try {
			n= sc.nextInt();
			switch (n) {
			case 1:
				try {
				    ProductService.addProduct(sc);
				} catch (InvalidQuantityException e) {
				    System.out.println();
				    System.out.println("+------------------------------------------------+");
				    System.out.println("|              INVALID QUANTITY                 |");
				    System.out.println("+------------------------------------------------+");
				    System.out.println("|   Please enter a valid product quantity.      |");
				    System.out.println("+------------------------------------------------+");

				    ProductService.addProduct(sc);
				} catch (InputMismatchException e) {
					System.out.println();
					System.out.println("+------------------------------------------------+");
					System.out.println("|                  INVALID INPUT                 |");
					System.out.println("+------------------------------------------------+");
				}
				break;
			case 2:
				ProductService.viewProducts();
				break;
			case 3:
				ProductService.searchProduct(sc);
				break;
			case 4:
				ProductService.updateProduct(sc);
				break;
			case 5:
				ProductService.deleteProduct(sc);
				break;
			case 6:
				CustomerService.viewCustomers();
				break;
			case 7:
				OrderService.showOrder();
				break;
			case 8:
				System.out.println();
				System.out.println("+------------------------------------------------+");
				System.out.println("|                                                |");
				System.out.println("|              ADMIN SESSION ENDED               |");
				System.out.println("|                                                |");
				System.out.println("|          Returning to Main Menu...             |");
				System.out.println("|                                                |");
				System.out.println("+------------------------------------------------+");
				break;
			default :System.out.println();
			System.out.println("+------------------------------------------------+");
			System.out.println("|                  INVALID INPUT                 |");
			System.out.println("+------------------------------------------------+");
			System.out.println("|       Please enter a valid menu option!        |");
			System.out.println("+------------------------------------------------+");
			break;
			}
			
			}catch(InputMismatchException e) {
				System.out.println();
				System.out.println("+------------------------------------------------+");
				System.out.println("|                  INVALID INPUT                 |");
				System.out.println("+------------------------------------------------+");
				System.out.println("|       Please enter a valid menu option!        |");
				System.out.println("+------------------------------------------------+");
				sc.next();
			}
		} while (n != 8);
	}
}
