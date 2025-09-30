package com.java.oops;

import java.util.ArrayList;
import java.util.List;

class Department {
	private int id;
	private String name;
	private List<Employee1> empList;
	public Department(int id, String name) {
		super();
		this.id = id;
		this.name = name;
		empList= new ArrayList<Employee1>();
	}
	public void addEmployee(Employee1 e) {
		// TODO Auto-generated method stub
		empList.add(e);
		e.setDepartment(this);
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public List<Employee1> getEmpList() {
		return empList;
	}
	public void setEmpList(List<Employee1> empList) {
		this.empList = empList;
	}
	
	
	
}
class Employee1 {
	private int id;
	private String name;
	private Department department;
	public Employee1(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	
	public void setDepartment(Department department) {
		this.department=department;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	
}
public class OneToManyDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Department dept = new Department(1, "IT");
		
		Employee1 e1 = new Employee1(100, "Alice");
		Employee1 e2 = new Employee1(101,"Bob");
		
		dept.addEmployee(e1);
		dept.addEmployee(e2);
		
		for(Employee1 emp:dept.getEmpList()) {
			System.out.println(emp.getName());
		}

	}

}
