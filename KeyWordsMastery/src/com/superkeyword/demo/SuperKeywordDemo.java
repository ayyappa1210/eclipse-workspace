package com.superkeyword.demo;

class Animal {
		
	String name;

	Animal(String name) {
		this.name = name;
		System.out.println("Animal constructor called");
	}

	void eat() {
		System.out.println(name + " is eating.");
	}

	void sleep() {
		System.out.println(name + " is sleeping.");
	}
}

class Dog extends Animal {
	String breed;

	Dog(String name, String breed) {
		super(name); // Calling the parent class constructor
		this.breed = breed;
		System.out.println("Dog constructor called");
	}

	void bark() {
		System.out.println(name + " barks.");
	}

	// Overriding the eat() method
	@Override
	void eat() {
		super.eat(); // Calling the parent class's eat() method
		System.out.println(name + " is eating bones."); // Adding dog-specific behavior
	}

	void displayInfo() {
		System.out.println("Name: " + name); // Accessing parent class variable
		System.out.println("Breed: " + breed);
	}
}

// 2. Using super() to call the parent class constructor

class Parent {
	Parent() {
		System.out.println("Parent class constructor");
	}

	Parent(int x) {
		System.out.println("Parent class constructor with int argument: " + x);
	}
}

class Child extends Parent {
	Child() {
		super(); // Calls the no-argument constructor of the parent
		System.out.println("Child class constructor");
	}

	Child(int y) {
		super(y); // Calls the parent constructor with int argument
		System.out.println("Child class constructor with int argument: " + y);

	}
}

// 3. super with variables that are hidden (same name in both classes)

class Vehicle {
	String model = "Generic Vehicle"; // Instance variable

	void displayModel() {
		System.out.println("Vehicle Model: " + model);
	}
}

class Car extends Vehicle {
	String model = "Sports Car"; // Instance variable, hides the parent's model

	void displayModel() {
		System.out.println("Car Model: " + model); // Accessing the Car's model
		System.out.println("Vehicle Model: " + super.model); // Accessing the Vehicle's model
	}
}

public class SuperKeywordDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Example 1: Accessing Parent Members
		Dog myDog = new Dog("Buddy", "Golden Retriever");
		myDog.eat(); // Calls the overridden eat() method in Dog
		myDog.sleep(); // Calls the parent's sleep() method
		myDog.bark();
		myDog.displayInfo();

		System.out.println("\n--- Example 2: Constructor Chaining ---");
		Child c1 = new Child();
		Child c2 = new Child(10);

		System.out.println("\n--- Example 3: Hidden Variables ---");
		Car myCar = new Car();
		myCar.displayModel();

	}

}
