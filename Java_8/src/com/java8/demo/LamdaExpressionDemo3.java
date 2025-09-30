package com.java8.demo;

@FunctionalInterface
interface MyFunctionalInterface3{
    int operate(int a, int b);
}
public class LamdaExpressionDemo3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

        // Lambda expression to add two numbers
        MyFunctionalInterface3 add = (a, b) -> a + b;

        // Lambda expression to multiply two numbers
        MyFunctionalInterface3 multiply = (a, b) -> a * b;

        int sum = add.operate(5, 3);      // sum will be 8
        int product = multiply.operate(5, 3); // product will be 15

        System.out.println("Sum: " + sum);
        System.out.println("Product: " + product);

        // Lambda expression with a multi-line body:
        MyFunctionalInterface3 subtract = (x, y) -> {
            int difference = x - y;
            System.out.println("Performing subtraction...");
            return difference;
        };

        int diff = subtract.operate(10, 4); // diff will be 6
        System.out.println("Difference: " + diff);
	}

}
