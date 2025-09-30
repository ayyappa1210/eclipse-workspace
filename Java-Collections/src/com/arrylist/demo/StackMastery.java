package com.arrylist.demo;

import java.util.EmptyStackException;
import java.util.Stack;

public class StackMastery {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Stack<String> myStack = new Stack<>();

	        // 1. push(): Adding elements to the stack
	        myStack.push("Apple");
	        myStack.push("Banana");
	        myStack.push("Cherry");

	        System.out.println("1. Stack after pushes: " + myStack);

	        // 2. peek(): Getting the top element without removing it
	        String topElement = myStack.peek();
	        System.out.println("2. Top element (peek): " + topElement);
	        System.out.println("   Stack after peek: " + myStack); // Stack remains unchanged

	        // 3. pop(): Removing and returning the top element
	        try {
	            String poppedElement = myStack.pop();
	            System.out.println("3. Popped element: " + poppedElement);
	            System.out.println("   Stack after pop: " + myStack);

	            poppedElement = myStack.pop();
	            System.out.println("4. Popped element: " + poppedElement);
	            System.out.println("   Stack after pop: " + myStack);

	            poppedElement = myStack.pop();
	            System.out.println("5. Popped element: " + poppedElement);
	            System.out.println("   Stack after pop: " + myStack);

	            //Trying to pop from empty stack
	            poppedElement = myStack.pop(); // This will throw EmptyStackException
	            System.out.println("6. Popped element: " + poppedElement);
	            System.out.println("   Stack after pop: " + myStack);

	        } catch (EmptyStackException e) {
	            System.out.println("7. Exception caught: " + e.getMessage());
	        }

	        myStack.push("Apple");
	        myStack.push("Banana");
	        myStack.push("Cherry");
	        System.out.println("\n8. Stack after repopulating: " + myStack);

	        // 4. empty(): Checking if the stack is empty
	        boolean isEmpty = myStack.empty();
	        System.out.println("9. Is the stack empty? " + isEmpty);

	        // 5. search(): Finding the position of an element
	        int position = myStack.search("Banana"); // Returns 1-based position
	        System.out.println("10. Position of 'Banana' (search): " + position);

	        position = myStack.search("Grape"); // Returns -1 if not found
	        System.out.println("11. Position of 'Grape' (search): " + position);

	        //Clear the stack
	        myStack.clear();
	        System.out.println("12. Stack after clear(): " + myStack);
	        System.out.println("13. Is the stack empty after clear()? " + myStack.empty());


	}

}
