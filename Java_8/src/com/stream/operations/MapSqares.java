package com.stream.operations;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MapSqares {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> numbers = Arrays.asList(1,2,3,4,5);
		numbers.stream().map(n -> n*n).collect(Collectors.toList()).forEach(n -> System.out.println(n));

	}

}
