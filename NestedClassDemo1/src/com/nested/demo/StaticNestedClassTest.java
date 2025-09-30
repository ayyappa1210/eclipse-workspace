package com.nested.demo;

class OuterClass {
	private int outerVariable =100;
	private static int static_Outer_Variable =200;
	
	public void outerDisplay() {
		System.out.println("Outer class display method has been called");
	}
	public static void OuterStaticDisplay() {
		System.out.println("Outer static display method has been called");
	}
	
	static class StaticNestedClass {
		int innerVariable=2000;
		public void nestedStaticDisplay() {
			System.out.println("Static Nested class display method has been called");
			System.out.println("Inner Variable: "+innerVariable);
			System.out.println("static_Outer_Variable: "+static_Outer_Variable);
			OuterStaticDisplay();
		}
	}
	class InnerClass {
		int c;
		public void innerClassDisplay() {
			System.out.println("Inner class display method");
		}
	}

}
public class StaticNestedClassTest {
	public static void main(String[] args) {
		OuterClass.StaticNestedClass nestedObj = new OuterClass.StaticNestedClass();
		nestedObj.nestedStaticDisplay();
		
	}
	
}
