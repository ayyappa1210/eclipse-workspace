package com.arrylist.demo;

import java.util.ArrayList;

public class ArrayListMastery {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList<String> fruits = new ArrayList<>();
		
		System.out.println("--- add(E e) ---");
		
		fruits.add("Apple");
		fruits.add("Banana");
		fruits.add("Cherry");
		
		
		System.out.println("after adding elements to the list: "+fruits);
		System.out.println(fruits.toString());
		
		System.out.println("--- add(int index, E element) ---");
		
		fruits.add(1, "Orange");
		fruits.add(0,"Grape");
		
		System.out.println("List after adding element at index 1"+fruits);
		
		System.out.println("--- addAll(Collection<? extends E> c) ---");
		
		ArrayList<String> citrusFruits = new ArrayList<>();
		citrusFruits.add("Lemon");
		citrusFruits.add("Lime");
		
		fruits.addAll(citrusFruits);
		
		System.out.println("after adding collection to the fruits list: "+fruits);
		
		System.out.println("--- addAll(int index, Collection<? extends E> c) ---");
		ArrayList<String> berries = new ArrayList<>();
		berries.add("Strawberry");
		berries.add("Blueberry");
		
		fruits.addAll(2, berries);
		
		System.out.println("after adding berries collection at index 2: "+fruits);
		
		 System.out.println("--- set(int index, E element) ---");
		 fruits.set(0, "Pineapple");
		 
		 System.out.println("after replacing element at index 0: "+fruits);
		 
		 System.out.println("--- remove(int index) ---");
		 String removedElement = fruits.remove(1);
		 System.out.println("list after removing "+removedElement+" from the list: "+fruits);
		 
		 System.out.println("--- remove(Object o) ---");
		 
		 fruits.remove("Banana");
		 
		 System.out.println("Is Banana removed from list?: "+fruits);
		 
		 System.out.println("--- get(int index) ---");
		String fruitAtIndex = fruits.get(0);
		System.out.println("fruit available at index 0: "+fruitAtIndex);
		
		System.out.println("--- size() ---");
		System.out.println("Current size of list: "+fruits.size()); 
		
		System.out.println("--- isEmpty() ---");
		System.out.println("is list empty? "+fruits.isEmpty());
		
		System.out.println("--- contains(Object o) ---");
		System.out.println("is list contained specified object? "+fruits.contains("Cherry"));
		System.out.println("is list contained specified object? "+fruits.contains("Mango"));
		
		System.out.println("--- indexOf(Object o) ---");
		System.out.println("index of specified element: "+fruits.indexOf("Orange"));
		System.out.println("index of specified element: "+fruits.indexOf("Grape"));
		
		fruits.add("Orange");
		System.out.println("List :"+fruits);
		System.out.println("--- lastIndexOf(Object o) ---");
		System.out.println("index of specified element: "+fruits.lastIndexOf("Orange"));
		System.out.println("index of specified element: "+fruits.lastIndexOf("Grape"));
		 

	}

}
