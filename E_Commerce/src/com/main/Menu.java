package com.main;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Menu {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = 0;
		while (n != 3) {
			System.out.println("======================================");
			System.out.println("======= Welcome To E- Commerce =======");
			System.out.println("======================================");
			System.out.println("1. Admin \n2. Customer \n3. Exit ");
			try {
				n = sc.nextInt();
				switch (n) {
				case 1: {
					AdminMenu.menu(sc);
					break;
				}
				case 2: {
					CustomerMenu.customerMenu(sc);
					break;
				}
				case 3: {
					System.out.println("=== Application Closed ===");
					break;
				}
				}
			} catch (InputMismatchException e) {
				System.out.println("Enter valid integer between 1-3 ");// will give an warning 
				sc.next(); // this line will consume the wrong input given by the user
			}
		}

	}
}
