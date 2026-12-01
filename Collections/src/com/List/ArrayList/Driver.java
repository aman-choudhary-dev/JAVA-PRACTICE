package com.List.ArrayList;

import java.util.ArrayList;
/**
 * Collection is a top most interface which is implement by List and Set but it also extend iterable (i don't know what is that)
 * 
 * 	List maintain the order and allow duplicate and also null value inside it
 * 	Stored in heap area
 *  Dynamic size in an continue memory location
 *  
 *  	size of list will be increased automatically by 50% but it won't decrease even if the half of the data is
 *  	deleted from the list
 */
public class Driver {
	public static void main(String[] args) {
		/**
		 * By default arraylist create a array of 10 capacity if u don't explicitly add size of it By Default - 10   <---
		 *  but it only do that after first element is added on the list
		 *  
		 *  --> It checks the continous memory space where it can sit there only it will create a new space which is continous for the list to be
		 *  	stored
		 *  
		 *  --> It Only increases the size of ArrayList when the default or given size is full then only it will increase the size
		 *  	by 50% of the current size
		 *  
		 *  Only ArrayList have the concept of Capacity because it need the continue memory to store the data so it need space from the start
		 */
		ArrayList <String > list = new ArrayList<>();
		list.add("Aman");
		list.add("Aman");
		list.add("Aman");
		list.add("Aman");
		list.add("Aman");
		list.get(5);
		/**
		 * How Data is searched inside the memory ?
		 * it has a formula to search for it which is 
		 * 		baseAddress(dataTypeSize * index)
		 * BaseAddress : - > when we create an array the 0th index store the starting of that contnous memory address so that it is easy to
		 * 					calculate further addres of other index
		 */
		System.out.println("End");
	}
}
