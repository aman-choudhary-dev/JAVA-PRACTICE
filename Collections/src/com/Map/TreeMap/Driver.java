package com.Map.TreeMap;

import java.util.Arrays;
import java.util.Map;
import java.util.TreeMap;

public class Driver {
	public static void main(String[] args) {
		Map<Employee, String> map = new TreeMap<Employee, String>();
		Employee e1 = new Employee("Aman", "@123");
		Employee e2 = new Employee("Akash", "@321");
		Employee e3 = new Employee("Aman", "@123");
		Employee e4 = new Employee("Rahul", "@514");
		map.put(e1, "Manager");
		map.put(e2, "Sn.Manager");
		map.put(e3, "Worker");
		map.put(e4, "CEO");
		System.out.println(map);
		int arr[] = {1,2,3};
		int b[] = arr;
		b[2] = 4;
		System.out.println(Arrays.equals(arr , b));
	}
}
