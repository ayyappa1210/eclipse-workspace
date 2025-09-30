package com.arrylist.demo;

import java.util.LinkedList;

public class LinkedListMastery {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		LinkedList<String> fruits = new LinkedList<>();

		fruits.add("apple");
		fruits.add("Mosambi");
		fruits.add("apple");
		fruits.add(null);
		fruits.add("banana");
		

		System.out.println("initial list: " + fruits);
		
		fruits.add(1,"Date");
		
		System.out.println(fruits);
		
		fruits.addFirst("Avacado");
		fruits.addLast("Water melon");
		
		System.out.println(fruits);
		
		fruits.set(1, "Grape");
		System.out.println(fruits);
		
		fruits.removeFirst();
		fruits.removeLast();
		System.out.println(fruits);
		
		

	}

}
