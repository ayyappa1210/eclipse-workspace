package com.io.api;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class JavaIODemo4 {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		JavaIODemo4 demo = new JavaIODemo4();
		demo.writeFile();

	}

	private void writeFile() throws IOException {
		// TODO Auto-generated method stub
		FileOutputStream fout =null;
		String fileName ="fout.txt";
		try {
			fout = new FileOutputStream(fileName);
			String fileContent = "My name is ayyappa";
			byte[] byteArray= fileContent.getBytes();
			fout.write(byteArray);
			System.out.println("Successfully written to the file: "+fileName);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			System.out.println(e.getMessage());
		} catch (IOException e) {
			// TODO Auto-generated catch block
			System.out.println(e.getMessage());
		}finally {
			if(fout!=null) {
				fout.close();
			}
		}
		
	}

}
