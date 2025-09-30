package com.java.generic;

interface Liquid {
	
}
class Juice {
	
}
class Glass1 <T extends Juice & Liquid> { // concrete class comes first then interface
	
}

class OrangeJuice extends Juice implements Liquid {
	
}
class AppleJuice extends Juice {
	
}
public class BoundedTypeDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Glass1<OrangeJuice> g = new Glass1<>();
		//Glass1<AppleJuice> a = new Glass1<>();
	}

}
