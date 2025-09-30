package com.map.demo;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class HashMapManipulation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<String, Integer> studentScores = new HashMap<>();

		// put(K key, V value)
		Integer oldValue1 = studentScores.put("Alice", 98);
		System.out.println(studentScores + " " + oldValue1);

		Integer oldValue2 = studentScores.put("Bob", 88);
		System.out.println(studentScores + " " + oldValue2);

		Integer oldValue3 = studentScores.put("Alice", 95);
		System.out.println(studentScores + " " + oldValue3);

		System.out.println("---putAll()---");
		HashMap<String, Integer> newStudents = new HashMap<String, Integer>();
		newStudents.put("Charlie", 92);
		newStudents.put("David", 78);
		newStudents.put("Bob", 90);

		studentScores.putAll(newStudents);
		System.out.println("After putAll () method: ");
		System.out.println(studentScores);

		System.out.println("---remove(Object key)---");

		Integer removedValue1 = studentScores.remove("David");
		System.out.println(studentScores + " " + removedValue1);

		Integer removedValue2 = studentScores.remove("Eve");
		System.out.println(removedValue2 + " " + studentScores);

		System.out.println("---remove(Object key, Object value) (Java 8+)---");
		boolean removedEntry1 = studentScores.remove("Bob", 77);
		System.out.println(studentScores + " Removed:" + removedEntry1);

		boolean removedEntry2 = studentScores.remove("Bob", 90);
		System.out.println(studentScores + " Removed:" + removedEntry2);

		System.out.println("--- get(Object key) ---");
		Integer gradeAlice = studentScores.get("Alice");
		System.out.println("Alice Grade: " + gradeAlice);

		Integer gradeEve = studentScores.get("Eve");
		System.out.println("Eve Grade: " + gradeEve);

		System.out.println("--- containsKey(Object key) ---");
		System.out.println("contains key 'Charlie'? " + studentScores.containsKey("Charlie"));
		System.out.println("contains key 'Bob'? " + studentScores.containsKey("Bob"));

		System.out.println("--- containsValue(Object value) ---");

		System.out.println("contains value 92? " + studentScores.containsValue(92));
		System.out.println("contains value 99? " + studentScores.containsValue(99));
		
		System.out.println("--- isEmpty() ---");
		System.out.println("is studentScores empty? "+studentScores.isEmpty());
		HashMap<String,Integer> emptyMap = new HashMap<>();
		System.out.println("is emptyMap empty? "+emptyMap.isEmpty());
		
		 System.out.println("--- keySet() ---");
		 System.out.println("Keys: "+studentScores.keySet());
		 
		 
		 
		 System.out.println("--- values() ---");
		 System.out.println("Values: "+studentScores.values());
		 
		 System.out.println("--- entrySet() ---");
		 Set<Map.Entry<String,Integer>> entrySet = studentScores.entrySet();
		 for(Map.Entry<String,Integer> entry:entrySet) {
			 System.out.println("Entry: "+entry.getKey()+"-> "+entry.getValue());
		 }
		 
		 System.out.println("--- size() ---");
		 System.out.println("Size of students: "+studentScores.size());
		 
		 System.out.println("--- clear() ---");
		 studentScores.clear();
		 System.out.println("studentScores after clear: "+studentScores);
		 System.out.println("isEmpty?: "+studentScores.isEmpty());
		 System.out.println("size: "+studentScores.size());

	}

}
