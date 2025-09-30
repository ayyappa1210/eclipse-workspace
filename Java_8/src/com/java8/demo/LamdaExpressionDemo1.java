package com.java8.demo;

@FunctionalInterface
interface MyFunctionalInterface1 {
	void myFunction();
}

public class LamdaExpressionDemo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MyFunctionalInterface1 i = () -> System.out.println("Lambda Expreesion Demo");
			i.myFunction();
	}

}
