package com.cursors.demo;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class LIstIteratorCursorDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

        List<String> programmingLanguages = new ArrayList<>();
        programmingLanguages.add("Java");
        programmingLanguages.add("Python");
        programmingLanguages.add("C++");
        programmingLanguages.add("JavaScript");
        programmingLanguages.add("C#");

        System.out.println("Initial list: " + programmingLanguages);

        // 1. Get the ListIterator
        ListIterator<String> listIterator = programmingLanguages.listIterator(); // Starts at index 0

        // --- Forward Traversal and Modifications ---
        System.out.println("\nForward Traversal and Modifications:");
        while (listIterator.hasNext()) {
            String language = listIterator.next();
            int currentIndex = listIterator.nextIndex() - 1; // Index of the *current* element
            System.out.println("Current element: " + language + ", Index: " + currentIndex);

            if (language.equals("Python")) {
                listIterator.set("Python (Modified)"); // Replace
            }
            if (language.equals("C++")) {
                listIterator.add("Go"); // Insert *after* C++
            }
            if (language.equals("JavaScript")) {
                listIterator.remove(); // Remove JavaScript
            }

        }

        System.out.println("List after forward traversal and modifications: " + programmingLanguages);


        // --- Backward Traversal ---
        System.out.println("\nBackward Traversal:");
        while (listIterator.hasPrevious()) {
            String language = listIterator.previous();
            int currentIndex = listIterator.previousIndex() + 1; // Index of the *current* element
            System.out.println("Current element: " + language + ", Index: " + currentIndex);
        }

        // --- Traversing from a specific index ---
        System.out.println("\nTraversing from index 2:");
        listIterator = programmingLanguages.listIterator(2); // Start from index 2 (C++)
        while (listIterator.hasNext()) {
            System.out.println(listIterator.next());
        }

        // --- More ListIterator Methods ---
        System.out.println("\nMore ListIterator methods:");
        listIterator = programmingLanguages.listIterator(); // Reset to the beginning

        if (listIterator.hasNext()) {
            System.out.println("Next element: " + listIterator.next());
        }

        if (listIterator.hasPrevious()) {
            System.out.println("Previous element: " + listIterator.previous());
        }

        System.out.println("Next index: " + listIterator.nextIndex());
        System.out.println("Previous index: " + listIterator.previousIndex());

        // --- Demonstrating add() at a specific position
        listIterator = programmingLanguages.listIterator(1); // Start at index 1
        listIterator.add("Rust"); // Inserts "Rust" *before* the element at index 1

        System.out.println("List after adding 'Rust' at index 1: " + programmingLanguages);


	}

}
