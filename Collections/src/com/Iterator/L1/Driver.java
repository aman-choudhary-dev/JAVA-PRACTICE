package com.Iterator.L1;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
/**
 * Map does not Extend collection so it can't use iterator to iterate over the elements
 * 
 * So we need to convert the map into set using entrySet(); and Entry
 * 
 * ALways store them in the Entry class As a pair of Key and Value
 * It doesn't give concurrent modification exception because it maintain the modCount safely by giving its own expected modCount
 * 
 * Iterator only move in one direction which is forward; 
 * There's ListIterator which only work in list cause they are ordered and travel in both direction
 * 
 * SplitIterator since 1.8 its used to divide the large amount of data into 2 parts doesn't mean it split it in equal
 */
public class Driver {
	public static void main(String[] args) {
		Map<String , String> map = new HashMap<String, String>();
		map.put("KA", "BLR");
		map.put("TN", "CH");
		map.put("RJ", "JA");
		
		Set<Map.Entry<String , String>> set = map.entrySet();
		Iterator<Map.Entry<String ,String>> itr = set.iterator();
		while(itr.hasNext()) {
			Map.Entry<String, String> entry = itr.next();
			System.out.println(entry.getKey() + " : " + entry.getValue());
		}
	}
}
