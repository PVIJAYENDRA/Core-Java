package com.Fileio;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class TestFileIODemo5 {

	public static void main(String[] args) throws IOException {
		System.out.println("main method started");
		FileWriter fw = new FileWriter("D:\\FILE_IO\\Vijay\\hello.txt");
		fw.write('A');
		fw.write('\n');
		fw.write(65);
		fw.write('\n');
		fw.write("Java is simple");
		fw.flush();

		FileWriter fw1 = new FileWriter("D:\\FILE_IO\\Vijay\\hello1.txt");
		BufferedWriter bw = new BufferedWriter(fw1);
		bw.write(40);
		bw.newLine();
		bw.write("A");
		bw.newLine();
		bw.write("B");
		bw.flush();

		PrintWriter pw = new PrintWriter("D:\\FILE_IO\\Vijay\\hello2.txt");
		pw.println("Hello Guys Good Morning");
		pw.println("This is File IO class ");
		pw.flush();

		System.out.println("main method ended");
	}

}
