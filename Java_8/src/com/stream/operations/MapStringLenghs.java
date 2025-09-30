package com.stream.operations;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MapStringLenghs {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<String> names = Arrays.asList("Alice","Bob","Charlie");
		names.stream().map(String::length).collect(Collectors.toList()).forEach(System.out::println);

	}

}
