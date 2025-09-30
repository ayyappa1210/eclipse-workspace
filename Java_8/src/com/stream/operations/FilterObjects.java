package com.stream.operations;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

class Person {
	String name;
	int age;
	public Person(String name, int age) {
		super();
		this.name = name;
		this.age = age;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	@Override
	public String toString() {
		return "Person [name=" + name + ", age=" + age + "]";
	}
	
	
}
public class FilterObjects {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Person> persons = Arrays.asList(new Person("Alice",25),
											new Person("Bob",30),
											new Person("Charlie",22),
											new Person("David",35));
		
		List<Person> filteredPersons= persons.stream().filter(person -> person.getAge() > 28).collect(Collectors.toList());
		System.out.println(filteredPersons);

	}

}
