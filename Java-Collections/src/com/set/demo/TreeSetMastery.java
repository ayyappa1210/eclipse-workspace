package com.set.demo;

import java.util.Iterator;
import java.util.TreeSet;

public class TreeSetMastery {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

        // 1. Creating a TreeSet (automatically sorted)
        TreeSet<String> treeSet = new TreeSet<>();

        // 2. Adding elements (sorted alphabetically)
        treeSet.add("Charlie");
        treeSet.add("Alice");
        treeSet.add("Bob");
        treeSet.add("David");
        treeSet.add("Alice"); // Duplicate, won't be added
        treeSet.add("Eve");

        // 3. Printing the TreeSet (elements are sorted)
        System.out.println("TreeSet elements: " + treeSet);

        // 4. Checking if an element exists
        System.out.println("Contains 'Bob'? " + treeSet.contains("Bob"));
        System.out.println("Contains 'Frank'? " + treeSet.contains("Frank"));

        // 5. Removing an element
        treeSet.remove("Bob");
        System.out.println("TreeSet after removing 'Bob': " + treeSet);

        // 6. Iterating through the TreeSet (using Iterator)
        System.out.println("\nIterating using Iterator:");
        Iterator<String> iterator = treeSet.iterator();
        while (iterator.hasNext()) {
            String name = iterator.next();
            System.out.print(name + " ");
        }
        System.out.println();

        // 7. Iterating through the TreeSet (using enhanced for loop)
        System.out.println("\nIterating using enhanced for loop:");
        for (String name : treeSet) {
            System.out.print(name + " ");
        }
        System.out.println();

        // 8. Size of the TreeSet
        System.out.println("Size of TreeSet: " + treeSet.size());

        // 9. Clearing the TreeSet
        treeSet.clear();
        System.out.println("TreeSet after clearing: " + treeSet);
        System.out.println("Is TreeSet empty? " + treeSet.isEmpty());


        // Demonstrating sorted order with more additions and removals.
        treeSet.add("Xavier");
        treeSet.add("Yara");
        treeSet.add("Zachary");
        treeSet.add("Wendy");
        treeSet.remove("Yara"); // Remove an element.

        System.out.println("\nTreeSet after more operations (Sorted): " + treeSet);

        // Demonstrating that adding the same element twice only adds it once.
        treeSet.add("Xavier"); // Adding "Xavier" again.
        System.out.println("\nTreeSet after adding 'Xavier' again: " + treeSet);

        //Navigating the TreeSet
        treeSet.add("Aaron");
        treeSet.add("Brian");
        treeSet.add("Carol");

        System.out.println("\nFirst Element: " + treeSet.first());
        System.out.println("Last Element: " + treeSet.last());
        System.out.println("Floor of 'Carol': " + treeSet.floor("Carol")); //Greatest element <= Carol
        System.out.println("Ceiling of 'Brian': " + treeSet.ceiling("Brian")); //Smallest element >= Brian
        System.out.println("Higher of 'Brian': " + treeSet.higher("Brian")); //Smallest element > Brian
        System.out.println("Lower of 'Carol': " + treeSet.lower("Carol")); //Greatest element < Carol

        //Subsets and Head/Tail Sets
        System.out.println("\nSubset from 'Brian' to 'Wendy': " + treeSet.subSet("Brian", "Wendy")); //Inclusive of both ends
        System.out.println("Head Set till 'Carol': " + treeSet.headSet("Carol")); //Elements before Carol (exclusive)
        System.out.println("Tail Set from 'Brian': " + treeSet.tailSet("Brian")); //Elements from Brian onwards (inclusive)


	}

}
