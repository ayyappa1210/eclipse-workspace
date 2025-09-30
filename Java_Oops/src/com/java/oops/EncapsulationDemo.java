package com.java.oops;

class Teacher5 {
	private int id;
	private String name;
	private int age;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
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
	

}
public class EncapsulationDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Teacher5 p = new Teacher5();
		p.setId(1);
		p.setName("Ayyappa");
		p.setAge(25);
		System.out.println(p.getId());
		System.out.println(p.getName());
		System.out.println(p.getAge());

	}

}
