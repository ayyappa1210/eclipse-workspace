package com.java.oops;
//Default Constructor
class Animal5 {
	String name;
	String color;
	int age;

	public void display() {
		// TODO Auto-generated method stub
		System.out.println(this.name + " " + this.color + " " + this.age);
	}

}

public class ConstructorDemo {
	public static void main(String[] args) {
		Animal5 a1 = new Animal5();
		a1.display();
	}
}
