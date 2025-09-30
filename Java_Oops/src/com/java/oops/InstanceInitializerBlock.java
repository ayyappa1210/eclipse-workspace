package com.java.oops;

class MyClass {
	int x;
	String s;
	
	{
		x=10;
		s="Hello";
		System.out.println("Instance Initializer block is executed");
	}

	public MyClass() {
		super();
		System.out.println("Constructor 1");
	}
	
	public MyClass(int a) {
		x=a;
		System.out.println("Constructor 2");
	}
	
}
public class InstanceInitializerBlock {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new MyClass();
		new MyClass(50);
		

	}

}
