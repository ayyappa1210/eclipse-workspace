package com.regex.demo;

import java.util.regex.Pattern;

public class RegExDemo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// (.) dot represents a single any character
		System.out.println(Pattern.matches(".f", "ef"));
		System.out.println(Pattern.matches(".f", "ek"));
		System.out.println(Pattern.matches(".f", "ase"));
		System.out.println(Pattern.matches("..f", "egf"));

	}

}
