package com.io.api;

import java.io.IOException;

public class JavaIODemo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Hello");
		System.err.println("Error");
		
		System.out.print("Enter the value: ");
		try {
			int intValue = System.in.read();
			System.out.println(intValue);
			System.out.println((char)intValue);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		

	}

}
