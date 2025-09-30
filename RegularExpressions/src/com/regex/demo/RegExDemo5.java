package com.regex.demo;

import java.util.regex.Pattern;

public class RegExDemo5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// [a-z&&[def]] intersection means d or e or f
		
		System.out.println(Pattern.matches("[a-z&&[def]]", "d"));
		System.out.println(Pattern.matches("[a-z&&[def]]", "e"));
		System.out.println(Pattern.matches("[a-z&&[def]]", "f"));
		System.out.println(Pattern.matches("[a-z&&[def]]", "g"));
		System.out.println(Pattern.matches("[a-z&&[def]]", "ee"));
		
		System.out.println("---------------------");
		
		//[a-z&&[^bc]] substraction means any character that is a-z except b and c
		
		System.out.println(Pattern.matches("[a-z&&[^bc]]", "y"));
		System.out.println(Pattern.matches("[a-z&&[^bc]]", "a"));
		System.out.println(Pattern.matches("[a-z&&[^bc]]", "b"));
		System.out.println(Pattern.matches("[a-z&&[^bc]]", "c"));
		
		System.out.println("---------------------");
		
		//[a-z&&[^m-p]] substraction means any character that is a-z except m - p
		
		System.out.println(Pattern.matches("[a-z&&[^m-p]]", "b"));
		System.out.println(Pattern.matches("[a-z&&[^m-p]]", "k"));
		System.out.println(Pattern.matches("[a-z&&[^m-p]]", "p"));
		System.out.println(Pattern.matches("[a-z&&[^m-p]]", "o"));
		

	}

}
