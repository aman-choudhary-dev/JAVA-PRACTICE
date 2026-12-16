package com.Map.HashMap;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
/**
 * HashSet Used to internally used HashMap So internally working is the same as hashSet 
 * default capacity will be 16 and threshold will be the same as well .75
 * ->Set used to only store key as element and put dummy Object in place of value to satisfy map need 
 * 
 * HashMap 
 * It store key and value in a pair where Key(unique) and value( can be duplicate )
 * if an object is getting added with the same key then it will update the value with the last one 
 */
public class Driver {
	public static void main(String[] args) {
		Map<String , String> map = new HashMap<String, String>();
		map.put("KA", "BLR");
		map.put("TN", "CH");
		map.put("TS", "HYD");
		System.out.println(map);
	}
}
