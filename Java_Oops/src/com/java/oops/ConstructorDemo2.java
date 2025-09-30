package com.java.oops;
//Constructor Overloading

class Teacher {
	int id;
	String name;
	int age;

	public Teacher(int id, String name, int age) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
		System.out.println(this.id + " " + this.name + " " + this.age);
	}

	public Teacher(int id, String name) {
		super();
		this.id = id;
		this.name = name;
		System.out.println(this.id + " " + this.name);
	}

	public Teacher(int age) {
		super();
		this.age = age;
		System.out.println(this.age);
	}

}

public class ConstructorDemo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new Teacher(1, "name1", 30);
		new Teacher(2, "name2");
		new Teacher(30);
	}

}
