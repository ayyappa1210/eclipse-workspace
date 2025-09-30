package com.regex.demo;

import java.util.regex.Pattern;

public class RegExDemo3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// [abc] means a or b or c
		
		System.out.println(Pattern.matches("[abc]", "a"));
		System.out.println(Pattern.matches("[abc]", "b"));
		System.out.println(Pattern.matches("[abc]", "c"));
		System.out.println(Pattern.matches("[abc]", "s"));
		System.out.println(Pattern.matches("[abc]", "ab"));
		
		// [^abc] means any character except a or b or c
		System.out.println("--------------------------");
		
		System.out.println(Pattern.matches("[^abc]", "a"));
		System.out.println(Pattern.matches("[^abc]", "b"));
		System.out.println(Pattern.matches("[^abc]", "c"));
		System.out.println(Pattern.matches("[^abc]", "s"));
		System.out.println(Pattern.matches("[^abc]", "ab"));

	}

}
