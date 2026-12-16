package com.Iterator;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
/**
 * Although It's references being saved at the list doesn't change the facet that its sized is fixed
 */
public class Driver2 {
public static void main(String[] args) {
	List <String> list = Arrays.asList("aD", "ad" , "da"); // ArraysAsList make a fixed array size cannot be changed 
	list.add("ada"); // will throw UnsuportedOperationException 
	list.set(1, "adad"); // Though we can change the index value using set
	
	//there's also an UnModifiableList() method in Collections utility class not in interface 
	
	List<String> unmodifiable = Collections.unmodifiableList(list);
	// unmodifiable.add(null); this will also throw the same exception that UnSupportedOperation Exception cause it is unmodifiable
	
	//-> ImpQ : How do u make ur list unmodifiable ?  use collections unmodifiableList() method
}
}
