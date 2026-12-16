package com.Map.TreeMap;

public class Employee implements Comparable<Employee>{
	String name;
	String id;
	public Employee(String name, String id) {
		super();
		this.name = name;
		this.id = id;
	}
	/**
	 * CompareTo will be called on one thing first which is name then if they are equal then it will call again on the id 
	 * to compare if it is the same then it will consider as equal other wise it will shift the element to the left or right acc
	 * to it
	 */
	@Override
	public int compareTo(Employee e) {
		if(name.compareTo(e.name) == 0) {
			return id.compareTo(e.id);
		}
		return name.compareTo(e.name);
	}
	@Override
	public String toString() {
		return this.name + " " + this.id + " "; 
	}
	
}
