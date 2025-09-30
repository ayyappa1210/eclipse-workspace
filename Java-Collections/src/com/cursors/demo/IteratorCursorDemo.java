package com.cursors.demo;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class IteratorCursorDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// 1. Create an ArrayList (Iterators work with various collections)
        List<String> programmingLanguages = new ArrayList<>();
        programmingLanguages.add("Java");
        programmingLanguages.add("Python");
        programmingLanguages.add("C++");
        programmingLanguages.add("JavaScript");
        programmingLanguages.add("C#");

        // 2. Get the Iterator
        Iterator<String> iterator = programmingLanguages.iterator();

        // 3. Iterate using the Iterator
        System.out.println("Iterating using Iterator:");
        while (iterator.hasNext()) {
            String language = iterator.next();
            System.out.println(language);

            // 4. Removing elements *during* iteration (safe with Iterator)
            if (language.equals("C++")) {
                iterator.remove(); // Safe to remove using Iterator's remove()
            }
        }

        System.out.println("\nAfter removing C++:");
        for (String lang : programmingLanguages) { // Enhanced for loop (after removal)
            System.out.println(lang);
        }

	}

}
