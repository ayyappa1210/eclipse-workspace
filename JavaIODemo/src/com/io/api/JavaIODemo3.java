package com.io.api;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class JavaIODemo3 {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		JavaIODemo3 demo = new JavaIODemo3();
		demo.readFile();

	}

	private void readFile() throws IOException {
		// TODO Auto-generated method stub
		File file = new File("myfile.txt");
		FileInputStream fin =null;
		try {
			// reads byte by byte
			fin = new FileInputStream(file);
			int i;
			//reads one byte ( byte by byte)
			while((i = fin.read())!=-1) {
				System.out.println((char)i);
			}
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			System.out.println("File is not found");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			System.out.println("Error while reading the file");
		}finally {
			if(fin!=null) {
				fin.close();
			}
		}
		
	}

}
