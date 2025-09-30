package com.java.operators;

public class AssignmentOperatorsExample {
	 public static void main(String[] args) {
	        int a = 10, b = 20;

	        // Simple assignment
	        int c = a; // c = 10

	        // Addition assignment
	        a += b; // a = a + b = 30

	        // Subtraction assignment
	        b -= 5; // b = b - 5 = 15

	        // Multiplication assignment
	        a *= 2; // a = a * 2 = 60

	        // Division assignment
	        b /= 3; // b = b / 3 = 5

	        // Modulo assignment
	        a %= 7; // a = a % 7 = 4

	        // Bitwise AND assignment
	        a &= 3; // a = a & 3 = 0

	        // Bitwise OR assignment
	        a |= 1; // a = a | 1 = 1

	        // Bitwise XOR assignment
	        a ^= 2; // a = a ^ 2 = 3

	        // Left shift assignment
	        a <<= 2; // a = a << 2 = 12

	        // Right shift assignment
	        a >>= 1; // a = a >> 1 = 6

	        // Unsigned right shift assignment
	        a >>>= 1; // a = a >>> 1 = 3

	        System.out.println("a = " + a);
	        System.out.println("b = " + b);
	    }
}
