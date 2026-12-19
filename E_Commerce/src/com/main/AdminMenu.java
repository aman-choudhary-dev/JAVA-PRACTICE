package com.main;
import java.util.InputMismatchException;
import java.util.Scanner;

import com.service.CustomerService;
import com.service.ProductService;

public class AdminMenu {
	static void menu(Scanner sc) {
		int n = 0;
		do {
			System.out.println("====================");
			System.out.println("==== ADMIN MENU ====");
			System.out.println("====================");
			System.out.println("1. Add Product\n" + "2. View Product\n" + "3. Search Product\n" + "4. Update Product\n"
					+ "5. Delete Product\n" + "6. View Customer\n" + "7. View All Order\n" + "8. Exit");
			try {
			n= sc.nextInt();
			switch (n) {
			case 1:
				ProductService.addProduct(sc);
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
				//View All Orders
				break;
			case 8:
				System.out.println("=== Exiting Admin Menu ===");
				break;
			}
			}catch(InputMismatchException e) {
				System.out.println("Enter valid No");
				sc.next();
			}
		} while (n != 8);
	}
}
