package com.main;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Menu {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = 0;
		while (n != 3) {
			System.out.println("\n");
			System.out.println("================================================");
			System.out.println("           🛒 E-COMMERCE SYSTEM               ");
			System.out.println("================================================");
			System.out.println("                 MAIN MENU                      ");
			System.out.println("------------------------------------------------");
			System.out.println("   [1]  Admin Portal");
			System.out.println("   [2]  Customer Portal");
			System.out.println("   [3]  Exit Application");
			System.out.println("------------------------------------------------");
			System.out.print("   Enter your choice : ");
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
					System.out.println();
					System.out.println("+------------------------------------------------+");
					System.out.println("|                                                |");
					System.out.println("|             APPLICATION CLOSED                 |");
					System.out.println("|                                                |");
					System.out.println("|          Thank you for shopping with us!       |");
					System.out.println("|                                                |");
					System.out.println("+------------------------------------------------+");
					break;
				}
				default : System.out.println();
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
				System.out.println("|                  INVALID INPUT                |");
				System.out.println("+------------------------------------------------+");
				System.out.println("|       Please enter a valid menu option!        |");
				System.out.println("+------------------------------------------------+");// will give an warning 
				sc.next(); // this line will consume the wrong input given by the user
			}
		}

	}
}
