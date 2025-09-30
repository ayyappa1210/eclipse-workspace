package com.stream.operations;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class ElementFrequency {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String> listOfString = Arrays.asList("Pen", "Eraser", "Note Book", "Pen", "Pencil", "Stapler", "Note Book", "Pencil");
		Map<String,Long> stationeryCountMap= listOfString.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		System.out.println(stationeryCountMap);

	}

}
