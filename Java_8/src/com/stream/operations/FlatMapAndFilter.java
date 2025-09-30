package com.stream.operations;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FlatMapAndFilter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<List<Integer>> nestedLists = Arrays.asList(Arrays.asList(1, 2, 3), Arrays.asList(4, 5),
				Arrays.asList(6, 7, 8));

		nestedLists.stream().flatMap(List::stream).filter(n -> n % 2 == 0).collect(Collectors.toList())
				.forEach(System.out::println);
	}

}
