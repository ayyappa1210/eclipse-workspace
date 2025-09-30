package com.java.oops;

class Employee {
	int psNum;
	String empName;

	Employee(int psNum, String empName) {
		this.psNum = psNum;
		this.empName = empName;
	}

	public void display() {
		// TODO Auto-generated method stub
		System.out.println(this.psNum + " " +this.empName);

	}
}

public class ClassDemo {
	public static void main(String[] args) {
		Employee emp1 = new Employee(40020520, "Ayyappa");
		emp1.display();
	}

}
