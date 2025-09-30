package com.java8.optional;

import java.util.Optional;

public class OptionalException {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Optional<String> emptyName = Optional.empty();
		String name=emptyName.orElseThrow(()->new RuntimeException("Name is missing"));
		System.out.println(name);
	}

}
