package com.ArrayList;

import java.util.ArrayList;

public class Driver {
	public static void main(String[] args) {
		/**
		 * ArrayList allows duplicate data , in an ordered way and also allow multiple null
		 * 
		 * Printing it variable name will print the data why?
		 *  it override the toString() method inside list 
		 *  
		 *  it will print the data in the same order it came
		 */
		ArrayList<String> student = new ArrayList<String>();
		student.add("aman");
		student.add("rohit");
		student.add("raju");
		student.add("mistri");
		student.add("rohit");
		student.add("deepak");
		student.add(null);
		System.out.println(student);
	}
}
