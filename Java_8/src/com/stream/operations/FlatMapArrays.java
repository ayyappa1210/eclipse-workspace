package com.stream.operations;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FlatMapArrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String[]> arrayOfNames = Arrays.asList(new String[] { "Alice", "Bob" },
				new String[] { "Charlie", "David", "Eve" });

		List<String> names = arrayOfNames.stream().flatMap(Arrays::stream).collect(Collectors.toList());
		System.out.println(names);

	}

}
