package com.java.operators;

public class ArithmeticOperatorsExample {
	 public static void main(String[] args) {
	        int num1 = 20, num2 = 10;

	        // Addition
	        int sum = num1 + num2;
	        System.out.println("Sum: " + sum);

	        // Subtraction
	        int difference = num1 - num2;
	        System.out.println("Difference: " + difference);

	        // Multiplication
	        int product = num1 * num2;
	        System.out.println("Product: " + product);

	        // Division
	        double quotient = (double) num1 / num2; // Cast to double for floating-point division
	        System.out.println("Quotient: " + quotient);

	        // Modulo (Remainder)
	        int remainder = num1 % num2;
	        System.out.println("Remainder: " + remainder);
	    }
}
