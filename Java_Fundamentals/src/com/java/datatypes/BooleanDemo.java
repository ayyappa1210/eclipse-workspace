package com.java.datatypes;

public class BooleanDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		boolean isTrue = true;
		boolean isFalse = false;

		// Using logical operators
		boolean result1 = isTrue && isFalse; // false
		boolean result2 = isTrue || isFalse; // true
		boolean result3 = !isTrue; // false

		// Using comparison operators
		boolean isEqual = isTrue == isFalse; // false
		boolean isNotEqual = isTrue != isFalse; // true

		System.out.println("result1: " + result1);
		System.out.println("result2: " + result2);
		System.out.println("result3: " + result3);
		System.out.println("isEqual: 1  " + isEqual);
		System.out.println("isNotEqual: " + isNotEqual);
	}

}
