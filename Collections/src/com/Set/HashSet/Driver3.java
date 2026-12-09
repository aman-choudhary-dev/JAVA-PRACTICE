package com.Set.HashSet;

import java.util.*;

public class Driver3 {
	public static void main(String[] args) {
		/*
		 * Default capacity for HashSet is = 16 and LoadFactor is .75 Threshold point
		 * will be 12 so as soon as the 13th element get added in the set formula for
		 * the index calculation will be changed so every element will move to a diff
		 * location acc to new calculation
		 * 
		 * and The new Capacity will be the double of previous which in this case is 32
		 * and new threshold point will be 24 <--
		 */
		Set<String> set = new HashSet<String>();
		set.add("BLR1");
		set.add("BLR2");
		set.add("BLR3");
		set.add("BLR4");
		set.add("BLR5");
		set.add("BLR6");
		set.add("BLR7");
		set.add("BLR8");
		set.add("BLR9");
		set.add("BLR10");
		set.add("BLR11");
		set.add("BLR12");
		set.add("BLR13");
		System.out.println(set);
		System.out.println("BLR1".hashCode());
	}
}
