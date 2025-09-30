package com.object.demo;

class Employee implements Cloneable {
	String name;
	Department department;

	public Employee(String name, Department department) {
		super();
		this.name = name;
		this.department = department;
	}

	@Override
	public String toString() {
		return "Employee [name=" + name + ", department=" + department.departmentName + "]";
	}

	@Override
	protected Object clone() throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		return super.clone();
	}

}

class Department {
	String departmentName;

	public Department(String departmentName) {
		super();
		this.departmentName = departmentName;
	}

}

public class ShallowCloningExample {

	public static void main(String[] args) throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		Department dept = new Department("Software Engineering");

		Employee emp1 = new Employee("John", dept);

		System.out.println("Original Employee (emp1):" + emp1.toString());

		Employee emp2 = (Employee) emp1.clone();

		System.out.println("Cloned Employee (emp2):" + emp2.toString());
		
		emp2.department.departmentName="Data Science";
		

        System.out.println("\nAfter modifying emp2's department:");
        System.out.println("Original Employee (emp1):" + emp1.toString()); // Shows the change! (Shallow Cloning)
        System.out.println("Cloned Employee (emp2):" + emp2.toString());
        
        System.out.println(emp1.hashCode()+" "+emp2.hashCode());
        System.out.println(emp1.department.hashCode()+" "+emp2.department.hashCode());

	}

}
