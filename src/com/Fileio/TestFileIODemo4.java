package com.Fileio;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class TestFileIODemo4 {

	public static void main(String[] args) throws IOException {
		File f1 = new File("D:\\FILE_IO\\Vijay\\hello.txt");
		FileReader fr = new FileReader(f1);

		try (BufferedReader br = new BufferedReader(fr)) {
			String line = br.readLine();

			while (line != null) {
				System.out.println(line);
				line = br.readLine();
			}
		}

//		int i = f.read();
//		while( i != -1) {
//			System.out.print((char)(i));
//			i = f.read();
//			
//		}
		
		
	}

}
