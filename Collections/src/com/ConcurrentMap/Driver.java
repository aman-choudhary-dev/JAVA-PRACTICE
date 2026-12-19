package com.ConcurrentMap;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
/**
 * Thread :- When multiple thread try to change the value of a single key then it cause a Race Situation where one thread is 
 * trying to write and at the same time one is trying to read. so who will guarantee or validate the value
 * 
 * Then comes the Synchronization ->
 * It stops the read thread while updating or writing the value of key
 * But it has the limitation that it lock all the key from reading as well until you update the single key
 * Synchronization is the part of Collections Util class
 */
public class Driver {
	public static void main(String[] args) {
		Map<String , Integer> map = new HashMap<String, Integer>();
		map.put("Iphone", 180000);
		map.put("Samsung", 120000);
		map.put("LG TV", 15000);
		map.put("Nothing", 50000);
		Map <String , Integer> synchronizedMap = Collections.synchronizedMap(map);
		synchronizedMap.put("Iphone", 190000); // It will lock every key until it update the value of single key
		// so it end up slowing down the process 
		
		/**
		 * Then comes the Concurrent HashMap where before java 5 we use Synchronization but after java 5 we started using
		 * ConcurrentHashMap which divide the buckets into different segment for eg: 10 buckets will be divide into 3-4 segment
		 * then it only lock that particular segment and allow read to the other segment as usual 
		 * 
		 * Limitation was that it was still locking that whole segment for reading
		 */
		ConcurrentHashMap<String, Integer> chm = new ConcurrentHashMap<String, Integer>(map);
		chm.put("Iphone", 185000); // this will be update inside it segment and its segment will  be locked through out that period 
		
		/**
		 * They introduced CAS in JAVA 8 Which is Compare and Swap in Concurrent HashMap 
		 * where they compare the initial value if they are same then only they will swap with the new value other it will fail 
		 * and try to fetch the new initial value
		 * 
		 * so if 2 threads comes with the initial value 10 first one will check it true and change it to 20 then second thread 
		 * still have the 10 value so while checking it will fail
		 */
		
		
		
		
		
		
	}
}
