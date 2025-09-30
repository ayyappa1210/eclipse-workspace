package com.java.oops;

//Single Inheritance
class A {
	String color;

	void eat() {
		System.out.println("Animal is eating...!");
	}
}

class Dog extends A {
	String name;
	public Dog(String name, String color) {
		this.name = name;
		this.color = color;
	}

	void bark() {
		System.out.println("Dog is barking...!");
	}

	public void display() {
		// TODO Auto-generated method stub
		System.out.println(this.name + " " + this.color);
	}
}

public class InheritanceDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Dog d = new Dog("Rot Weiler", "Black");
		d.display();
		d.eat();
		d.bark();

	}

}
