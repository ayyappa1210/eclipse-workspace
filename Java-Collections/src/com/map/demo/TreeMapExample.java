package com.map.demo;

import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;

public class TreeMapExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		   // 1. TreeMap with Natural Ordering (for keys that implement Comparable)
        System.out.println("--- TreeMap with Natural Ordering (Integer Keys) ---");
        TreeMap<Integer, String> studentAges = new TreeMap<>();
        studentAges.put(30, "Alice");
        studentAges.put(20, "Bob");
        studentAges.put(25, "Charlie");
        studentAges.put(20, "Robert"); // Duplicate key, value is overwritten
        studentAges.put(35, "David");

        System.out.println("Student Ages (Natural Order of Keys): " + studentAges);

        // Accessing elements (ordered by key)
        System.out.println("First student (youngest): " + studentAges.firstEntry());
        System.out.println("Last student (oldest): " + studentAges.lastEntry());
        System.out.println("Age of Alice: " + studentAges.get(30));

        // Navigating the sorted map
        System.out.println("Students younger than 25: " + studentAges.headMap(25)); // Exclusive of 25
        System.out.println("Students aged 25 or older: " + studentAges.tailMap(25)); // Inclusive of 25
        System.out.println("Students between 20 (inclusive) and 30 (exclusive): " + studentAges.subMap(20, 30));

        System.out.println("\n--- TreeMap with Natural Ordering (String Keys) ---");
        TreeMap<String, Integer> cityPopulations = new TreeMap<>();
        cityPopulations.put("New York", 8000000);
        cityPopulations.put("London", 9000000);
        cityPopulations.put("Tokyo", 13000000);
        cityPopulations.put("Beijing", 21000000);

        System.out.println("City Populations (Natural Order of Keys - Alphabetical): " + cityPopulations);

        System.out.println("\n--- TreeMap with Custom Comparator (Reverse Order of Integer Keys) ---");
        TreeMap<Integer, String> studentAgesReverseOrder = new TreeMap<>(Comparator.reverseOrder());
        studentAgesReverseOrder.put(30, "Alice");
        studentAgesReverseOrder.put(20, "Bob");
        studentAgesReverseOrder.put(25, "Charlie");
        studentAgesReverseOrder.put(35, "David");

        System.out.println("Student Ages (Reverse Order of Keys): " + studentAgesReverseOrder);

        System.out.println("\n--- TreeMap with Custom Comparator (Case-Insensitive Order of String Keys) ---");
        TreeMap<String, Integer> caseInsensitiveCities = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
        caseInsensitiveCities.put("New York", 8000000);
        caseInsensitiveCities.put("london", 9000000);
        caseInsensitiveCities.put("TOKYO", 13000000);
        caseInsensitiveCities.put("beijing", 21000000);

        System.out.println("Case-Insensitive City Populations: " + caseInsensitiveCities);

        System.out.println("\n--- Navigating and Modifying TreeMap ---");
        System.out.println("First entry: " + studentAges.firstEntry());
        System.out.println("Last entry: " + studentAges.lastEntry());
        System.out.println("Entry just greater than key 22: " + studentAges.higherEntry(22));
        System.out.println("Entry just less than key 28: " + studentAges.lowerEntry(28));
        System.out.println("Key just greater than 22: " + studentAges.higherKey(22));
        System.out.println("Key just less than 28: " + studentAges.lowerKey(28));

        System.out.println("Polling (removing) the first entry: " + studentAges.pollFirstEntry());
        System.out.println("TreeMap after pollFirstEntry(): " + studentAges);

        System.out.println("Polling (removing) the last entry: " + studentAges.pollLastEntry());
        System.out.println("TreeMap after pollLastEntry(): " + studentAges);

        System.out.println("\n--- Iterating through TreeMap (Sorted Order) ---");
        System.out.println("Iterating through keys (sorted):");
        for (Integer age : studentAges.keySet()) {
            System.out.println("Age: " + age);
        }

        System.out.println("\nIterating through values (sorted by key):");
        for (String name : studentAges.values()) {
            System.out.println("Name: " + name);
        }

        System.out.println("\nIterating through entries (sorted by key):");
        for (Map.Entry<Integer, String> entry : studentAges.entrySet()) {
            System.out.println("Age: " + entry.getKey() + ", Name: " + entry.getValue());
        }
	}

}
