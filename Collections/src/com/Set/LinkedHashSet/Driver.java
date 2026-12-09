package com.Set.LinkedHashSet;

import java.util.LinkedHashSet;
import java.util.Set;
/**
 * LinkedHashSet -> Unique Element but Ordered 
 *  
 * It uses LinkedList internally to store the order of element
 * 
 * In HashSet we used unordered way to improve read performance of our program so that we can acces the index directly
 * through calculation O(1) 
 * 
 * LinkedHashSet also has the same time complexity of O(1) for reading
 * It has the same implementation as HashSet 
 * But every entries have three thing (next before after) next is for collisions to point to next element
 * but before and after are used in it to maintain the order of insertion
 */
public class Driver {
	public static void main(String[] args) {
		Set<String> set = new LinkedHashSet<String>();
		set.add("BLR");
		set.add("DELHI");
		set.add("CH");
		set.add("HYD");
		System.out.println(set);
	}
}
