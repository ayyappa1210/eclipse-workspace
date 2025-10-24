package com.io.api;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class JavaIODemo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		JavaIODemo2 demo = new JavaIODemo2();
		demo.readFile();

	}

	private void readFile() {
		// TODO Auto-generated method stub
		FileInputStream fileInputStream = null;
		
		try {
			fileInputStream = new FileInputStream("myfile.txt");
			int i;
			while((i = fileInputStream.read())!=-1)
				System.out.print((char)i);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			System.out.println("File is not found");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			System.out.println("I/O error while reading the file");
		}
		
	}

}
