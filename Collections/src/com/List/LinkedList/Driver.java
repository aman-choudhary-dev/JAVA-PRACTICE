package com.List.LinkedList;

import java.util.LinkedList;

/**
 * Linked List saved data in an random order. It look for a space and wherever
 * it finds the suitable space it save the data with the address of next and
 * previous node of linked list
 * 
 * Java Collection LinkedList is Double LinkedList it save node( prev data next
 * ) in this structure
 * 
 * whenever a LL object is created it save first and last element of the LL and
 * every element have their own data and reference of the next and previous data
 * 
 * first and last element have the  next and previous as Null
 */
public class Driver {
	public static void main(String[] args) {
		LinkedList<String> list = new LinkedList<String>();
		list.add("BLR");
		list.add("CH");
		list.add("HYD");
		list.add("MYSORE");
		list.add("DL");
		list.add("CG");
		list.add("AHM");
		list.add("AHM");
		list.add(1, "BHILAI");
		System.out.println(list);
		System.out.println(list.get(4));
		/**
		 * Random Read will O(n) since we will have to traverse the whole list one by
		 * one using reference of the next object
		 * 
		 * Deleting from the LinkedList will have Time Complexity of( O(n) ) Because adding and 
		 * removing only take O(1) but traversing to the point will take O(n)
		 */
	}
}
