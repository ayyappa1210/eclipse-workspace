package com.set.demo;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class HashSetMastery {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  // 1. Creating a HashSet
        Set<String> programmingLanguages = new HashSet<>();

        // 2. Adding elements
        programmingLanguages.add("Java");
        programmingLanguages.add("Python");
        programmingLanguages.add("C++");
        programmingLanguages.add("JavaScript");
        programmingLanguages.add("Java"); // Duplicate - won't be added
        programmingLanguages.add(null);   // HashSet allows one null element

        System.out.println("HashSet after adding elements: " + programmingLanguages);

        // 3. Checking size
        System.out.println("Size of HashSet: " + programmingLanguages.size());

        // 4. Checking if an element exists
        System.out.println("Contains Java? " + programmingLanguages.contains("Java"));
        System.out.println("Contains C#? " + programmingLanguages.contains("C#")); // False

        // 5. Removing an element
        programmingLanguages.remove("C++");
        System.out.println("HashSet after removing C++: " + programmingLanguages);

        // 6. Iterating using an Iterator
        System.out.println("\nIterating using Iterator:");
        Iterator<String> iterator = programmingLanguages.iterator();
        while (iterator.hasNext()) {
            String language = iterator.next();
            System.out.println(language);
        }

        // 7. Iterating using enhanced for loop (for-each loop)
        System.out.println("\nIterating using enhanced for loop:");
        for (String language : programmingLanguages) {
            System.out.println(language);
        }

        // 8. Clearing the HashSet
        programmingLanguages.clear();
        System.out.println("HashSet after clearing: " + programmingLanguages);
        System.out.println("Is HashSet empty? " + programmingLanguages.isEmpty());

        // --- Demonstrating hashCode() and equals() with a custom class ---
        System.out.println("\nHashSet with a custom class:");

        class Book {
            String title;
            String author;

            public Book(String title, String author) {
                this.title = title;
                this.author = author;
            }

            @Override
            public boolean equals(Object obj) {
                if (this == obj) return true;
                if (obj == null || getClass() != obj.getClass()) return false;
                Book book = (Book) obj;
                return title.equals(book.title) && author.equals(book.author);
            }

            @Override
            public int hashCode() {
                int result = 17;
                result = 31 * result + title.hashCode();
                result = 31 * result + author.hashCode();
                return result;
            }

            @Override
            public String toString() {
                return "Title: " + title + ", Author: " + author;
            }
        }

        Set<Book> books = new HashSet<>();
        books.add(new Book("The Lord of the Rings", "J.R.R. Tolkien"));
        books.add(new Book("Pride and Prejudice", "Jane Austen"));
        books.add(new Book("The Lord of the Rings", "J.R.R. Tolkien")); // Duplicate - won't be added

        System.out.println(books);

        System.out.println("Contains 'The Lord of the Rings'? " + books.contains(new Book("The Lord of the Rings", "J.R.R. Tolkien"))); //true

        // --- Demonstrating retainAll() and removeAll() ---
        System.out.println("\nretainAll() and removeAll():");

        Set<String> set1 = new HashSet<>();
        set1.add("A");
        set1.add("B");
        set1.add("C");

        Set<String> set2 = new HashSet<>();
        set2.add("B");
        set2.add("C");
        set2.add("D");

        set1.retainAll(set2); // Keeps only the common elements (intersection)
        System.out.println("set1 after retainAll(set2): " + set1); // Output: [B, C]

        Set<String> set3 = new HashSet<>();
        set3.add("A");
        set3.add("B");
        set3.add("C");

        Set<String> set4 = new HashSet<>();
        set4.add("B");
        set4.add("C");
        set4.add("D");

        set3.removeAll(set4); // Removes all elements of set4 from set3
        System.out.println("set3 after removeAll(set4): " + set3); // Output: [A]


	}

}
