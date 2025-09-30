package com.stream.operations;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class DistinctElements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> numbers = Arrays.asList(1, 2, 2, 4, 5, 4, 1, 6, 8, 6);
		List<String> names = Arrays.asList("Alice", "Bob", "Alice", "Charlie", "David", "Charlie");

		numbers.stream().distinct().collect(Collectors.toList()).forEach(System.out::println);
		names.stream().distinct().collect(Collectors.toList()).forEach(System.out::println);

	}

}
