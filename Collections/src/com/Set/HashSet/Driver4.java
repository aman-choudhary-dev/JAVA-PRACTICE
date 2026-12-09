package com.Set.HashSet;
class Employee{
	String name;
	Integer age;
	public Employee() {
		
	}
	public Employee(String name , Integer age) {
		super();
		this.name = name;
		this.age = age;
	}
	@Override
	public boolean equals(Object obj) {
		Employee e =(Employee) obj;
		if(this.name.equals(e.name) && this.age.equals(e.age)) {
			return true;
		}
		return false;
	}
	@Override
	public int hashCode() {
		int hash = name.hashCode() + age.hashCode();
		return hash;
	}
}
public class Driver4 {
	public static void main(String[] args) {
		Employee e1 = new Employee("Aman" , 25);
		Employee e2 = new Employee("Aman" , 25);
		System.out.println(e1.equals(e2));
		System.out.println(e1.hashCode() + " " + e2.hashCode());
	}
}
