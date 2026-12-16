package com.Set.HashSet.L1;

import java.util.HashSet;
import java.util.Set;
/**
 * Contract Between Equals And HashCode method is 
 * 1. -> if two object are meaningfully equals mean equals() return true then they should have the same hashCode as well. Breaking this will break hash related collection
 * 2. -> If two Object has Same hashCode that mean they may or not be equals. Returning diff hashCode for diff object is always recommended to avoid hash Collisions
 * 
 * For this eg if we override only hash and return constant then they all will be added to the same bucket in the set becoming a linked list if there equal method is
 * not over ride they will be consider diff while checking equal and will be stored as diff nodes
 * 
 * In cases like this where multiple object have the same hashCode but equals returning false  they become a red black balance tree  if they satisfy the condition
 * 
 * ( Note -> This only started happening From Java 8 before that they used to be in a linked list but when searching one element it was taking longer time O(n) while hash Collisions
 * Treeify - > Minimum capacity should be ( 64 ) and when the 9 nodes are added to the linked list when all of them have the same hashCode but equal return false
 * 			   it become a Red Black self balance tree  and It has a time complexity for searching O( log N)
 * 		They did it to improve read performance while hash Collisions
 * UnTreefication - > When resizing or removing  the set it will check if it has less than 6 hash collisions at the same index then it will convert it back to the singly LinkedList
 * 					Why after <6 not <8 cause doing this will give load to the JVM Repatedly adding and removing at the boundary will force java to constantly rebuild the tree and LL
 */
public class Driver1 {
	public static void main(String[] args) {
		Customer c1 = new Customer("Aman", "Choudhary", 25);
		Customer c2 = new Customer("Aman", "Choudhary", 25);
		Customer c3 = new Customer("Aman", "Choudhary", 25);
		Customer c4 = new Customer("Aman", "Choudhary", 25);
		Set<Customer> set = new HashSet<Customer>();
		set.add(c1);
		set.add(c2);
		set.add(c3);
		set.add(c4);
		System.out.println(c1.equals(c2));
//		System.out.println(set); // To get it print i think we need to override toString method as well
	}
}
