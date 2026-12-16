package com.Student_Management_System;

public class Student {
	private int id;
	private String name;
	private String email;
	private int age;
	public Student(int id, String name, String email, int age) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.age = age;
	}
	public int getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public String getEmail() {
		return email;
	}
	public int getAge() {
		return age;
	}
	@Override
	public boolean equals(Object o) {
		Student student = (Student) o;
		if(this.email.equals(student.email)) {
			return true;
		}
		return false;
	}
	@Override
	public int hashCode() {
		int hash = email.hashCode();
		return hash;
	}
	@Override
	public String toString() {
		return "Name : " + this.name + " Id : " + this.id + " Email : " + this.email;
	}
	
	
}
