package com.Set.TreeSet;

import java.util.Set;
import java.util.TreeSet;
/*
 * TreeSet - > It also store Unique elements But in a Sorted way It will sort the set it won't maintain order.
 * 				No null since we need to perform compareTo() in it if we tried to do it then it will give null pointer exception 
 * 
 * It doesn't use HashCode so how it store unique elements It uses Interface Comparable which has compareTo() method 
 * it compare using ASCII value of elements 
 * 
 * Based on that it will return 0 , -ve , +ve no.s if it return 0 means same value but if -ve means value is smaller than
 * other element so store it before the other values 
 * 
 * Time complexity for adding and reading is O(log n)
 */
public class Driver {
	public static void main(String[] args) {
		Set<String> set = new TreeSet<String>();
		set.add("BLR");
		set.add("DELHI");
		set.add("CH");
		set.add("HYD");
		System.out.println(set);
		
	}
}
