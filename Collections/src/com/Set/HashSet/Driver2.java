package com.Set.HashSet;

import java.util.HashSet;

/**
 * First it calculate the hashCode for the object and then it will check the
 * capacity of the set then according to it. it will calculate the current index
 * which should be provide to the object but there's a chance of hash collison
 * where it used to give the same index to the two object then we started using
 * spreadHash to avoid it to get unique values for every object
 * 
 * HashCode & (Capacity -1) to calculate the index
 * 
 * If two object generate same hashCode (BLR two times ) then it check by
 * calling the equals method to check if they are equal then it will not do
 * anything but
 * 
 * In cases JVM generate same hashCode for two different element then they get stored
 * in the same address How?????
 * 
 * Set stored the data in the form of singly linked list Node after calculating
 * the address. Note that all data is a LinkedList on their own they are not
 * sharing the Same linkedList object But in case of HashCollison What happen is
 * they give same address then it will call equal method and if it gives true
 * it will skip it otherwise if it is false then it will joined the node at the
 * previous LinkedList in that address so two object will be there in single
 * address In case of calling contains method on that linked list it will return
 * true if it in the list but time complexity will be more in this case O(n)
 * 
 */
public class Driver2 {
	public static void main(String[] args) {
		HashSet<String> set = new HashSet<String>();
		set.add("Bangalore");
		set.add("Delhi");
		set.add("Hyderabad");
		set.add("Ahemdabad");
		set.add("Mysore");
		set.add("Pune");
		System.out.println(set);
	}
}
