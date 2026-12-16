package com.List.ArrayList;

import java.util.ArrayList;

/**
 * Never use ArrayList for inserting or deleting element from the middle of the
 * list it will increase the time complexity of the program because of shifting
 * data due to continuous space
 * 
 * Use ArrayList when we are searching on a random element using index
 * 
 * 
 * Getting data through index is O(1) -> Time Complexity if program is executing
 * for whole elements in data then the time complexity will be O(n)<--
 * 
 * ModCount show the no of time our list got modified it help in knowing if the
 * other dev change something on it or not
 */
public class Driver1 {
	public static void main(String[] args) {
		ArrayList<String> cities = new ArrayList<String>();
		cities.add("Bangalore");
		cities.add("Mysore");
		cities.add("Hyd");
		cities.add("CH");
		cities.add("Ahm");
		cities.add("DL");
		/**
		 * removing an element shift all the element to the left or if we are adding
		 * something then it will shift to the right
		 */
		cities.remove(4);
		cities.add(0, "Bhilai");
		cities.addLast("surat");
		System.out.println(cities);
		// While debugging if the value after removing is the same as before like if i
		// remove a string name aman and the value coming
		// in place of that is also aman then it will not be showed change in the
		// debugger using yellow highlighter
	}
}
