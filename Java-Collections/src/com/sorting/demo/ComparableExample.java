package com.sorting.demo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Student implements Comparable<Student> {
    private int rollNumber;
    private String name;
    private int age;

    public Student(int rollNumber, String name, int age) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.age = age;
    }

    public int getRollNumber() {
        return rollNumber;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    @Override
    public int compareTo(Student other) {
        // Compare based on roll number (natural ordering)
        return Integer.compare(this.rollNumber, other.rollNumber);
    }

    @Override
    public String toString() {
        return "Student{rollNumber=" + rollNumber + ", name='" + name + '\'' + ", age=" + age + '}';
    }
}
public class ComparableExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 List<Student> students = new ArrayList<>();
	        students.add(new Student(105, "Bob", 22));
	        students.add(new Student(101, "Alice", 20));
	        students.add(new Student(103, "Charlie", 21));

	        System.out.println("Before sorting (natural order - rollNumber):");
	        for (Student student : students) {
	            System.out.println(student);
	        }

	        Collections.sort(students); // Uses the compareTo method of Student
	        System.out.println("\nAfter sorting (natural order - rollNumber):");
	        for (Student student : students) {
	            System.out.println(student);
	        }
	}

}
