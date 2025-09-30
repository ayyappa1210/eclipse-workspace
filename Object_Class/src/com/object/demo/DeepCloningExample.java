package com.object.demo;
class Emp implements Cloneable {
	String name;
	Dept department;
	public Emp(String name, Dept department) {
		super();
		this.name = name;
		this.department = department;
	}
	@Override
	public Emp clone() throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		Emp clonedEmployee= (Emp)super.clone(); //shallow clone first
		
		clonedEmployee.department=this.department.clone();
		return clonedEmployee;
	}
	@Override
	public String toString() {
		return "Emp [name=" + name + ", department=" + department.departmentName + "]";
	}
	
	
	
	
}
class Dept implements Cloneable{
	String departmentName;

	public Dept(String departmentName) {
		super();
		this.departmentName = departmentName;
	}

	@Override
	public Dept clone() throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		return (Dept)super.clone();
	}

	@Override
	public String toString() {
		return "Dept [departmentName=" + departmentName + "]";
	}
	
	
	
	
}
public class DeepCloningExample {

	public static void main(String[] args) throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		Dept dept = new Dept("Software Engineering");
		Emp emp1 = new Emp("John Doe", dept);

        System.out.println("Original Employee (emp1): " + emp1);

        Emp emp2 = emp1.clone(); // Deep clone
        System.out.println("Cloned Employee (emp2): " + emp2);
        
     // Modify the department of the cloned employee
        emp2.department.departmentName = "Data Science";
        emp2.name = "Jane Doe";

        System.out.println("\nAfter modifying emp2:");
        System.out.println("Original Employee (emp1): " + emp1); // No change in emp1!
        System.out.println("Cloned Employee (emp2): " + emp2);
	}

}
