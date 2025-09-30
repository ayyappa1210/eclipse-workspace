package com.java.oops;

class Person {
	private int id;
	private String name;
	private Passport passport;

	public Person(int id, String name) {
		this.id = id;
		this.name = name;
	}

	public void setPassport(Passport passport) {
		this.passport = passport;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getId() {
		return id;
	}

	public Passport getPassport() {
		return passport;
	}
	

}

class Passport {
	private int passportNumber;
	private Person person;

	public Passport(int passportNumber) {
		this.passportNumber = passportNumber;
	}

	public void setPerson(Person person) {
		this.person = person;
	}

	public int getPassportNumber() {
		return passportNumber;
	}

	public void setPassportNumber(int passportNumber) {
		this.passportNumber = passportNumber;
	}

	public Person getPerson() {
		return person;
	}
	
}
public class OneToOneDemo {
	public static void main(String[] args) {
		
		Person person = new Person(4105,"Ayyappa");
		Passport passport = new Passport(12345);
		person.setPassport(passport);
		passport.setPerson(person);
		
		System.out.println(person.getName()+" has passport number "+person.getPassport().getPassportNumber());
		System.out.println(passport.getPassportNumber()+" belongs to "+passport.getPerson().getName());
		
		
		
	}
}
