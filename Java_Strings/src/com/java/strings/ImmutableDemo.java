package com.java.strings;

final class Employee {
	final String panCardNumber;

	public Employee(String panCardNumber) {
		super();
		this.panCardNumber = panCardNumber;
	}

	public String getPanCardNumber() {
		return panCardNumber;
	}

}

public class ImmutableDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee emp = new Employee("GINPP1185C");
		System.out.println(emp.getPanCardNumber());

	}

}
