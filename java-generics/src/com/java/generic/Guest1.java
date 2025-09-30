package com.java.generic;

class Glass2<T> {

}
class Water1 {
	
}
class Juice1 {
	
}

class Tray {
	Glass2<?> g;
	public void add(Glass2<?> juiceGlass) {
		Glass2<?> g;
		
	}
}

public class Guest1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Tray t = new Tray();
		t.add(new Glass2<Juice1>());
		t.add(new Glass2<Water1>());

	}

}
