package com.Student_Management_System;

import java.util.Scanner;

public class Driver {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = 0;
		while(n != 6) {
			System.out.println("===== STUDENT MANAGEMENT =====\r\n"
					+ "\r\n"
					+ "1. Register Student\r\n"
					+ "2. Display All Students\r\n"
					+ "3. Search Student By ID\r\n"
					+ "4. Remove Student\r\n"
					+ "5. Display All Emails\r\n"
					+ "6. Exit");
			n =sc.nextInt();
			switch (n) {
			case 1:
				StudentUIController.doRegistration(sc);
				break;
			case 2:
				StudentManager.displayAllStudents();
				break;
			case 3:
				StudentUIController.searching(sc);
				break;
			case 4:
				StudentUIController.removeStudent(sc);
				break;
			case 5:
				StudentManager.displayUniqueEmails();
				break;
			default:
				break;
			}
		}
	}
}
