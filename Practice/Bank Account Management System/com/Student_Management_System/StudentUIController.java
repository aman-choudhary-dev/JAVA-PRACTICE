package com.Student_Management_System;

import java.util.InputMismatchException;
import java.util.Scanner;

public class StudentUIController {
	/**
	 * will get the input from the user and call create an object of student and send it over the to the student manager class
	 * @param sc
	 * @throws DuplicateEmailException
	 * @throws InvalidAgeException
	 * @throws DuplicateStudentException
	 */
	static void doRegistration(Scanner sc)
			throws DuplicateEmailException, InvalidAgeException, DuplicateStudentException {
		System.out.println("Enter Email");
		String email = sc.next().toLowerCase();
		System.out.println("Enter name");
		String name = sc.next();
		System.out.println("Enter age");
		int age;
		try {
			age = sc.nextInt();

		} catch (InvalidAgeException e) {
			System.out.println("Below age 16 student not allowed to register");
			age = sc.nextInt();
		} catch (InputMismatchException e) {
			System.out.println("Enter valid age in Numbers");
			age = sc.nextInt();
		}
		System.out.println("Enter Registration Id");
		int id = sc.nextInt();
		try {
			StudentManager.doRegister(new Student(id, name, email, age));
		} catch (DuplicateEmailException e) {
			System.out.println("Duplicate Emails are not allowed");
		} catch (DuplicateStudentException e) {
			System.out.println("There already a student with the same registration id");
		} catch (Exception e) {
			System.out.println("Invalid Credentials");
		}
	}

	static void searching(Scanner sc) throws StudentNotFoundException {
		System.out.println("Enter Registration Id U Want To Search");
		int id = sc.nextInt();
		try {
			Student s = StudentManager.searchById(id);
		} catch (StudentNotFoundException e) {
			System.out.println("couldn't fetch the student details ");
		}
	}

	static void removeStudent(Scanner sc) throws StudentNotFoundException {
		System.out.println("Enter Registration Id U Want To Delete");
		int id = sc.nextInt();
		try {
			StudentManager.removeStudent(id);
		} catch (StudentNotFoundException e) {
			System.out.println("Student Information Not found ");
		}
	}
}
