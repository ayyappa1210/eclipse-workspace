package com.regex.demo;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegExDemo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String regEx =".r";
		Pattern pattern = Pattern.compile(regEx);
		Matcher matcher = pattern.matcher("ar");
		boolean isMatches = matcher.matches();
		System.out.println(isMatches);
		
		//shorthand way
		
		boolean isMatched = Pattern.compile(".s").matcher("as").matches();
		System.out.println(isMatched);
		
		boolean isMatching = Pattern.compile(".s").matcher("aS").matches();
		System.out.println(isMatching);

	}

}
