package com.java.oops;

class Animal {
    public void makeSound() {
        System.out.println("Generic animal sound");
    }
}

class Dog5 extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Woof!"); 

    }
}

class Cat2 extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Meow!");
    }
}
public class MethodOverridingDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Animal animal1 = new Dog5();
		animal1.makeSound();
		Animal animal2 = new Cat2();
		animal2.makeSound();

	}

}
