package com.set.demo;

import java.util.Iterator;
import java.util.LinkedHashSet;

public class LinkedHashSetMastery {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  // 1. Creating a LinkedHashSet
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>();

        // 2. Adding elements (maintains insertion order)
        linkedHashSet.add("Apple");
        linkedHashSet.add("Banana");
        linkedHashSet.add("Orange");
        linkedHashSet.add("Grapes");
        linkedHashSet.add("Apple"); // Duplicate, won't be added
        linkedHashSet.add("Mango");


        // 3. Printing the LinkedHashSet (order preserved)
        System.out.println("LinkedHashSet elements: " + linkedHashSet);

        // 4. Checking if an element exists
        System.out.println("Contains 'Orange'? " + linkedHashSet.contains("Orange"));
        System.out.println("Contains 'Pineapple'? " + linkedHashSet.contains("Pineapple"));

        // 5. Removing an element
        linkedHashSet.remove("Banana");
        System.out.println("LinkedHashSet after removing 'Banana': " + linkedHashSet);

        // 6. Iterating through the LinkedHashSet (using Iterator)
        System.out.println("\nIterating using Iterator:");
        Iterator<String> iterator = linkedHashSet.iterator();
        while (iterator.hasNext()) {
            String fruit = iterator.next();
            System.out.print(fruit + " ");
        }
        System.out.println();


        // 7. Iterating through the LinkedHashSet (using enhanced for loop)
        System.out.println("\nIterating using enhanced for loop:");
        for (String fruit : linkedHashSet) {
            System.out.print(fruit + " ");
        }
        System.out.println();

        // 8. Size of the LinkedHashSet
        System.out.println("Size of LinkedHashSet: " + linkedHashSet.size());

        // 9. Clearing the LinkedHashSet
        linkedHashSet.clear();
        System.out.println("LinkedHashSet after clearing: " + linkedHashSet);
        System.out.println("Is LinkedHashSet empty? " + linkedHashSet.isEmpty());



        // Demonstrating order preservation with more additions and removals.
        linkedHashSet.add("Date");
        linkedHashSet.add("Fig");
        linkedHashSet.add("Apricot");
        linkedHashSet.add("Kiwi");
        linkedHashSet.remove("Fig"); //Remove an element from the middle.

        System.out.println("\nLinkedHashSet after more operations (Order is crucial): " + linkedHashSet);

        // Demonstrating that adding the same element twice only adds it once.
        linkedHashSet.add("Date"); // Adding "Date" again.
        System.out.println("\nLinkedHashSet after adding 'Date' again: " + linkedHashSet);

	}

}
