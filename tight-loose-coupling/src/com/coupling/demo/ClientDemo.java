package com.coupling.demo;
//loosely coupling
interface Vehicle {
	public abstract void move();
}
class Bike1 implements Vehicle {

	@Override
	public void move() {
		// TODO Auto-generated method stub
		System.out.println("Bike is moving...!");
		
	}
	
}
class Car1 implements Vehicle {

	@Override
	public void move() {
		// TODO Auto-generated method stub
		System.out.println("Car is moving...!");
		
	}
	
}
class Traveller1 {
	private Vehicle vehicle;
	public Traveller1(Vehicle vehicle) {
		this.vehicle=vehicle;
	}
	public void startJourney() {
		this.vehicle.move();
	}
}
public class ClientDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Vehicle v = new Car1();
		Traveller1 t = new Traveller1(v);
		t.startJourney();

	}

}
