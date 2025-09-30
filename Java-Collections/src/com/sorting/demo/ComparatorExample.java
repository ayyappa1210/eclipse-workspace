package com.sorting.demo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class StudentA implements Comparable<StudentA> {
    private int rollNumber;
    private String name;
    private int age;

    public StudentA(int rollNumber, String name, int age) {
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
    public int compareTo(StudentA other) {
        // Compare based on roll number (natural ordering)
        return Integer.compare(this.rollNumber, other.rollNumber);
    }

    @Override
    public String toString() {
        return "Student{rollNumber=" + rollNumber + ", name='" + name + '\'' + ", age=" + age + '}';
    }
}
//Comparator to sort students by name
class SortByName implements Comparator<StudentA> {
 @Override
 public int compare(StudentA s1, StudentA s2) {
     return s1.getName().compareTo(s2.getName());
 }
}

//Comparator to sort students by age
class SortByAge implements Comparator<StudentA> {
 @Override
 public int compare(StudentA s1, StudentA s2) {
     return Integer.compare(s1.getAge(), s2.getAge());
 }
}
public class ComparatorExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 List<StudentA> students = new ArrayList<>();
	        students.add(new StudentA(105, "Bob", 22));
	        students.add(new StudentA(101, "Alice", 20));
	        students.add(new StudentA(103, "Charlie", 21));
	        students.add(new StudentA(102, "Alice", 22)); // Another student with the same name

	        System.out.println("Initial list:");
	        for (StudentA student : students) {
	            System.out.println(student);
	        }

	        // Sorting by name using SortByName Comparator
	        Collections.sort(students, new SortByName());
	        System.out.println("\nAfter sorting by name:");
	        for (StudentA student : students) {
	            System.out.println(student);
	        }

	        // Sorting by age using SortByAge Comparator
	        Collections.sort(students, new SortByAge());
	        System.out.println("\nAfter sorting by age:");
	        for (StudentA student : students) {
	            System.out.println(student);
	        }

	        // Using anonymous inner class for a Comparator (sorting by name in reverse)
	        Collections.sort(students, new Comparator<StudentA>() {
	            @Override
	            public int compare(StudentA s1, StudentA s2) {
	                return s2.getName().compareTo(s1.getName()); // Reverse comparison
	            }
	        });
	        System.out.println("\nAfter sorting by name (reverse) using anonymous inner class:");
	        for (StudentA student : students) {
	            System.out.println(student);
	        }

	        // Using lambda expression for a Comparator (sorting by age in reverse)
	        students.sort((s1, s2) -> Integer.compare(s2.getAge(), s1.getAge()));
	        System.out.println("\nAfter sorting by age (reverse) using lambda expression:");
	        for (StudentA student : students) {
	            System.out.println(student);
	        }

	}

}
