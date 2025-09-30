package com.map.demo;

import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 // Creating a LinkedHashMap with default initial capacity and load factor,
        // maintaining insertion order.
        LinkedHashMap<String, String> favoriteColorsInsertionOrder = new LinkedHashMap<>();

        favoriteColorsInsertionOrder.put("Alice", "Blue");
        favoriteColorsInsertionOrder.put("Bob", "Green");
        favoriteColorsInsertionOrder.put("Charlie", "Red");
        favoriteColorsInsertionOrder.put("David", "Purple");
        favoriteColorsInsertionOrder.put("Eve", "Yellow");

        System.out.println("Favorite Colors (Insertion Order): " + favoriteColorsInsertionOrder);

        // Accessing elements - order remains the same
        System.out.println("Alice's favorite color: " + favoriteColorsInsertionOrder.get("Alice"));

        // Inserting an existing key - order remains, value is updated
        favoriteColorsInsertionOrder.put("Bob", "Teal");
        System.out.println("Favorite Colors after updating Bob's color: " + favoriteColorsInsertionOrder);

        // Iterating through the LinkedHashMap - maintains insertion order
        System.out.println("\nIterating through Favorite Colors (Insertion Order):");
        for (Map.Entry<String, String> entry : favoriteColorsInsertionOrder.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        System.out.println("\n--------------------------------------------------\n");

        // Creating a LinkedHashMap that maintains access order
        LinkedHashMap<String, String> lastAccessedCache = new LinkedHashMap<>(16, 0.75f, true);

        lastAccessedCache.put("PageA", "Content of Page A");
        lastAccessedCache.put("PageB", "Content of Page B");
        lastAccessedCache.put("PageC", "Content of Page C");

        System.out.println("Initial Last Accessed Cache: " + lastAccessedCache);

        // Accessing elements - moves them to the end (most recently accessed)
        System.out.println("Accessing PageB: " + lastAccessedCache.get("PageB"));
        System.out.println("Last Accessed Cache after accessing PageB: " + lastAccessedCache);

        System.out.println("Accessing PageA: " + lastAccessedCache.get("PageA"));
        System.out.println("Last Accessed Cache after accessing PageA: " + lastAccessedCache);

        // Inserting an existing key - moves it to the end
        lastAccessedCache.put("PageC", "Updated Content of Page C");
        System.out.println("Last Accessed Cache after updating PageC: " + lastAccessedCache);

        // Iterating through the LinkedHashMap (Access Order)
        System.out.println("\nIterating through Last Accessed Cache (Access Order):");
        for (Map.Entry<String, String> entry : lastAccessedCache.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        System.out.println("\n--------------------------------------------------\n");

        // Example of using removeEldestEntry for a fixed-size cache
        int cacheSize = 3;
        LinkedHashMap<String, String> fixedSizeCache = new LinkedHashMap<String, String>(cacheSize, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<String, String> eldest) {
                return size() > cacheSize;
            }
        };

        fixedSizeCache.put("Key1", "Value1");
        fixedSizeCache.put("Key2", "Value2");
        fixedSizeCache.put("Key3", "Value3");
        System.out.println("Fixed Size Cache (Initial): " + fixedSizeCache);

        fixedSizeCache.put("Key4", "Value4"); // Key1 (eldest) will be removed
        System.out.println("Fixed Size Cache after adding Key4: " + fixedSizeCache);

        fixedSizeCache.get("Key2"); // Access Key2, moves it to the end
        fixedSizeCache.put("Key5", "Value5"); // Key3 (eldest) will be removed
        System.out.println("Fixed Size Cache after accessing Key2 and adding Key5: " + fixedSizeCache);
	}

}
