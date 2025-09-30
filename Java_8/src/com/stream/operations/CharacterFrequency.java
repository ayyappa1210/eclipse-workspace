package com.stream.operations;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CharacterFrequency {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String inputString = "Java Concept Of The Day";
		Map<Character,Long> charCountMap= inputString.chars().mapToObj(c -> (char)c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		System.out.println(charCountMap);

	}

}
