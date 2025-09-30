package com.java.oops;

class Car {
	String carName;
	String carColor;

	public Car(String carName, String carColor) {
		super();
		this.carName = carName;
		this.carColor = carColor;
	}

	public Car() {

	}

	public void initialize(String carName, String carColor) {
		// TODO Auto-generated method stub
		this.carName = carName;
		this.carColor = carColor;

	}

	public void display() {
		// TODO Auto-generated method stub
		System.out.println(this.carName + " " + this.carColor);
	}

}

public class ObjectDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Car car1 = new Car("Honda", "Red");
		Car car2 = new Car();
		car2.carName = "Kia";
		car2.carColor = "Blue";

		Car car3 = new Car();
		car3.initialize("BMW", "Green");
		car1.display();
		car2.display();
		car3.display();

		System.out.println(car1.toString());
		System.out.println(car1);
		System.out.println(car2);
		System.out.println(car3);

	}

}
