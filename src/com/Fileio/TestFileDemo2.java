package com.Fileio;

import java.io.File;
import java.io.IOException;

public class TestFileDemo2 {

	public static void main(String[] args) throws IOException {
		System.out.println("main method started");

		File f = new File("D:\\FILE_IO\\vijay.txt");

		System.out.println(f.getAbsolutePath()); // returns the String
		System.out.println(f.getAbsoluteFile());// returns the path
		System.out.println(f.getCanonicalPath()); // returns the String
		System.out.println(f.getCanonicalFile());// returns the File

		System.out.println(f.getFreeSpace());
		System.out.println(f.getTotalSpace());
		System.out.println(f.getUsableSpace());

		if (!f.exists()) {
			f.createNewFile();
			System.out.println("File Created");
		} else {
			System.out.println("The same file is already exist !!");
		}
	}

}
