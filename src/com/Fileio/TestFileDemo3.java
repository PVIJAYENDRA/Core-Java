package com.Fileio;

import java.io.File;
import java.io.IOException;

public class TestFileDemo3 {

	public static void main(String[] args) throws IOException {

		File f1 = new File("D:\\FILE_IO\\Vijay");
		f1.mkdir();

		File f2 = new File(f1, "hello.txt");
		f2.createNewFile();

		File f = new File("C:\\Users\\VIJAYENDRA\\Pictures\\Screenshots");
		int count = 0;

		String[] names = f.list();

		for (String name : names) {
			System.out.println(name);
			count++;
		}
		System.out.println(count);
		System.out.println(names.length);
	}

}
