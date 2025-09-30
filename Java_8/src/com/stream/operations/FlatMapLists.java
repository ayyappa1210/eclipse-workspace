package com.stream.operations;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FlatMapLists {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<List<Integer>> nestedLists = Arrays.asList(Arrays.asList(1, 2, 3), Arrays.asList(4, 5),
				Arrays.asList(6, 7, 8));
		List<Integer> flattenedList = nestedLists.stream().flatMap(List::stream) // Function: List::stream
				.collect(Collectors.toList());
		System.out.println(flattenedList);
	}

}
