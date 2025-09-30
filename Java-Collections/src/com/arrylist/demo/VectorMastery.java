package com.arrylist.demo;

import java.util.Enumeration;
import java.util.Vector;

public class VectorMastery {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Vector<String> myVector = new Vector<>(4,2);
		
		System.out.println("Initial capacity: "+myVector.capacity());
		System.out.println("vector size: "+myVector.size());
		
		myVector.add("Apple");
		myVector.add("Banana");
		myVector.add("Cherry");
		myVector.add("Grape");
		
		//After adding 4 elements
		System.out.println("capacity: "+myVector.capacity());
		System.out.println("size: "+myVector.size());
		System.out.println("Vector: "+myVector);
		
		myVector.add("Guava");
		//After adding 5th element
		System.out.println("capacity: "+myVector.capacity()); //(4+2=6)
		System.out.println("Size: "+myVector.size());
		System.out.println("vector:"+myVector);
		
		//Accessing elements
		System.out.println("Element at index 2: "+myVector.get(2));
		System.out.println("Element at index 2: "+myVector.elementAt(2));
	
		System.out.println("First Element: "+myVector.firstElement());
		System.out.println("Last Element: "+myVector.lastElement());
		
		//Removing Elements
		myVector.remove(1);
		System.out.println("Vector: "+myVector);
		System.out.println("Size: "+myVector.size());
		
		System.out.println(myVector.contains("Banana"));
		System.out.println("Is vector empty?: "+myVector.isEmpty());
		
		myVector.setSize(7); //Setting size larger than current size
        System.out.println("\nAfter setSize(7):");
        System.out.println("Vector: " + myVector);
        System.out.println("Size: " + myVector.size());
        System.out.println("Capacity: " + myVector.capacity());

        myVector.setSize(2); //Setting size smaller than current size
        System.out.println("\nAfter setSize(2):");
        System.out.println("Vector: " + myVector);
        System.out.println("Size: " + myVector.size());
        System.out.println("Capacity: " + myVector.capacity());

        myVector.ensureCapacity(10);
        System.out.println("\nAfter ensureCapacity(10):");
        System.out.println("Capacity: " + myVector.capacity());

        // 5. Iterating using Enumeration (legacy way)
        System.out.println("\nIterating using Enumeration:");
        Enumeration<String> vEnum = myVector.elements();
        while (vEnum.hasMoreElements()) {
            System.out.println(vEnum.nextElement());
        }

        // 6. Iterating using enhanced for loop (modern way - preferred)
        System.out.println("\nIterating using enhanced for loop:");
        for (String str : myVector) {
            System.out.println(str);
        }

        //7. Clearing the vector
        myVector.clear();
        System.out.println("\nAfter clear():");
        System.out.println("Vector: " + myVector);
        System.out.println("Size: " + myVector.size());
        System.out.println("Is Empty? " + myVector.isEmpty());

	}

}
