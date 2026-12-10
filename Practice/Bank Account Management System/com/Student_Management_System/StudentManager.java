package com.Student_Management_System;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class StudentManager {
	static List<Student> list = new ArrayList<Student>();
	static Set<String> emails = new HashSet<>();

	static void doRegister(Student student) {
		String email = student.getEmail();
		if (emails.contains(student.getEmail())) {
			throw new DuplicateEmailException("Email already Registered");
		} else if (student.getAge() < 16) {
			throw new InvalidAgeException("Student Below 16 Can't be registered");
		} else {
			emails.add(email);
			list.add(student);
			System.out.println("Student got Registered");
		}
	}

	static void displayAllStudents() {
		for (Student s : list) {
			System.out.println(s.toString());
			;
		}
	}

	static void searchById(int id) {
		boolean foundId = false;
		for (Student s : list) {
			if (s.getId() == id) {
				foundId = true;
				s.toString();
				return;
			}
		}
		if(foundId == false) {
			throw new StudentNotFoundException("Student Not Found On The List");			
		}
	}

	static void removeStudent(int id) {
		for (Student s : list) {
			if (s.getId() == id) {
				emails.remove(s.getEmail());
				list.remove(s);
			}
		}
		throw new StudentNotFoundException("Couldn't found the student");
	}

	static void displayUniqueEmails() {
		for (String mail : emails) {
			System.out.println(mail);
		}
	}
}
