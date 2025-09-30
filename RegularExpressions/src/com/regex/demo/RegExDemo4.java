package com.regex.demo;

import java.util.regex.Pattern;

public class RegExDemo4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// [a-zA-Z] means any character that is a-z or A-Z
		System.out.println(Pattern.matches("[a-zA-Z]", "a"));
		System.out.println(Pattern.matches("[a-zA-Z]", "A"));
		System.out.println(Pattern.matches("[a-zA-Z]", "p"));
		System.out.println(Pattern.matches("[a-zA-Z]", "Z"));
		System.out.println(Pattern.matches("[a-zA-Z]", "az"));
		
		System.out.println("-------------");
		
		// [a-d[m-p]] means any character that is a-d or m-p
		
		System.out.println(Pattern.matches("[a-d[m-p]]", "a"));
		System.out.println(Pattern.matches("[a-d[m-p]]", "m"));
		System.out.println(Pattern.matches("[a-d[m-p]]", "p"));
		System.out.println(Pattern.matches("[a-d[m-p]]", "k"));
		System.out.println(Pattern.matches("[a-d[m-p]]", "az"));
		

	}

}
