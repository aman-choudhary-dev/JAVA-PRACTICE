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
			
			while(itr.hasNext()) {
				String element = itr.next();
				System.out.println(element);
//				list.remove(0); will throw an ConcureentModificationException also known as FailFast
				
			}
	}
}
