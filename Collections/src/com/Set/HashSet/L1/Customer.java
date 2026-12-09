package com.Set.HashSet.L1;

public class Customer {
	String name;
	String surName;
	Integer age;
	public Customer(String name, String surName, int age) {
		super();
		this.name = name;
		this.surName = surName;
		this.age = age;
	}
	
	@Override
	public boolean equals(Object obj) {
		Customer c = (Customer) obj;
		if(this.name.equals(c.name) && this.surName.equals(c.surName) && this.age.equals(c.age)) {
			return true;
		}
		return false;
	}
	@Override
	public int hashCode() {
		return 546161651;
	}
}
