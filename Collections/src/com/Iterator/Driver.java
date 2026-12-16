package com.Iterator;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
/**
 * Iterator is used to iterate over the collections 
 * 
 * When we call iterator() method it return an object of Iterator copy the collection into it
 * 
 * hasNext() check if the next element is available or not and return boolean 
 * 
 * next() fetch the data we can use it to print it or perform any action over it after getting called it moved the cursor 
 * 
 * We can safely remove object from the collection using iterator
 */
public class Driver {
	public static void main(String[] args) {
		List <String> products = new ArrayList<String>();
		products.add("Iphone10");
		products.add("Iphone11");
		products.add("Iphone12");
		products.add("Iphone13");
		products.add("Iphone14");
		System.out.println(products);
		
		Iterator<String > itr = products.iterator();
		while(itr.hasNext()) {
			String product = itr.next();
			System.out.println(product);
		}
		
		Set <String> products1 = new HashSet<String>();
		products1.add("Iphone1");
		products1.add("Iphone2");
		products1.add("Iphone3");
		Iterator<String> itr1= products1.iterator();
		while(itr1.hasNext()) {
			System.out.println(itr1.next());
		}
		
		
	}
}
