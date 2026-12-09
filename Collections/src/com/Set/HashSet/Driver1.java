package com.Set.HashSet;

import java.util.HashSet;

/**
 * Formula to calculate the Index of element is
 * 
 * HashCode of element total capacity which is 0-15 by default and apply BitWise
 * Operator AND(&) this will always be under capacity
 * 
 * As long as the capacity remain same index given to that particular element
 * will be the same as well
 * 
 * Till Java 7 They used this method but after that they started using
 * spreadHash which shift the data to the right while calculating bitwise So if
 * before it was calculating 5 then it will start calculating 6 by shifting to
 * the right
 * 
 * Why? use spreadHash due to hashCollison its a rare case but it happen
 */
public class Driver1 {
	public static void main(String[] args) {
		HashSet<String> set = new HashSet<String>();
		// How its calculating the index of String
		String city = "BLR";
		int hash = city.hashCode();
		int spreadHash = hash ^ (hash >>> 16);
		int index = spreadHash & 15;
		System.out.println(index);
		//
		set.add("BLR");
		set.add("CH");
		set.add("DEL");
		set.add("BLR");
		System.out.println(set);
	}
}
