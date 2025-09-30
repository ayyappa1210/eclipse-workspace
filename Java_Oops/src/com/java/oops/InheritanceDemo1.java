package com.java.oops;

//Multilevel inheritance
class Vehicle {
	void move() {
		System.out.println("Vehicle is moving");
	}
}
class Car2 extends Vehicle {
	void accelarate() {
		System.out.println("Car is accelarating");
	}
}
class SportsCar extends Car2 {
	void openRoof() {
		System.out.println("roof is open");
	}
}
public class InheritanceDemo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SportsCar s = new SportsCar();
		s.move();
		s.accelarate();
		s.openRoof();
	}

}
