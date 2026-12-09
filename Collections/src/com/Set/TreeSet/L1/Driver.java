package com.Set.TreeSet.L1;

import java.util.Set;
import java.util.TreeSet;

public class Driver {
	public static void main(String[] args) {
		Product p1 = new Product("Iphone10", "Electronics");
		Product p2 = new Product("Iphone11", "Electronics");
		Product p3 = new Product("Iphone12", "Electronics");
		Product p4 = new Product("Iphone13", "Electronics");
		Product p5 = new Product("Iphone14", "Electronics");
		Product p6 = new Product("Iphone15", "Electronics");
		Product p7 = new Product("Iphone16", "Electronics");
		Product p8 = new Product("Iphone17", "Electronics");
		Product p9 = new Product("Iphone18", "Electronics");
		Product p10 = new Product("Iphone19", "Electronics");
		Product p11 = new Product("Iphone20", "Electronics");
		Set<Product> set = new TreeSet<Product>();
		set.add(p1);
		set.add(p2);
		set.add(p3);
		set.add(p4);
		set.add(p5);
		set.add(p6);
		set.add(p7);
		set.add(p8);
		set.add(p9);
		set.add(p10);
		set.add(p11);
		System.out.println();
	}
}
