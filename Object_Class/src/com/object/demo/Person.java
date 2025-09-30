package com.object.demo;

import java.util.Objects;

public class Person extends Object {
	String name;
	int age;

	public Person(String name, int age) {
		this.name = name;
		this.age = age;
	}

	@Override
	public String toString() {
		return "Person [name=" + name + ", age=" + age + "]";
	}

	@Override
	public int hashCode() {
		// TODO Auto-generated method stub
		return Objects.hash(age, name);
	}

	@Override
	public boolean equals(Object obj) {
		// TODO Auto-generated method stub
		if (this == obj)
			return true;
		if (obj == null || this.getClass() != obj.getClass())
			return false;
		Person p = (Person) obj;
		return (age == p.age) && Objects.equals(name, p.name);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Person p1 = new Person("Alice", 30);
		Person p2 = new Person("Bob", 28);

		System.out.println(p1);
		System.out.println(p2.toString());

		Object obj = new Object();
		System.out.println(obj.toString());

		System.out.println(p1.equals(p2));

		Person p3 = new Person("Alice", 30);

		System.out.println(p1.equals(p3));

		System.out.println(p1.hashCode() == p3.hashCode());

		System.out.println(p1.hashCode() == p2.hashCode());
		System.out.println(p1.getClass());
		System.out.println(p1.getClass().getName());

	}

}
