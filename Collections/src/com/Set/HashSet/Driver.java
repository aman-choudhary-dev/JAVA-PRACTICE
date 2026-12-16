package com.Set.HashSet;

/**
 * Set have the ability to store unique value , UnOrdered , and only one null
 * 
 * how? It give an unique hashCode to the every element which calculated to be
 * the same for the same value and calculate its index
 * 
 * and when we try to add the same value again on the set it calculate the same
 * value and try to add the value at the same space and found there's already a
 * object there so it avoid the duplicate value
 * 
 * HashCode is in the Object class which can be override by other classes as
 * well Every Object in java has their own unique hash code
 * 
 * Why Set? Even if we make a program with logic to not add same element again
 * on the list time complexity will be O(n) cause it need to check the whole
 * list if the element is there or not .
 * 
 * But in Set TC is O(1) cause every same object generate a same hashNo which
 * can be used to see if there already data or not
 */
public class Driver {
	public static void main(String[] args) {
		String city1 = "Delhi";
		String city2 = "Bangalore";
		int hash1 = city1.hashCode();
		int hash2 = city2.hashCode();
		System.out.println(hash1);
		System.out.println(hash2);

	}
}
