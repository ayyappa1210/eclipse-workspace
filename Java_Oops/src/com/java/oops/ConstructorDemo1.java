package com.java.oops;
//Parameterized Constructor
class Student {
	String name;
	int id;

	public Student(String name, int id) {
		super();
		this.name = name;
		this.id = id;
	}

	public void display() {
		// TODO Auto-generated method stub
		System.out.println(this.name + " " + this.id);
	}

}

public class ConstructorDemo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s1 = new Student("Ayyappa", 4105);
		Student s2 = new Student("Teja_Ayyappa", 4113);
		s1.display();
		s2.display();
	}

}
