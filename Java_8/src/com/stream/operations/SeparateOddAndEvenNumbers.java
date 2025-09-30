package com.stream.operations;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class SeparateOddAndEvenNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> listOfIntegers = Arrays.asList(71, 18, 42, 21, 67, 32, 95, 14, 56, 87);
		Map<Boolean,List<Integer>> oddEvenNumbersMap= listOfIntegers.stream().collect(Collectors.partitioningBy(i ->i%2 ==0));
		System.out.println(oddEvenNumbersMap);
		
		for(Map.Entry<Boolean, List<Integer>> entry:oddEvenNumbersMap.entrySet()) {
			if(entry.getKey()) {
				System.out.println("Even Numbers");
			}
			else {
				System.out.println("Odd Numbers");
			}
			System.out.println("---------------------");
			List<Integer> list=entry.getValue();
			System.out.println(list);
		}

	}

}
