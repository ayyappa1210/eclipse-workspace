package com.map.demo;

import java.util.HashMap;
import java.util.Map;

public class SimpleHashMapExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<String, Integer> studentAges = new HashMap<>();

		studentAges.put("Alice", 20);
		studentAges.put("Bob", 22);
		studentAges.put("Charlie", 21);
		studentAges.put("David", 22);
		studentAges.put("Eve", 20);
		studentAges.put("Alice", 23); // Overwrites the previous value for "Alice"

		System.out.println("Student Ages HashMap: " + studentAges);

		// Get the age of a specific student
		String studentName = "Bob";
		if (studentAges.containsKey(studentName)) {
			int age = studentAges.get(studentName);
			System.out.println(studentName + "'s age: " + age);
		} else {
			System.out.println("Student " + studentName + " not found.");
		}

		// Check if a specific age exists as a value
		int ageToCheck = 22;
		if (studentAges.containsValue(ageToCheck)) {
			System.out.println("At least one student is " + ageToCheck + " years old.");
		} else {
			System.out.println("No student is " + ageToCheck + " years old.");
		}

		// Iterate through the HashMap and print all key-value pairs
		System.out.println("\nAll Students and Their Ages:");
		for (Map.Entry<String, Integer> entry : studentAges.entrySet()) {
			System.out.println("Name: " + entry.getKey() + ", Age: " + entry.getValue());
		}

		// Get the number of students in the HashMap
		int numberOfStudents = studentAges.size();
		System.out.println("\nNumber of students: " + numberOfStudents);

		// Remove a student from the HashMap
		String studentToRemove = "Charlie";
		if (studentAges.containsKey(studentToRemove)) {
			studentAges.remove(studentToRemove);
			System.out.println("\nRemoved " + studentToRemove + ". Updated HashMap: " + studentAges);
		} else {
			System.out.println("Student " + studentToRemove + " not found for removal.");
		}

		// Check if the HashMap is empty
		boolean isEmpty = studentAges.isEmpty();
		System.out.println("\nIs the HashMap empty? " + isEmpty);

		// Clear the HashMap
		studentAges.clear();
		System.out.println("HashMap after clearing: " + studentAges);
		System.out.println("Is the HashMap empty now? " + studentAges.isEmpty());

	}

}
