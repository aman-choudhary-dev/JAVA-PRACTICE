package com.Iterator;

import java.security.KeyStore.Entry;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
class Employee{
	String id ;
	String name;
	public Employee(String id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	
}
public class Driver1 {
	public static void main(String[] args) {
		Map <Employee , String> map = new HashMap<Employee, String>();
		map.put(new Employee("123", "aman"), "Developer");
		map.put(new Employee("321", "raju"), "Mighty");
		map.put(new Employee("183", "kanta"), "Bai");
		System.out.println(map);
		Set<Map.Entry<Employee , String>> set = map.entrySet();
		Iterator<Map.Entry<Employee , String>> itr = set.iterator();
		while(itr.hasNext()) {
			itr.remove();
		}
		System.out.println(map);
	}
}
