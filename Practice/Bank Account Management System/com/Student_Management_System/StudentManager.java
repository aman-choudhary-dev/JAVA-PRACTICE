package com.Student_Management_System;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
/**
 * To manage the operation on student data and perform activity
 */
public class StudentManager {
	static List<Student> list = new ArrayList<Student>();
	static Set<String> emails = new HashSet<>();
	/**
	 * Main job is to register the student if all the credentials are correct and valid otherwise it will throw exception according to it
	 * @param student
	 */
	static void doRegister(Student student) {
		String email = student.getEmail();
		if (emails.contains(student.getEmail())) {
			throw new DuplicateEmailException("Email already Registered");
		} else if (student.getAge() < 16) {
			throw new InvalidAgeException("Student Below 16 Can't be registered");
		} else if (list.contains(student)) {
			throw new DuplicateStudentException("Duplicate student can't be registered");
		}
		else {
			emails.add(email);
			list.add(student);
			System.out.println("Student got Registered");
		}
	}
	/**
	 * will iterate over the list and print every single detail present on the list
	 */
	static void displayAllStudents() {
		for (Student s : list) {
			System.out.println(s.toString());
			;
		}
	}
	/**
	 * Will search inside the list by using the id of student if couldn't found it will throw an exception
	 * @param id
	 */
	static Student searchById(int id) {
		boolean foundId = false;
		for (Student s : list) {
			if (s.getId() == id) {
				foundId = true;
				System.out.println(s.toString());
				return s;
			}
		}
		if (foundId == false) {
			throw new StudentNotFoundException("Student Not Found On The List");
		}
		return null;
	}
	/**
	 * To remove student data from the list using Id
	 * and to remove the current email from the Set so that it can be registered again
	 * 
	 * Here we have used an iterator to safely remove element from the list without getting ConcurrentModificationException
	 * @param id
	 */
	static void removeStudent(int id) {
		boolean foundId = false;
		Iterator <Student> itr = list.iterator();
		while(itr.hasNext()) {
			if(itr.next().getId() == id) {
				itr.remove();
				foundId = true;
				System.out.println("ID Deleted");
			}
		}
		if (foundId == false) {
			throw new StudentNotFoundException("Couldn't found the student");
		}
	}
	/**
	 * Will iterate over the hashSet which store only the unique email of the registered student
	 */
	static void displayUniqueEmails() {
		for (String mail : emails) {
			System.out.println(mail);
		}
	}
}
