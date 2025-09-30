package com.java8.optional;

import java.util.Optional;

public class OptionalChaining {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Optional<String> name = Optional.of("Alice");
		int length=name.map(String::length).orElse(0);
		System.out.println(length);

	}

}
