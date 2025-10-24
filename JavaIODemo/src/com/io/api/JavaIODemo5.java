package com.io.api;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class JavaIODemo5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		JavaIODemo5 demo = new JavaIODemo5();
		demo.readAndWrite();

	}

	private void readAndWrite() {
		// TODO Auto-generated method stub
		String inputFileName = "myfile.txt";
		String outputFileName = "output.txt";
		FileInputStream fin =null;
		FileOutputStream fout = null;
		
		try {
			fin = new FileInputStream(inputFileName);
			fout = new FileOutputStream(outputFileName);
			int i;
			while((i = fin.read())!= -1) {
				fout.write(i);
			}
			System.out.println("Successfully read & written to file: "+outputFileName);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			System.out.println("File is not found");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			System.out.println("I/O Error reading the file");
		}
		
	}

}
