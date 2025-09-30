package com.java.generic;

class Glass<T> {
	T liquid;
}
class Water {
	
}
class Milk {
	
}
public class Guest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Glass<Water> g = new Glass<Water>();
		g.liquid=new Water();
		
		//to retrieve
		Water w =g.liquid;

	}

}
