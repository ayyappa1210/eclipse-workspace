package com.java.operators;

public class BitwiseOperatorsExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int a = 10, b = 5;

	        // Bitwise AND (&)
	        int andResult = a & b;
	        System.out.println("a & b = " + andResult);

	        // Bitwise OR (|)
	        int orResult = a | b;
	        System.out.println("a | b = " + orResult);

	        // Bitwise XOR (^)
	        int xorResult = a ^ b;
	        System.out.println("a ^ b = " + xorResult);

	        // Bitwise NOT (~)
	        int notA = ~a;
	        System.out.println("~a = " + notA);

	        // Left shift (<<)
	        int leftShift = a << 2;
	        System.out.println("a << 2 = " + leftShift);

	        // Right shift (>>)
	        int rightShift = a >> 2;
	        System.out.println("a >> 2 = " + rightShift);

	        // Unsigned right shift (>>>)
	        int unsignedRightShift = a >>> 2;
	        System.out.println("a >>> 2 = " + unsignedRightShift);
	}

}
