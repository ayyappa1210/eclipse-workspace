package com.functionalinterfaces.demo;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class PredefinedFunctionalInterfacesDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

        // 1. Predicate (tests a condition and returns a boolean)
        Predicate<Integer> isEven = num -> num % 2 == 0;
        System.out.println("Is 10 even? " + isEven.test(10)); // Output: true
        System.out.println("Is 15 even? " + isEven.test(15)); // Output: false

        // 2. Consumer (performs an operation but returns nothing)
        Consumer<String> greet = name -> System.out.println("Hello, " + name + "!");
        greet.accept("Alice"); // Output: Hello, Alice!

        // 3. Function (takes an input and returns an output)
        Function<String, Integer> stringLength = str -> str.length();
        int length = stringLength.apply("Java");
        System.out.println("Length of 'Java': " + length); // Output: 4

        // 4. Supplier (provides a value without taking any input)
        Supplier<Double> randomValue = () -> Math.random();
        double randomNumber = randomValue.get();
        System.out.println("Random number: " + randomNumber);

        // 5. BiPredicate (takes two inputs and returns a boolean)
        BiPredicate<String, String> areEqualIgnoreCase = (str1, str2) -> str1.equalsIgnoreCase(str2);
        System.out.println("Are 'java' and 'Java' equal (ignoring case)? " + 
                           areEqualIgnoreCase.test("java", "Java")); // Output: true

        // 6. BiConsumer (takes two inputs and performs an operation)
        BiConsumer<String, Integer> printRepeatedly = (str, n) -> {
            for (int i = 0; i < n; i++) {
                System.out.print(str + " ");
            }
            System.out.println(); 
        };
        printRepeatedly.accept("Hello", 3); // Output: Hello Hello Hello 

        // 7. BiFunction (takes two inputs and returns an output)
        BiFunction<Integer, Integer, Integer> add = (a, b) -> a + b;
        int sum = add.apply(5, 7);
        System.out.println("Sum of 5 and 7: " + sum); // Output: 12
    }

	}


