package com.regex.demo;

import java.util.regex.Pattern;

public class RegExDemo6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// [ab]?  means a or b comes once or not at all
		
		System.out.println(Pattern.matches("[ab]?", "a"));
		System.out.println(Pattern.matches("[ab]?", "b"));
		System.out.println(Pattern.matches("[ab]?", ""));
		System.out.println(Pattern.matches("[ab]?", "ab"));
		System.out.println(Pattern.matches("[ab]?", "aaa"));
		
		System.out.println("----------------------------");
		
		//[ab]+ means a or b comes once or multiple times (or) a and b comes once or multiple times
		System.out.println(Pattern.matches("[ab]+", "a"));
		System.out.println(Pattern.matches("[ab]+", "aaa"));
		System.out.println(Pattern.matches("[ab]+", "b"));
		System.out.println(Pattern.matches("[ab]+", "bb"));
		System.out.println(Pattern.matches("[ab]+", "ab"));
		System.out.println(Pattern.matches("[ab]+", "aabbb"));
		System.out.println(Pattern.matches("[ab]+", "aaazb"));
		
		System.out.println("--------------------------------");
		
		//[ab]* means a or b comes zero or mutliple (or) a and b comes zero or more times
		
		System.out.println(Pattern.matches("[ab]*", ""));
		System.out.println(Pattern.matches("[ab]*", "a"));
		System.out.println(Pattern.matches("[ab]*", "aa"));
		System.out.println(Pattern.matches("[ab]*", "b"));
		System.out.println(Pattern.matches("[ab]*", "bbb"));
		System.out.println(Pattern.matches("[ab]*", "abab"));
		System.out.println(Pattern.matches("[ab]*", "aabbb"));
		System.out.println(Pattern.matches("[ab]*", "azbb"));

	}

}
