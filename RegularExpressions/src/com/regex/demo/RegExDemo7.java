package com.regex.demo;

import java.util.regex.Pattern;

public class RegExDemo7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// X {n} means x occurs n times
		System.out.println(Pattern.matches("a{3}", "aaa"));
		System.out.println(Pattern.matches("a{3}", "aa"));
		System.out.println(Pattern.matches("a{3}", ""));
		System.out.println(Pattern.matches("a{3}", "b"));
		
		System.out.println("---------------------------");
		
		// x {n,} x occurs  n times or more
		System.out.println(Pattern.matches("a{3,}", "aaa"));
		System.out.println(Pattern.matches("a{3,}", "aaaa"));
		
		// x {y,z} x occurs at least y times but less than or equal to z times.
		System.out.println(Pattern.matches("a{3,6}", "aaa"));
		System.out.println(Pattern.matches("a{3,6}", "aaaaa"));
		System.out.println(Pattern.matches("a{3,6}", "aa"));
		
		
		
		
	}

}
