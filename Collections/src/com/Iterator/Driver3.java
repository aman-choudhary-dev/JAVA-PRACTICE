package com.Iterator;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/**
 * Whenever you try to modify the collection while using loop whether it is add or remove it will throw exception
 * and its called FailFast;
 * 
 * If a interviewer ask to explain ConcurrentModificationException , FailFast answer will be the same for everyone ;
 * 
 * There's Fail Safe -> Which allow to add and remove while looping without throwing exception
 * -->  CopyOnWriteArrayList and ConcurrentHashMap are the eg of fail safe collection
 * always use iterator to modify the collection since it copy the reference and maintain the modCount with expected modCount 
 */
public class Driver3 {
	public static void main(String[] args) {
			List<String> list = new ArrayList<String>();
			list.add("Aman");
			list.add("Rahul");
			list.add("Akash");
			
			Iterator<String > itr  = list.iterator();
			/*
			 * .next() return the current element and moved the cursor and hasNext() only check if next element is present or not
			 */
			while(itr.hasNext()) {
				String element = itr.next();
				String element1 = itr.next();
				String element2 = itr.next();
				itr.remove(); // delete the last element return by .next() so it will remove akash since it was the last element
			//	itr.remove();
//				String element3 = itr.next();
//				itr.remove();
				System.out.println(element);
				System.out.println(element1);
				System.out.println(element2);
//				list.remove(0); will throw an ConcureentModificationException also known as FailFast
				
			}
			System.out.println(list);
	}
}
