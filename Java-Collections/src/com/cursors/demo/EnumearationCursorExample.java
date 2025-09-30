package com.cursors.demo;

import java.util.Enumeration;
import java.util.Vector;

public class EnumearationCursorExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

        // 1. Create a Vector (Enumeration works with Vectors)
        Vector<String> programmingLanguages = new Vector<>();
        programmingLanguages.add("Java");
        programmingLanguages.add("Python");
        programmingLanguages.add("C++");
        programmingLanguages.add("JavaScript");
        programmingLanguages.add("C#");

        // 2. Get the Enumeration from the Vector
        Enumeration<String> enumeration = programmingLanguages.elements();

        // 3. Iterate through the elements using the Enumeration
        System.out.println("Iterating using Enumeration:");
        while (enumeration.hasMoreElements()) {
            String language = enumeration.nextElement();
            System.out.println(language);
        }

	}

}
