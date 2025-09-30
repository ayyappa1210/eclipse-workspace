package com.stream.operations;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class RemoveDuplicates {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String> listOfString = Arrays.asList("Java", "Python", "C#", "Java", "Kotlin", "Python");
		listOfString.stream().distinct().collect(Collectors.toList()).forEach(s-> System.out.println(s));

	}

}
