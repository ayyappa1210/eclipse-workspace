package com.io.api;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class JavaIODemo6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		JavaIODemo6 demo = new JavaIODemo6();
		demo.writeFile();

	}

	private void writeFile() {
		// TODO Auto-generated method stub
		String outputFileName = "output.txt";
		String content ="\nmy name is ayyappa";
		FileOutputStream fout =null;
		try {
			// true  - content will appended to existing content
			//false - existing content will be removed and new content will be added
			fout = new FileOutputStream(outputFileName,false);
			byte[] byteArray = content.getBytes();
			fout.write(byteArray);
			System.out.println("successfully written to file");
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			System.out.println("File Not Found");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			System.out.println("IO Error");
		}
		
	}

}
