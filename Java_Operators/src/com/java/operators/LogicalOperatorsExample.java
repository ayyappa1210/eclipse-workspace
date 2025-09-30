package com.java.operators;

public class LogicalOperatorsExample {
	 public static void main(String[] args) {
	        boolean a = true, b = false;

	        // Logical AND (&&)
	        boolean andResult = a && b;
	        System.out.println("a && b: " + andResult); // Output: false

	        // Logical OR (||)
	        boolean orResult = a || b;
	        System.out.println("a || b: " + orResult); // Output: true

	        // Logical NOT (!)
	        boolean notResult = !a;
	        System.out.println("!a: " + notResult); // Output: false
	    }
}
