package com.coupling.demo;
//Tightly coupling
class Bike {
	public void move() {
		System.out.println("Bike is moving...!");
	}
}
class Car {
	public void move() {
		System.out.println("Car is moving...!");
	}
}
class Cycle {
	public void move() {
		System.out.println("Cycle is moving...!");
	}
}
class Traveller {
	private Bike bike;
	public Traveller() {
		this.bike = new Bike();
	}
	
	public void startJourney() {
		this.bike.move();
	}
}
public class Client {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Traveller t = new Traveller();
		t.startJourney();

	}

}
