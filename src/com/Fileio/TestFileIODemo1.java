package com.Fileio;

import java.io.File;
import java.io.IOException;

public class TestFileIODemo1 {

	public static void main(String[] args) throws IOException {
		System.out.println("main method started");
		
		File f = new File("D:\\FILE_IO\\vijay.txt");
		boolean status = f.createNewFile();
		
		System.out.println(f.canExecute());
		System.out.println(f.canRead());
		System.out.println(f.canWrite());
		
		System.out.println(status);
		f.delete();
		if(status) {
			System.out.println("New File created successfully");
		}
		else {
			System.out.println("File already created successfully");
		}
		System.out.println("main method ended");
	}

}
