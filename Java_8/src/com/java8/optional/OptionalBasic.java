package com.java8.optional;

import java.util.Optional;

public class OptionalBasic {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Optional<String> name=Optional.of("Alice");
		if(name.isPresent()) {
			System.out.println("Name is present: "+name.get());
		}
		
		Optional<String> emptyName=Optional.empty();
		System.out.println("Empty Name: "+emptyName.orElse("UnKNOWN"));
		
		String name1 =null;
		Optional<String> nullName = Optional.ofNullable(name1);
		System.out.println("NUll name: "+nullName.orElse("unknown"));

	}

}
