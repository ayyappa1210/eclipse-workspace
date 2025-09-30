package com.stream.operations;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MultipleOfFive {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> listOfIntegers = Arrays.asList(45, 12, 56, 15, 24, 75, 31, 89);
		listOfIntegers.stream().filter(i -> i % 5 == 0).collect(Collectors.toList()).forEach(System.out::println);

	}

}
