package com.java.oops;

//Hierarchical inheritance
class Animal3 {
	void eat() {
		System.out.println("Animal is eating");
	}
}

class Dog2 extends Animal3 {
	void bark() {
		System.out.println("Dog is barking");
	}
}

class Cat extends Animal3 {
	void meow() {
		System.out.println("Cat is meowing");
	}
}

public class InheritanceDemo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Dog2 d = new Dog2();
		d.bark();
		d.eat();

		Cat c = new Cat();
		c.meow();
		c.eat();

	}

}
