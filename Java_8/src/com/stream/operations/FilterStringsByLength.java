package com.stream.operations;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FilterStringsByLength {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<String> names = Arrays.asList("Alice","Bob","Charlie","David","Eve");
		List<String> namesAfterFilter = names.stream().filter(name -> name.length() > 4).collect(Collectors.toList());
		System.out.println(namesAfterFilter);

	}

}
